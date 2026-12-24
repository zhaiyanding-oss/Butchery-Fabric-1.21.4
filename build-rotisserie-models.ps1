$ErrorActionPreference = 'Stop'
$project = if (Test-Path (Join-Path $PSScriptRoot 'src')) {
    $PSScriptRoot
} else {
    Join-Path $PSScriptRoot 'butchery-4.9-fabric'
}
$assets = Join-Path $project 'src/main/resources/assets/butchery'
$reference = Join-Path $project 'reference-resources/assets/butchery'
$rack = Get-Content "$assets/models/custom/spit_roast.json" -Raw | ConvertFrom-Json -AsHashtable
$states = Get-Content "$reference/blockstates/wooden_spit_rotisserie.json" -Raw | ConvertFrom-Json -AsHashtable
$variants = [ordered]@{}
foreach ($entry in $states.variants.GetEnumerator()) {
    $key = if ($entry.Key.EndsWith('=0')) { $entry.Key } else { "$($entry.Key),meat=pig" }
    $variants[$key] = $entry.Value
}

# Turn the side-lying carcass belly-up and remap its face UVs to the new axes.
$faceDirections = [ordered]@{ north='up'; south='down'; up='south'; down='north'; east='east'; west='west' }
$faceTurns = @{ north=180; south=0; up=0; down=180; east=270; west=90 }
$axes = @{ x='x'; y='z'; z='y' }

# Copy the cow atlas and replace only the two pupils on the front of its head.
Add-Type -AssemblyName System.Drawing.Common
$cowTexture = Join-Path $reference 'textures/block/cow_drained.png'
$textureDir = New-Item -ItemType Directory -Force (Join-Path $assets 'textures/block')
$cowAtlas = [System.Drawing.Bitmap]::new($cowTexture)
try {
    $cowAtlas.SetPixel(6, 9, $cowAtlas.GetPixel(7, 9))
    $cowAtlas.SetPixel(13, 9, $cowAtlas.GetPixel(12, 9))
    $cowAtlas.Save((Join-Path $textureDir.FullName 'rotisserie_cow_head.png'), [System.Drawing.Imaging.ImageFormat]::Png)
} finally {
    $cowAtlas.Dispose()
}

function Convert-SpitPoint($point, $centerX, $bellyZ, $middleY, $scale, $bellyHeight) {
    @(
        [Math]::Round(8 + ($point[0] - $centerX) * $scale[0], 5)
        [Math]::Round($bellyHeight - ($point[2] - $bellyZ) * $scale[1], 5)
        [Math]::Round(8.5 + ($point[1] - $middleY) * $scale[2], 5)
    )
}

foreach ($animal in 'cow','sheep') {
    $block = Get-Content "$assets/models/block/drained_${animal}_carcass.json" -Raw | ConvertFrom-Json -AsHashtable
    $mesh = Get-Content "$assets/models/$($block.parent.Split(':')[1]).json" -Raw | ConvertFrom-Json -AsHashtable
    $isCow = $animal -eq 'cow'
    $centerX, $bellyZ, $middleY, $scale, $bellyHeight, $legXs, $legDepth, $legHalfWidth, $legHalfDepth = if ($isCow) {
        8.375, 3.375, 6.05, @(1.14, 0.94, 0.94), 8.35, @(0.9, 15.1), 4.55, 1.95, 1.85
    } else {
        7.75, 6.2187, 4.0, @(0.99, 1.28, 1.17), 8.05, @(2.4, 13.2), 4.75, 1.6, 1.55
    }
    # Center the head and its details together so the whole face points down the spit.
    $head = @($mesh.elements | Where-Object { $_.name -eq 'head' })
    $headFrom = ($head | ForEach-Object { $_.from[1] } | Measure-Object -Minimum).Minimum
    $headTo = ($head | ForEach-Object { $_.to[1] } | Measure-Object -Maximum).Maximum
    $headMiddle = ($headFrom + $headTo) / 2
    # The source legs include several small detail cubes. Only the four long
    # elements supply the leg textures for the inward-leaning pose.
    $legIndex = 0
    $body = foreach ($part in $mesh.elements) {
        $isLeg = $part.name -like 'leg*'
        $isHead = $part.name -eq 'head'
        if ($isLeg -and ($part.to[2] - $part.from[2]) -lt 10) { continue }
        $partScale = $scale
        if (!$isCow -and $part.name -in 'body','rotation') {
            # Give the barrel more depth without stretching the face or hooves.
            $partScale = @($scale[0], 1.60, $scale[2])
        }
        $partMiddle = if ($isHead) { $headMiddle } else { $middleY }
        # Tuck the sheep head slightly into the shoulder to close the gap when straightened.
        $partCenterX = if ($isHead -and !$isCow) { $centerX + 0.5 } else { $centerX }
        $min = @(Convert-SpitPoint $part.from $partCenterX $bellyZ $partMiddle $partScale $bellyHeight)
        $max = @(Convert-SpitPoint $part.to $partCenterX $bellyZ $partMiddle $partScale $bellyHeight)
        $part.from = @($min[0], $max[1], $min[2])
        $part.to = @($max[0], $min[1], $max[2])
        if (!$isHead -and $part.rotation.angle) {
            $part.rotation.origin = @(Convert-SpitPoint $part.rotation.origin $centerX $bellyZ $middleY $partScale $bellyHeight)
            if ($part.rotation.axis -eq 'z') { $part.rotation.angle *= -1 }
            $part.rotation.axis = $axes[$part.rotation.axis]
        } else {
            $part.Remove('rotation')
        }
        if ($isLeg) {
            $x = $legXs[[int]($part.from[0] -gt 8)]
            # On the original pig the hind and fore legs straddle the spit.
            # Splay the roots and lean each pair inward at the hooves.
            $near = $min[2] -lt 8.5
            $z = if ($near) { $legDepth } else { 17 - $legDepth }
            $angle = if ($near) { 22.5 } else { -22.5 }
            $part.from = @(($x - $legHalfWidth), 6.5, ($z - $legHalfDepth))
            $part.to = @(($x + $legHalfWidth), 13.55, ($z + $legHalfDepth))
            $part.rotation = [ordered]@{ angle=$angle; axis='x'; origin=@($x, 7.65, $z) }
            $legIndex++
        }
        $faces = [ordered]@{}
        foreach ($key in $part.faces.Keys) {
            $face = $part.faces[$key]
            $face.tintindex = 0
            if ($isCow -and $isHead -and $face.texture -eq '#cow_texture') {
                $face.texture = '#cow_head'
            }
            $face.Remove('cullface')
            $turn = ([int]$face.rotation + $faceTurns[$key]) % 360
            if ($turn) { $face.rotation = $turn } else { $face.Remove('rotation') }
            $faces[$faceDirections[$key]] = $face
        }
        $part.faces = $faces
        $part
    }
    if ($legIndex -ne 4) { throw "Expected four legs for $animal, got $legIndex" }
    $block.textures['0'] = 'butchery:block/spit_roast'
    if ($isCow) { $block.textures.cow_head = 'butchery:block/rotisserie_cow_head' }
    $block.textures.particle = 'butchery:block/spit_roast'
    $name = "rotisserie_$animal"
    [ordered]@{
        textures = $block.textures
        elements = @($rack.elements) + @($body)
    } | ConvertTo-Json -Depth 32 | Set-Content "$assets/models/block/$name.json" -Encoding utf8
    foreach ($entry in $states.variants.GetEnumerator()) {
        if ($entry.Key.EndsWith('=0')) { continue }
        $value = [ordered]@{model = "butchery:block/$name"}
        if ($entry.Value.Contains('y')) { $value.y = $entry.Value.y }
        $variants["$($entry.Key),meat=$animal"] = $value
    }
}
[ordered]@{variants=$variants} | ConvertTo-Json -Depth 8 | Set-Content "$assets/blockstates/wooden_spit_rotisserie.json" -Encoding utf8
