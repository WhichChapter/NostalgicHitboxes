package com.whichchapter.nostalgichitboxes.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Restores the classic horizontal-only melee reach calculation for mobs.
 * The vanilla method is intercepted directly, rather than redirecting a call
 * inside MeleeAttackGoal (which is not present in Minecraft 26.4).
 */
@Mixin(Mob.class)
public abstract class MeleeAttackGoalMixin {
    @Inject(
        method = "isWithinMeleeAttackRange(Lnet/minecraft/world/entity/LivingEntity;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private void nostalgicHitboxes$useClassicHorizontalReach(
        LivingEntity target,
        CallbackInfoReturnable<Boolean> cir
    ) {
        Mob mob = (Mob) (Object) this;
        double dx = mob.getX() - target.getX();
        double dz = mob.getZ() - target.getZ();
        double reach = mob.getBbWidth() * 2.0;
        double reachSquared = reach * reach + target.getBbWidth();
        cir.setReturnValue(dx * dx + dz * dz < reachSquared);
    }
}
