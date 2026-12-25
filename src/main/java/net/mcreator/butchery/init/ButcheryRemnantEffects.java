package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

public final class ButcheryRemnantEffects {
    private static final Holder<MobEffect> BLESSING = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,
        ResourceLocation.parse("butchery:witheredhearteffect"), new HeartBlessing());

    public static final Holder<MobEffect> PILLAGER_DISGUISE = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,
        ResourceLocation.parse("butchery:pillagerfriend"), new PillagerDisguise());

    private ButcheryRemnantEffects() {}

    public static void initialize() {
        net.fabricmc.fabric.api.loot.v3.LootTableEvents.MODIFY.register((key, builder, source, registries) -> {
            if (!source.isBuiltin()) return;
            String id = switch (key.location().toString()) {
                case "minecraft:chests/ancient_city" -> "wardensmithingtemplate";
                case "minecraft:chests/end_city_treasure" -> "blocks/end_dragon_smithing_template";
                default -> null;
            };
            if (id != null) builder.withPool(net.minecraft.world.level.storage.loot.LootPool.lootPool().add(
                net.minecraft.world.level.storage.loot.entries.NestedLootTable.lootTableReference(
                    net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.LOOT_TABLE,
                        ResourceLocation.fromNamespaceAndPath("butchery", id)))));
        });
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamage, damageTaken, blocked) -> {
            if (damageTaken <= 0 || !entity.hasEffect(BLESSING) || entity.getRandom().nextFloat() >= 0.05F) return;
            entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 2400, 2, false, false));
            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2400, 99, false, false));
        });
    }

    public static void eatHeart(LivingEntity eater) {
        if (eater.hasEffect(BLESSING)) return;
        eater.addEffect(new MobEffectInstance(BLESSING, 6000, 1, false, false));
        if (eater.getRandom().nextFloat() < 0.25F) eater.addEffect(new MobEffectInstance(MobEffects.WITHER, 250, 12, false, false));
    }

    private static final class PillagerDisguise extends MobEffect {
        private PillagerDisguise() { super(MobEffectCategory.NEUTRAL, 0x666666); }
    }

    private static final class HeartBlessing extends MobEffect {
        private HeartBlessing() { super(MobEffectCategory.NEUTRAL, 0x000000); }
    }
}

