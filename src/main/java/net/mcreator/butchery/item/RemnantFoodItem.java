package net.mcreator.butchery.item;

import java.util.function.Consumer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class RemnantFoodItem extends Item {
    private final Consumer<LivingEntity> onEaten;

    public RemnantFoodItem(Properties properties, int food, float saturation, boolean alwaysEdible, Consumer<LivingEntity> onEaten) {
        super(properties.food(food(food, saturation, alwaysEdible)));
        this.onEaten = onEaten;
    }

    private static FoodProperties food(int food, float saturation, boolean alwaysEdible) {
        var builder = new FoodProperties.Builder().nutrition(food).saturationModifier(saturation);
        if (alwaysEdible) builder.alwaysEdible();
        return builder.build();
    }

    @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity eater) {
        ItemStack remaining = super.finishUsingItem(stack, level, eater);
        if (!level.isClientSide()) onEaten.accept(eater);
        return remaining;
    }

    public static void blindness(LivingEntity eater) {
        if (eater.getRandom().nextFloat() < 0.8F) eater.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 600, 1, false, false));
    }
}

