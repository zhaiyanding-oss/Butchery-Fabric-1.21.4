package net.mcreator.butchery.client.particle;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.mcreator.butchery.ButcheryFabric;
import net.mcreator.butchery.client.model.DisguiseArmorRenderer;

public final class ButcheryFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ButcheryHintOverlay.initialize();
        MaskSoundKey.initialize();
        DisguiseArmorRenderer.initialize();
        net.mcreator.butchery.client.model.RemnantArmorRenderer.initialize();
        net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry.registerModelLayer(
            net.mcreator.butchery.client.model.Modelshell_boat.LAYER_LOCATION,
            net.mcreator.butchery.client.model.Modelshell_boat::createBodyLayer);
        net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry.register(
            net.mcreator.butchery.init.ButcheryTurtleBoat.TYPE,
            net.mcreator.butchery.client.renderer.TurtleshellboatRenderer::new);
        net.mcreator.butchery.client.renderer.block.LargeCarcassRenderer.initialize();
        net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry.registerModelLayer(
            net.mcreator.butchery.client.model.CashRegisterModel.LAYER_LOCATION,
            net.mcreator.butchery.client.model.CashRegisterModel::createBodyLayer);
        net.minecraft.client.renderer.blockentity.BlockEntityRenderers.register(
            net.mcreator.butchery.init.ButcheryWorkshop.REGISTER_DATA,
            net.mcreator.butchery.client.renderer.block.CashRegisterRenderer::new);
        net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry.BLOCK.register(
            (state, view, pos, tint) -> net.mcreator.butchery.block.RotisserieBlock.roastColor(state),
            net.mcreator.butchery.init.ButcheryRotisserie.BLOCK);
        net.minecraft.client.gui.screens.MenuScreens.register(net.mcreator.butchery.init.ButcheryTaxidermy.MENU, TaxidermyScreen::new);
        net.minecraft.client.gui.screens.MenuScreens.register(net.mcreator.butchery.init.ButcheryGrinder.MENU, MeatGrinderScreen::new);
        net.minecraft.client.gui.screens.MenuScreens.register(net.mcreator.butchery.init.ButcheryWorkshopMachines.FREEZER_MENU, WorkshopMachineScreen::new);
        net.minecraft.client.gui.screens.MenuScreens.register(net.mcreator.butchery.init.ButcheryWorkshopMachines.MORTAR_MENU, WorkshopMachineScreen::new);
        for (var block : net.minecraft.core.registries.BuiltInRegistries.BLOCK) {
            if (block instanceof net.mcreator.butchery.block.ButchersTableBlock.Display
                    || block instanceof net.mcreator.butchery.block.RotisserieBlock
                    || block instanceof net.mcreator.butchery.block.AnimalPartsBlock
                    || block instanceof net.mcreator.butchery.block.WorkshopMachineBlock
                    || block instanceof net.mcreator.butchery.block.WorkshopFixtures.SaltFormation) {
                net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap.INSTANCE.putBlock(
                    block, net.minecraft.client.renderer.RenderType.cutout());
            }
        }
        net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry.INSTANCE.register(
            net.mcreator.butchery.fluid.BloodSystem.STILL, net.mcreator.butchery.fluid.BloodSystem.FLOWING,
            new net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler(
                net.minecraft.resources.ResourceLocation.parse("butchery:block/blood_still"),
                net.minecraft.resources.ResourceLocation.parse("butchery:block/blood_flow")));
        net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry.INSTANCE.register(
            net.mcreator.butchery.fluid.BloodSystem.INFECTED_STILL, net.mcreator.butchery.fluid.BloodSystem.INFECTED_FLOWING,
            new net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler(
                net.minecraft.resources.ResourceLocation.parse("butchery:block/infected_blood_still"),
                net.minecraft.resources.ResourceLocation.parse("butchery:block/infected_blood_flow")));
        net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap.INSTANCE.putFluids(
            net.minecraft.client.renderer.RenderType.translucent(),
            net.mcreator.butchery.fluid.BloodSystem.INFECTED_STILL, net.mcreator.butchery.fluid.BloodSystem.INFECTED_FLOWING);
        ParticleFactoryRegistry registry = ParticleFactoryRegistry.getInstance();
        registry.register(ButcheryFabric.BLOOD_PARTICLE, BloodparticleParticle::provider);
        registry.register(ButcheryFabric.FEATHERS, FeathersParticle::provider);
        registry.register(ButcheryFabric.FREEZERSMOKE, FreezersmokeParticle::provider);
        registry.register(ButcheryFabric.SANDPARTICLE, SandparticleParticle::provider);
        registry.register(ButcheryFabric.SPARKS, SparksParticle::provider);
        registry.register(ButcheryFabric.WITHERSMOKE, WithersmokeParticle::provider);
    }
}






