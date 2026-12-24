package net.mcreator.butchery.mixin;

import net.mcreator.butchery.item.NoCombineRepair;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GrindstoneMenu.class)
abstract class GrindstoneMenuMixin {
    @Inject(method = "computeResult", at = @At("HEAD"), cancellable = true)
    private void butchery$checkTools(ItemStack first, ItemStack second, CallbackInfoReturnable<ItemStack> result) {
        if (!first.isEmpty() && !second.isEmpty()
            && (first.getItem() instanceof NoCombineRepair || second.getItem() instanceof NoCombineRepair)) {
            result.setReturnValue(ItemStack.EMPTY);
        }
    }
}
