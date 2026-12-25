# Butchery 4.9 · Fabric 1.21.4

[简体中文](README.md) · English

I play Minecraft 1.21.4 on Fabric and wanted to use [Butchery by Jmods](https://www.curseforge.com/minecraft/mc-mods/butchery) in my world. This project documents my unofficial port of Butchery 4.9 from NeoForge to Fabric. **Jmods** created the original mod.

## Start with a cow

In a fresh test world, compare the drops from two adult cows. Use an ordinary sword for one and an Iron Cleaver for the other. With the default settings, the cleaver yields a carcass. Hang it up and aim at it to see which tool to use next. The server handles drops while the client displays tool hints and models.

To try the multiplayer interaction, equip an Evoker, Pillager or Vindicator mask and press **C** to imitate its sound. You can rebind the key under Controls → Key Binds → Miscellaneous.

## Requirements

| Component | Version |
| --- | --- |
| Minecraft Java Edition | 1.21.4 |
| Java | 21 |
| Fabric Loader | 0.19.3 or later |
| Fabric API | Built with 0.119.4+1.21.4 |
| Port version | `4.9-fabric-final.2` |

Use a separate Fabric instance for testing. Put Fabric API and one Fabric build of Butchery in its `mods` folder. All builds share the `butchery` mod ID, so keep only one installed per instance. Back up existing worlds first.

## Configuration

The first launch creates `config/butchery.properties`. Restart the relevant client or server after editing.

| Setting | Default | Effect |
| --- | --- | --- |
| `show_hints` | `true` | Shows the next tool near the crosshair |
| `specific_tools` | `true` | Players generally need a cleaver or a weapon with the Butcher enchantment to obtain a carcass |
| `weighted_carcasses` | `true` | Applies Slowness while carrying a carcass tagged as heavy or light |
| `farmers_delight` | `false` | Enables compatible chicken cuts, fish slices and minced beef when Farmer’s Delight is installed |

## Three porting decisions

**How does the dragon remember the finishing hit?** The [Ender Dragon mixin](src/main/java/net/mcreator/butchery/mixin/EnderDragonCarcassMixin.java) records whether the hit qualifies for a carcass. It saves that flag with the entity and clears it when placing the carcass near the end of the death animation.

**How does a player know what to do next?** The [hint overlay](src/client/java/net/mcreator/butchery/client/particle/ButcheryHintOverlay.java) reads the state of the targeted block. The [large carcass renderer](src/client/java/net/mcreator/butchery/client/renderer/block/LargeCarcassRenderer.java) updates poses and animations as the player works through each stage.

**Who chooses the mask sound in multiplayer?** The [client key binding](src/client/java/net/mcreator/butchery/client/particle/MaskSoundKey.java) sends a request. The [server](src/main/java/net/mcreator/butchery/network/MaskSoundRequest.java) reads the equipped mask, checks the cooldown, selects the sound and applies a five-tick cooldown.

## Build from source

Use JDK 21 and the included Gradle Wrapper from the directory containing `settings.gradle`. A first build needs access to the dependencies.

| Platform | Command |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat build` |
| macOS / Linux | `./gradlew build` |

The output is `build/libs/butchery-fabric-4.9-fabric-final.2.jar`. Keep `reference-resources` in place. The build selects textures, sounds, English translations and referenced item models from that directory. A normal build does not require running the model or structure generation scripts separately.

## Credits and permissions

[Original mod](https://www.curseforge.com/minecraft/mc-mods/butchery) · [Upstream repository](https://github.com/MC-jmods/Butchery) · [Version 4.9](https://modrinth.com/mod/butchery/version/BE8YmOlb)

Jmods created Butchery and marks it **All Rights Reserved**. This project grants no additional rights to copy, modify or redistribute the original code or assets. Confirm the scope of permission before publishing.
