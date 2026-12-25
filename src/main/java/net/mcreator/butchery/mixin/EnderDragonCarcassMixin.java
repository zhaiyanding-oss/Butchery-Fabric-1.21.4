package net.mcreator.butchery.mixin;

import net.mcreator.butchery.config.ButcheryConfig;
import net.mcreator.butchery.block.LivestockButchering;
import net.mcreator.butchery.init.ButcheryRemainingCreatures;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderDragon.class)
abstract class EnderDragonCarcassMixin {
    @Unique private boolean butchery$leaveCarcass;

    @Inject(method = "hurt(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/boss/EnderDragonPart;Lnet/minecraft/world/damagesource/DamageSource;F)Z",
        at = @At("RETURN"))
    private void butchery$rememberFinishingHit(ServerLevel level, EnderDragonPart part, DamageSource damage,
            float amount, CallbackInfoReturnable<Boolean> result) {
        EnderDragon dragon = (EnderDragon) (Object) this;
        if (!result.getReturnValue() || dragon.dragonDeathTime != 0) return;
        boolean dying = dragon.isDeadOrDying() || dragon.getPhaseManager().getCurrentPhase().getPhase() == EnderDragonPhase.DYING;
        if (dying && ButcheryConfig.carcassEnabled(dragon.getType()) && LivestockButchering.qualifiesForCarcass(level, damage.getEntity())) {
            butchery$leaveCarcass = true;
        }
    }

    @Inject(method = "tickDeath", at = @At("HEAD"))
    private void butchery$leaveCarcass(CallbackInfo info) {
        EnderDragon dragon = (EnderDragon) (Object) this;
        if (dragon.dragonDeathTime == 199 && butchery$leaveCarcass && dragon.level() instanceof ServerLevel level) {
            butchery$leaveCarcass = false;
            ButcheryRemainingCreatures.placeBossCarcass(level, dragon.blockPosition(), ButcheryRemainingCreatures.dragonForm(0), true);
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void butchery$saveCarcass(CompoundTag tag, CallbackInfo info) {
        tag.putBoolean("butchery:leave_carcass", butchery$leaveCarcass);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void butchery$loadCarcass(CompoundTag tag, CallbackInfo info) {
        butchery$leaveCarcass = tag.getBoolean("butchery:leave_carcass");
    }
}
