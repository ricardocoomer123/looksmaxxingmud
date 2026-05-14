package com.looksmaxxing.system;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;

public class LooksmaxxingTierSystem {
	
	public static final String[] TIERS = {
		"Sub-3",
		"Sub-5",
		"LTN",
		"LMTN",
		"MTN",
		"HTN",
		"Chad"
	};
	
	public static final String TIER_KEY = "LooksmaxxingTier";
	public static final String ASYMMETRY_KEY = "HasAsymmetry";

	public static int getTierLevel(PlayerEntity player) {
		NbtCompound nbt = player.getPersistentData();
		return nbt.getInt(TIER_KEY);
	}

	public static void setTierLevel(PlayerEntity player, int level) {
		if (level < 0) level = 0;
		if (level > TIERS.length - 1) level = TIERS.length - 1;
		
		NbtCompound nbt = player.getPersistentData();
		nbt.putInt(TIER_KEY, level);
	}

	public static String getCurrentTier(PlayerEntity player) {
		int level = getTierLevel(player);
		return TIERS[level];
	}

	public static boolean hasAsymmetry(PlayerEntity player) {
		NbtCompound nbt = player.getPersistentData();
		return nbt.getBoolean(ASYMMETRY_KEY);
	}

	public static void setAsymmetry(PlayerEntity player, boolean hasAsymmetry) {
		NbtCompound nbt = player.getPersistentData();
		nbt.putBoolean(ASYMMETRY_KEY, hasAsymmetry);
	}

	public static int getProgressToNextTier(PlayerEntity player) {
		int current = getTierLevel(player);
		return Math.min(current + 1, TIERS.length - 1);
	}
}
