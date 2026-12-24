package net.mcreator.butchery.init;

import net.mcreator.butchery.block.AnimalPartsBlock;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

public final class ButcheryAmphibious {
    public static final ButcheryWildlife.Parts PINK_AXOLOTL = axolotl("pink");
    public static final ButcheryWildlife.Parts BLUE_AXOLOTL = axolotl("blue");
    public static final ButcheryWildlife.Parts CYAN_AXOLOTL = axolotl("cyan");
    public static final ButcheryWildlife.Parts GOLD_AXOLOTL = axolotl("gold");
    public static final ButcheryWildlife.Parts BROWN_AXOLOTL = axolotl("brown");
    public static final ButcheryWildlife.Parts GRAY_FROG = frog("gray");
    public static final ButcheryWildlife.Parts GREEN_FROG = frog("green");
    public static final ButcheryWildlife.Parts ORANGE_FROG = frog("orange");
    public static final ButcheryWildlife.Parts TURTLE = ButcheryWildlife.registerCarcasses(
        "turtle_carcass", "drained_turtle_carcass", AmphibiousShapes::turtle,
        props -> new AnimalPartsBlock.DrainedTurtle(props, AmphibiousShapes::drainedTurtle));
    public static final Block METAL_TRAY = ButcheryModBlocks.register("metal_tray",
        props -> new AnimalPartsBlock(props.sound(SoundType.METAL).strength(1, 10), AmphibiousShapes::metalTray), 64);
    public static final Block EMPTY_TURTLE_SHELL = ButcheryModBlocks.register("empty_turtle_shell",
        props -> new AnimalPartsBlock(props.sound(SoundType.BONE_BLOCK).strength(1, 10), AmphibiousShapes::emptyShell) {
            @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
                return TURTLE.drained().defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite())
                    .setValue(TURTLE_STAGE, 16);
            }
        }, 16);

    private ButcheryAmphibious() {}

    static void initialize() {
        ButcheryWildlife.registerHead("turtle_head", "turtle_head_mount", AmphibiousShapes::turtleHead, AmphibiousShapes::turtleMount);
    }

    private static ButcheryWildlife.Parts axolotl(String color) {
        String family = color + "_axolotl";
        var parts = ButcheryWildlife.registerCarcasses(family + "_carcass", "drained_" + family + "_carcass",
            AmphibiousShapes::axolotl, props -> new AnimalPartsBlock.DrainedAxolotl(props, AmphibiousShapes::drainedAxolotl));
        ButcheryWildlife.registerHead(family + "_head", family + "_head_mount", AmphibiousShapes::axolotlHead, AmphibiousShapes::axolotlMount);
        return parts;
    }

    private static ButcheryWildlife.Parts frog(String color) {
        String id = color + "_frog_carcass";
        return ButcheryWildlife.registerCarcasses(id, "drained_" + id, AmphibiousShapes::frog,
            props -> new AnimalPartsBlock.DrainedFrog(props, AmphibiousShapes::drainedFrog));
    }
}
