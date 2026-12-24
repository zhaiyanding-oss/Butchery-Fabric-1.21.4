package net.mcreator.butchery.mixin;

import net.mcreator.butchery.init.ButcheryAcid;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PotionBrewing.class)
abstract class AcidBrewingMixin {
    @Inject(method = "isIngredient", at = @At("HEAD"), cancellable = true)
    private void butchery$sulfurIngredient(ItemStack stack, CallbackInfoReturnable<Boolean> result) {
        if (stack.is(ButcheryAcid.SULFUR_TAG)) result.setReturnValue(true);
    }

    @Inject(method = "hasMix", at = @At("HEAD"), cancellable = true)
    private void butchery$canBrewAcid(ItemStack bottle, ItemStack ingredient, CallbackInfoReturnable<Boolean> result) {
        if (ingredient.is(ButcheryAcid.SULFUR_TAG) && water(bottle)) result.setReturnValue(true);
    }

    @Inject(method = "mix", at = @At("HEAD"), cancellable = true)
    private void butchery$brewAcid(ItemStack ingredient, ItemStack bottle, CallbackInfoReturnable<ItemStack> result) {
        if (ingredient.is(ButcheryAcid.SULFUR_TAG) && water(bottle)) {
            result.setReturnValue(new ItemStack(ButcheryAcid.ACID));
        }
    }

    private static boolean water(ItemStack bottle) {
        return (bottle.is(Items.POTION) || bottle.is(Items.SPLASH_POTION) || bottle.is(Items.LINGERING_POTION))
            && bottle.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER);
    }
}
