package net.mcreator.butchery.client.renderer.block;


import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.geom.ModelPart;

import net.mcreator.butchery.client.model.animations.CashRegisterOpenAnimation;
import net.mcreator.butchery.client.model.animations.CashRegisterCloseAnimation;
import net.mcreator.butchery.client.model.CashRegisterModel;
import net.mcreator.butchery.block.CashRegisterBlock.RegisterData;
import net.mcreator.butchery.block.AnimalPartsBlock;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class CashRegisterRenderer implements BlockEntityRenderer<RegisterData> {
	private final CustomHierarchicalModel model;
	private final ResourceLocation texture;
	private final LivingEntityRenderState renderState;

	public CashRegisterRenderer(BlockEntityRendererProvider.Context context) {
		this.model = new CustomHierarchicalModel(context.bakeLayer(CashRegisterModel.LAYER_LOCATION));
		this.texture = ResourceLocation.parse("butchery:textures/block/cash_register.png");
		this.renderState = new LivingEntityRenderState();
	}

	private void updateRenderState(RegisterData blockEntity, float partialTick) {
		int tickCount = (int) blockEntity.getLevel().getGameTime();
		renderState.ageInTicks = tickCount + partialTick;
		blockEntity.closing.animateWhen(!blockEntity.isOpen(), tickCount);
		blockEntity.opening.animateWhen(blockEntity.isOpen(), tickCount);
	}

	@Override
	public void render(RegisterData blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource renderer, int light, int overlayLight) {
		updateRenderState(blockEntity, partialTick);
		poseStack.pushPose();
		poseStack.scale(-1, -1, 1);
		poseStack.translate(-0.5, -0.5, 0.5);
		BlockState state = blockEntity.getBlockState();
		Direction facing = state.getValue(AnimalPartsBlock.FACING);
		switch (facing) {
			case NORTH -> {
			}
			case EAST -> poseStack.mulPose(Axis.YP.rotationDegrees(90));
			case WEST -> poseStack.mulPose(Axis.YP.rotationDegrees(-90));
			case SOUTH -> poseStack.mulPose(Axis.YP.rotationDegrees(180));
		}
		poseStack.translate(0, -1, 0);
		VertexConsumer builder = renderer.getBuffer(RenderType.entityCutout(texture));
		model.setupBlockEntityAnim(blockEntity, renderState);
		model.renderToBuffer(poseStack, builder, light, overlayLight);
		poseStack.popPose();
	}


	private static final class CustomHierarchicalModel extends CashRegisterModel {
		public CustomHierarchicalModel(ModelPart root) {
			super(root);
		}

		public void setupBlockEntityAnim(RegisterData blockEntity, LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.animate(blockEntity.closing, CashRegisterCloseAnimation.close, state.ageInTicks, 1f);
			this.animate(blockEntity.opening, CashRegisterOpenAnimation.open, state.ageInTicks, 1f);
			super.setupAnim(state);
		}

		public ModelPart getRoot() {
			return root;
		}
	}
}