package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.EndermanCarcassBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ButcheryEnderman {
    public static final AnimalPartsBlock RAW = ButcheryModBlocks.register("enderman_carcass", props ->
        new AnimalPartsBlock(props.sound(SoundType.HONEY_BLOCK).strength(1, 10), SkeletonAndWildShapes::endermanCarcass), 8);
    public static final AnimalPartsBlock HANGING = ButcheryModBlocks.register("hanging_enderman_carcass", props ->
        new EndermanCarcassBlock.HangingRaw(props.sound(SoundType.HONEY_BLOCK).strength(1, 10),
            SkeletonAndWildShapes::hangingEndermanCarcass), 8);
    public static final AnimalPartsBlock DRAINED = ButcheryModBlocks.register("drained_enderman_carcass", props ->
        new EndermanCarcassBlock.Drained(props.sound(SoundType.HONEY_BLOCK).strength(1, 10),
            SkeletonAndWildShapes::drainedEndermanCarcass), 8);
    public static final AnimalPartsBlock HANGING_DRAINED = ButcheryModBlocks.register("hanging_drained_enderman_carcass", props ->
        new EndermanCarcassBlock.Hanging(props.sound(SoundType.HONEY_BLOCK).strength(1, 10),
            SkeletonAndWildShapes::hangingDrainedEndermanCarcass), 8);
    public static final BlockEntityType<AnimalPartsBlock.CarcassData> HANGING_DATA = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.parse("butchery:hanging_enderman_carcass"),
        FabricBlockEntityTypeBuilder.create((pos, state) -> new AnimalPartsBlock.CarcassData(hangingType(), pos, state),
            HANGING, HANGING_DRAINED).build());

    private ButcheryEnderman() {}
    private static BlockEntityType<AnimalPartsBlock.CarcassData> hangingType() { return HANGING_DATA; }

    static void initialize() {
        ButcheryWildlife.registerHead("enderman_head", "enderman_head_mount", SkeletonAndWildShapes::endermanHead,
            SkeletonAndWildShapes::skeletonHeadMount);
        ServerChunkEvents.CHUNK_LOAD.register((level, chunk) -> restoreHangingDrainedData(chunk));
    }

    // Older Fabric builds stored drained hanging carcasses without a block entity.
    private static void restoreHangingDrainedData(LevelChunk chunk) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        var sections = chunk.getSections();
        for (int index = 0; index < sections.length; index++) {
            var section = sections[index];
            if (!section.maybeHas(state -> state.is(HANGING_DRAINED))) continue;
            int baseY = chunk.getSectionYFromSectionIndex(index) * 16;
            for (int y = 0; y < 16; y++) {
                for (int z = 0; z < 16; z++) {
                    for (int x = 0; x < 16; x++) {
                        if (!section.getBlockState(x, y, z).is(HANGING_DRAINED)) continue;
                        pos.set(chunk.getPos().getMinBlockX() + x, baseY + y, chunk.getPos().getMinBlockZ() + z);
                        chunk.getBlockEntity(pos.immutable(), LevelChunk.EntityCreationType.IMMEDIATE);
                    }
                }
            }
        }
    }
}
