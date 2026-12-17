package com.whichchapter.nostalgichitboxes.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.zombie.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Applies the classic horizontal-only reach check to zombies in an integrated
 * singleplayer server. Dedicated multiplayer servers retain vanilla behaviour.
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

        // Only zombies are changed.
        if (!(mob instanceof Zombie)) {
            return;
        }

        // Only run on the integrated singleplayer server. On a dedicated
        // multiplayer server, leave vanilla's result completely untouched.
        if (!(mob.level() instanceof ServerLevel serverLevel)
                || !serverLevel.getServer().isSingleplayer()) {
            return;
        }

        double dx = mob.getX() - target.getX();
        double dz = mob.getZ() - target.getZ();
        double reach = mob.getBbWidth() * 2.0;
        double reachSquared = reach * reach + target.getBbWidth();

        cir.setReturnValue(dx * dx + dz * dz < reachSquared);
    }
}
