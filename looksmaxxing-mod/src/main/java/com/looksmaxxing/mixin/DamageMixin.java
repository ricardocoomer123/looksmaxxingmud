package com.looksmaxxing.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import com.looksmaxxing.physics.RagdollController;

@Mixin(LivingEntity.class)
public class DamageMixin {
    
    @Inject(method = "damage", at = @At("HEAD"), cancellable = false)
    private void onDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        
        // Get knockback direction from damage source
        net.minecraft.util.math.Vec3d knockback = new net.minecraft.util.math.Vec3d(0, 0, 0);
        if (source.getAttacker() != null) {
            knockback = entity.getPos().subtract(source.getAttacker().getPos()).normalize();
        }
        
        // Apply ragdoll physics
        RagdollController.applyDamageImpact(entity, amount, knockback);
    }
}
