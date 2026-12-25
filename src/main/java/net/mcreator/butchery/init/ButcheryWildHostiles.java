package net.mcreator.butchery.init;

import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.WitchHeadMountBlock;
import net.minecraft.world.level.block.SoundType;

public final class ButcheryWildHostiles {
    public static final ButcheryWildlife.Parts WITCH = ButcheryWildlife.registerCarcasses("witch_corpse", "drained_witch_corpse",
        SkeletonAndWildShapes::witchCorpse, props -> new AnimalPartsBlock.Drained(props, SkeletonAndWildShapes::drainedWitchCorpse));
    public static final ButcheryWildlife.Parts GUARDIAN = ButcheryWildlife.registerCarcasses("guardian_carcass", "drained_guardian_carcass",
        SkeletonAndWildShapes::guardianCarcass, props -> new AnimalPartsBlock.DrainedFourCuts(props, SkeletonAndWildShapes::drainedGuardianCarcass));
    public static final ButcheryWildlife.Parts PHANTOM = ButcheryWildlife.registerCarcasses("phantom_carcass", "drained_phantom_carcass",
        SkeletonAndWildShapes::phantomCarcass, props -> new AnimalPartsBlock.DrainedPhantom(props, SkeletonAndWildShapes::drainedPhantomCarcass));

    private ButcheryWildHostiles() {}

    static void initialize() {
        var head = ButcheryModBlocks.register("witch_head", props -> new AnimalPartsBlock(
            props.sound(SoundType.HONEY_BLOCK).strength(1, 10), SkeletonAndWildShapes::witchHead), 64);
        var mount = ButcheryModBlocks.register("witch_head_mount", props -> new WitchHeadMountBlock(
            props.sound(SoundType.WOOD).strength(1, 10), SkeletonAndWildShapes::skeletonHeadMount), 64);
        ButcheryWildlife.registerMount(head.asItem(), mount.asItem());
        ButcheryWildlife.registerHead("phantom_head", "phantom_head_mount", SkeletonAndWildShapes::phantomHead,
            SkeletonAndWildShapes::skeletonHeadMount);
    }
}
