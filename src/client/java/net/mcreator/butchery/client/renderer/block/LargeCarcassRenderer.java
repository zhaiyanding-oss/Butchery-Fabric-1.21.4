package net.mcreator.butchery.client.renderer.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.init.ButcheryEnderman;
import net.mcreator.butchery.init.ButcheryRemainingCreatures;
import net.mcreator.butchery.init.ButcheryWildlife;
import net.mcreator.butchery.client.model.*;
import net.mcreator.butchery.client.model.animations.*;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.joml.Vector3f;

public final class LargeCarcassRenderer<T extends BlockEntity> implements BlockEntityRenderer<T> {
    private record Visual(ModelLayerLocation layer, Supplier<LayerDefinition> definition, String texture,
            Map<Integer, AnimationDefinition> poses) {}
    private record Progress(int stage, long firstTick) {}

    private static final Map<String, Visual> VISUALS = Map.ofEntries(
        Map.entry("hanging_enderman_carcass", new Visual(HangingEndermanModel.LAYER, HangingEndermanModel::createBodyLayer,
            "enderman", Map.of())),
        Map.entry("hanging_drained_enderman_carcass", new Visual(HangingEndermanModel.LAYER, HangingEndermanModel::createBodyLayer,
            "drained_enderman", Map.of())),
        Map.entry("drained_sniffer_carcass_block", new Visual(Modelsniffer_carcass.LAYER_LOCATION, Modelsniffer_carcass::createBodyLayer,
            "sniffer", Map.of(0, sniffer_idleAnimation.idle, 1, sniffer_headlessAnimation.headless, 2, sniffer_skinnedAnimation.skinned, 3, sniffer_cut_1Animation.cut_1, 4, sniffer_cut_2Animation.cut_2, 5, hanging_sniffer_anim_idleAnimation.idle, 6, hanging_sniffer_anim_headlessAnimation.headless, 7, hanging_sniffer_anim_skinnedAnimation.skinned, 8, hanging_sniffer_anim_cut_1Animation.cut_1, 9, hanging_sniffer_anim_cut_2Animation.cut_2))),
        Map.entry("sniffer_carcass_block", new Visual(Modelsniffer_carcass.LAYER_LOCATION, Modelsniffer_carcass::createBodyLayer,
            "sniffer", Map.of(1, hanging_sniffer_anim_idleAnimation.idle))),
        Map.entry("ravager", new Visual(Modelravager.LAYER_LOCATION, Modelravager::createBodyLayer,
            "ravager", Map.of(1, ravager_headlessAnimation.ravager_headless, 2, ravager_leg_1Animation.ravager_leg_1, 3, ravager_leg_2Animation.ravager_leg_2, 4, ravager_leg_3Animation.ravager_leg_3, 5, ravager_leg_4Animation.ravager_leg_4))),
        Map.entry("warden_carcass", new Visual(Modelwarden_carcass.LAYER_LOCATION, Modelwarden_carcass::createBodyLayer,
            "warden", Map.of(1, warden_headlessAnimation.headless, 2, warden_armlessAnimation.armless, 3, warden_riblessAnimation.ribless, 4, warden_bodylessAnimation.bodyless))),
        Map.entry("elder_guardian_carcass", new Visual(Modelelder_guardian.LAYER_LOCATION, Modelelder_guardian::createBodyLayer,
            "elder_guardian", Map.of(0, elder_guardian_idleAnimation.idle, 1, elder_guardian_cut_2Animation.eye_removed, 2, elder_guardian_cut_1Animation.tail_removed, 3, elder_guardian_cut_3Animation.spikes_removed))),
        Map.entry("wither_carcass", new Visual(Modelwither.LAYER_LOCATION, Modelwither::createBodyLayer,
            "wither", Map.of(1, wither_carcassAnimation.shrink))),
        Map.entry("ender_dragon_carcass", new Visual(Modelender_dragon.LAYER_LOCATION, Modelender_dragon::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("ender_dragon_carcass_headless", new Visual(Modelender_dragon_headless.LAYER_LOCATION, Modelender_dragon_headless::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_1", new Visual(Modelender_dragon_cut_1.LAYER_LOCATION, Modelender_dragon_cut_1::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_2", new Visual(Modelender_dragon_cut_2.LAYER_LOCATION, Modelender_dragon_cut_2::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_3", new Visual(Modelender_dragon_cut_3.LAYER_LOCATION, Modelender_dragon_cut_3::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_4", new Visual(Modelender_dragon_cut_4.LAYER_LOCATION, Modelender_dragon_cut_4::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_5", new Visual(Modelender_dragon_cut_5.LAYER_LOCATION, Modelender_dragon_cut_5::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_6", new Visual(Modelender_dragon_cut_6.LAYER_LOCATION, Modelender_dragon_cut_6::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_7", new Visual(Modelender_dragon_cut_7.LAYER_LOCATION, Modelender_dragon_cut_7::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_8", new Visual(Modelender_dragon_cut_8.LAYER_LOCATION, Modelender_dragon_cut_8::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_9", new Visual(Modelender_dragon_cut_9.LAYER_LOCATION, Modelender_dragon_cut_9::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_10", new Visual(Modelender_dragon_cut_10.LAYER_LOCATION, Modelender_dragon_cut_10::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_11", new Visual(Modelender_dragon_cut_11.LAYER_LOCATION, Modelender_dragon_cut_11::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_12", new Visual(Modelender_dragon_cut_12.LAYER_LOCATION, Modelender_dragon_cut_12::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_13", new Visual(Modelender_dragon_cut_13.LAYER_LOCATION, Modelender_dragon_cut_13::createBodyLayer,
            "end_dragon", Map.of())),
        Map.entry("enderdragoncut_14", new Visual(Modelender_dragon_cut_14.LAYER_LOCATION, Modelender_dragon_cut_14::createBodyLayer,
            "end_dragon", Map.of()))
    );

    private static final class CarcassModel extends Model {
        CarcassModel(ModelPart root) {
            super(root, RenderType::entityCutout);
        }
    }

    private final Map<ModelLayerLocation, CarcassModel> models = new HashMap<>();
    private final Map<BlockEntity, Progress> progress = new WeakHashMap<>();

    private LargeCarcassRenderer(BlockEntityRendererProvider.Context context, boolean large) {
        VISUALS.forEach((id, visual) -> {
            boolean small = id.contains("sniffer") || visual.layer().equals(HangingEndermanModel.LAYER);
            if (large != small) {
                models.computeIfAbsent(visual.layer(), layer -> new CarcassModel(context.bakeLayer(layer)));
            }
        });
    }

    public static void initialize() {
        var layers = new HashSet<ModelLayerLocation>();
        VISUALS.values().forEach(visual -> {
            if (layers.add(visual.layer())) {
                EntityModelLayerRegistry.registerModelLayer(visual.layer(), visual.definition()::get);
            }
        });
        BlockEntityRenderers.register(ButcheryRemainingCreatures.renderType(), ctx -> new LargeCarcassRenderer<>(ctx, true));
        BlockEntityRenderers.register(ButcheryWildlife.carcassType(ButcheryRemainingCreatures.SNIFFER.raw()),
            ctx -> new LargeCarcassRenderer<>(ctx, false));
        BlockEntityRenderers.register(ButcheryWildlife.drainedType(), ctx -> new LargeCarcassRenderer<>(ctx, false));
        BlockEntityRenderers.register(ButcheryEnderman.HANGING_DATA, ctx -> new LargeCarcassRenderer<>(ctx, false));
    }

    @Override public boolean shouldRenderOffScreen(T carcass) {
        String path = BuiltInRegistries.BLOCK.getKey(carcass.getBlockState().getBlock()).getPath();
        return path.startsWith("ender") || path.endsWith("enderman_carcass");
    }

    @Override
    public void render(T carcass, float partialTick, PoseStack poses, MultiBufferSource buffers, int light, int overlay) {
        BlockState state = carcass.getBlockState();
        String path = BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
        Visual visual = VISUALS.get(path);
        if (visual == null || carcass.getLevel() == null) return;

        CarcassModel model = models.get(visual.layer());
        model.root().getAllParts().forEach(ModelPart::resetPose);
        var definition = state.getBlock().getStateDefinition();
        var property = definition.getProperty(path.contains("sniffer") ? "blockstate" : "butcher_stage");
        int stage = property instanceof IntegerProperty stages ? state.getValue(stages) : 0;
        AnimationDefinition pose = visual.poses().get(stage);
        if (pose != null) {
            long tick = carcass.getLevel().getGameTime();
            Progress animation = progress.get(carcass);
            if (animation == null || animation.stage() != stage) {
                animation = new Progress(stage, tick);
                progress.put(carcass, animation);
            }
            long elapsed = (long) ((Math.max(0, tick - animation.firstTick()) + partialTick) * 50);
            KeyframeAnimations.animate(model, pose, elapsed, 1, new Vector3f());
        }

        poses.pushPose();
        poses.scale(-1, -1, 1);
        poses.translate(-0.5, -0.5, 0.5);
        float degrees = switch (state.getValue(AnimalPartsBlock.FACING)) {
            case EAST -> 90;
            case WEST -> -90;
            case SOUTH -> 180;
            default -> 0;
        };
        poses.mulPose(Axis.YP.rotationDegrees(degrees));
        poses.translate(0, -1, 0);
        var texture = ResourceLocation.fromNamespaceAndPath("butchery", "textures/block/" + visual.texture() + ".png");
        model.renderToBuffer(poses, buffers.getBuffer(RenderType.entityCutout(texture)), light, overlay);
        poses.popPose();
    }
}
