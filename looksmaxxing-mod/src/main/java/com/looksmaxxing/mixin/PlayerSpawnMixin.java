package com.looksmaxxing.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import com.looksmaxxing.system.LooksmaxxingTierSystem;

@Mixin(PlayerEntity.class)
public class PlayerSpawnMixin {
	
	@Inject(method = "readCustomDataFromNbt", at = @At("HEAD"))
	private void onPlayerLoad(NbtCompound nbt, CallbackInfo ci) {
		// Initialize tier system on first load
		if (!nbt.contains(LooksmaxxingTierSystem.TIER_KEY)) {
			nbt.putInt(LooksmaxxingTierSystem.TIER_KEY, 0); // Start at Sub-3
		}
		if (!nbt.contains(LooksmaxxingTierSystem.ASYMMETRY_KEY)) {
			nbt.putBoolean(LooksmaxxingTierSystem.ASYMMETRY_KEY, false);
		}
	}
}
