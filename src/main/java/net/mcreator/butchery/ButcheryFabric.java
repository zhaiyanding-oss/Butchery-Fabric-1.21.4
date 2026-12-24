package net.mcreator.butchery;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.init.ButcheryModTabs;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public final class ButcheryFabric implements ModInitializer {
    public static final String MOD_ID = "butchery";

    public static final SimpleParticleType BLOOD_PARTICLE = registerParticle("blood_particle");
    public static final SimpleParticleType FEATHERS = registerParticle("feathers");
    public static final SimpleParticleType FREEZERSMOKE = registerParticle("freezersmoke");
    public static final SimpleParticleType SANDPARTICLE = registerParticle("sandparticle");
    public static final SimpleParticleType SPARKS = registerParticle("sparks");
    public static final SimpleParticleType WITHERSMOKE = registerParticle("withersmoke");

    @Override
    public void onInitialize() {
        net.mcreator.butchery.compat.FarmersDelightCompat.initialize();
        ButcheryModItems.initialize();
        net.mcreator.butchery.init.ButcheryModBlocks.initialize();
        net.mcreator.butchery.init.ButcheryModBlockEntities.initialize();
        net.mcreator.butchery.fluid.BloodSystem.initialize();
        net.mcreator.butchery.init.ButcheryTables.initialize();
        net.mcreator.butchery.init.ButcheryGrinder.initialize();
        net.mcreator.butchery.init.ButcheryRotisserie.initialize();
        net.mcreator.butchery.init.ButcheryWorkshopMachines.initialize();
        net.mcreator.butchery.init.ButcheryWildlife.initialize();
        net.mcreator.butchery.init.ButcheryFish.initialize();
        net.mcreator.butchery.init.ButcheryTaxidermy.initialize();
        net.mcreator.butchery.init.ButcheryAcid.initialize();
        ButcheryModTabs.initialize();
        net.mcreator.butchery.block.LivestockButchering.initialize();
        for (String path : new String[] {
            "cha_ching", "drawer_close", "drawer_open", "coin", "inflate", "deflate",
            "rope", "hacksaw", "crumbling", "wishbone_break", "water_freezing", "acid"
        }) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
            Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
        }
    }

    private static SimpleParticleType registerParticle(String path) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, path), FabricParticleTypes.simple(false));
    }
}







