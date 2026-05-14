package com.looksmaxxing.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.entity.player.PlayerEntity;
import com.looksmaxxing.physics.RagdollController;

@Mixin(PlayerEntity.class)
public abstract class FallDamageMixin {
    
    @Shadow
    private float lastYaw;
    
    @Shadow
    protected abstract void fall(double heightDifference, boolean onGround, net.minecraft.block.BlockState state, net.minecraft.util.math.BlockPos blockPos);
    
    @Inject(method = "fall", at = @At("HEAD"))
    private void onFall(double heightDifference, boolean onGround, net.minecraft.block.BlockState state, 
                        net.minecraft.util.math.BlockPos blockPos, CallbackInfo ci) {
        if (onGround && heightDifference > 0.5f) {
            PlayerEntity player = (PlayerEntity) (Object) this;
            RagdollController.getRagdoll(player).physics.applyFallImpact((float) heightDifference);
        }
    }
}
