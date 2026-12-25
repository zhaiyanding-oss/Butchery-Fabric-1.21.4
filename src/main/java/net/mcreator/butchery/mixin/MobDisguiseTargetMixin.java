package net.mcreator.butchery.mixin;

import net.mcreator.butchery.item.DisguiseArmorItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Pillager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
abstract class MobDisguiseTargetMixin {
    @Inject(method = "getTarget", at = @At("RETURN"), cancellable = true)
    private void butchery$hideDisguisedTarget(CallbackInfoReturnable<LivingEntity> result) {
        if ((Object) this instanceof Pillager && DisguiseArmorItem.isWearingPillagerDisguise(result.getReturnValue())) {
            result.setReturnValue(null);
        }
    }
}
