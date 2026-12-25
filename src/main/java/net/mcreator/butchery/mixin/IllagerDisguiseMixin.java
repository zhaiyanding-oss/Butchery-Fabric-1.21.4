package net.mcreator.butchery.mixin;

import net.mcreator.butchery.item.DisguiseArmorItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.Pillager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractIllager.class)
abstract class IllagerDisguiseMixin {
    @Inject(method = "canAttack", at = @At("HEAD"), cancellable = true)
    private void butchery$ignoreDisguise(LivingEntity candidate, CallbackInfoReturnable<Boolean> result) {
        if ((Object) this instanceof Pillager && DisguiseArmorItem.isWearingPillagerDisguise(candidate)) {
            result.setReturnValue(false);
        }
    }
}
