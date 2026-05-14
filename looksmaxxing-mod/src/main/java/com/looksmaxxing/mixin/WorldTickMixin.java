package com.looksmaxxing.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.world.ServerWorld;
import com.looksmaxxing.physics.RagdollController;

@Mixin(ServerWorld.class)
public class WorldTickMixin {
    
    @Inject(method = "tick", at = @At("HEAD"))
    private void onWorldTick(java.util.function.BooleanSupplier shouldKeepTicking, CallbackInfo ci) {
        // Tick all active ragdolls
        RagdollController.tickAllRagdolls();
        RagdollController.pruneIfNeeded();
    }
}
