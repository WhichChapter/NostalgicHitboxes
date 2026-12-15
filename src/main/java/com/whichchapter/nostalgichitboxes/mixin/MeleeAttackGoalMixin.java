package com.whichchapter.nostalgichitboxes.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Changes only the reach predicate used by the vanilla MeleeAttackGoal.
 * Other checks in canPerformAttack (cooldown, visibility, etc.) still run.
 */
@Mixin(MeleeAttackGoal.class)
public abstract class MeleeAttackGoalMixin {
    @Redirect(
        method = "canPerformAttack(Lnet/minecraft/world/entity/LivingEntity;)Z",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Mob;isWithinMeleeAttackRange(Lnet/minecraft/world/entity/LivingEntity;)Z"
        )
    )
    private boolean nostalgicHitboxes$useClassicHorizontalReach(Mob mob, LivingEntity target) {
        double dx = mob.getX() - target.getX();
        double dz = mob.getZ() - target.getZ();
        double mobReach = mob.getBbWidth() * 2.0F;
        double d0 = mobReach * mobReach + target.getBbWidth();
        return dx * dx + dz * dz < d0;
    }
}
