package net.mcreator.butchery.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class FrogHeartItem extends Item {
    public FrogHeartItem(Properties properties) {
        super(properties.food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.3F).build()));
    }

    @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide()) entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 600, 0, false, false));
        return result;
    }
}
