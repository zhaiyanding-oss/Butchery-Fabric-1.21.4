package net.mcreator.butchery.mixin;

import net.mcreator.butchery.item.NoCombineRepair;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RepairItemRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RepairItemRecipe.class)
abstract class RepairItemRecipeMixin {
    @Inject(method = "canCombine", at = @At("HEAD"), cancellable = true)
    private static void butchery$checkTools(ItemStack first, ItemStack second, CallbackInfoReturnable<Boolean> result) {
        if (first.getItem() instanceof NoCombineRepair || second.getItem() instanceof NoCombineRepair) {
            result.setReturnValue(false);
        }
    }
}
