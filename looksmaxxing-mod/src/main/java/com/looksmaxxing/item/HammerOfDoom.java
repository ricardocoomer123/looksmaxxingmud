package com.looksmaxxing.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potions;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.potion.StatusEffectInstance;
import net.minecraft.potion.StatusEffects;

public class HammerOfDoom extends AxeItem {
	
	public HammerOfDoom(Settings settings) {
		super(ToolMaterials.DIAMOND, 7.0f, -2.8f, settings);
	}

	@Override
	public ActionResult use(World world, PlayerEntity player, Hand hand) {
		if (!world.isClient && player.isCreative()) {
			ItemStack itemStack = player.getStackInHand(hand);
			applyLooksmaxxingEffect(player, itemStack, world);
			return ActionResult.SUCCESS;
		}
		return ActionResult.PASS;
	}

	private void applyLooksmaxxingEffect(PlayerEntity player, ItemStack hammer, World world) {
		// Get or initialize tier level
		NbtCompound tag = hammer.getOrCreateNbt();
		int tierLevel = tag.getInt("TierLevel");
		
		// Tier progression system
		String[] tiers = {"Sub-3", "Sub-5", "LTN", "LMTN", "MTN", "HTN", "Chad"};
		
		if (tierLevel >= tiers.length - 1) {
			player.sendMessage(Text.literal("§c[Hammer of Doom] You have reached maximum tier: §lCHAD§r"), false);
			return;
		}
		
		tierLevel++;
		tag.putInt("TierLevel", tierLevel);
		hammer.setNbt(tag);
		
		String currentTier = tiers[tierLevel];
		
		// Apply cosmetic effects based on tier
		switch(tierLevel) {
			case 1: // Sub-5
				applySubEffect(player, "§7[Hammer] Slight improvement...");
				break;
			case 2: // LTN
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 0));
				player.sendMessage(Text.literal("§6[Hammer] LTN tier unlocked! +Strength"), false);
				break;
			case 3: // LMTN
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 0));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 0));
				player.sendMessage(Text.literal("§5[Hammer] LMTN tier! +Speed +Strength"), false);
				break;
			case 4: // MTN
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 1));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 1));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 600, 0));
				player.sendMessage(Text.literal("§3[Hammer] MTN tier! Enhanced stats"), false);
				break;
			case 5: // HTN
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 2));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 2));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 600, 1));
				player.sendMessage(Text.literal("§b[Hammer] HTN tier! Significant gains"), false);
				break;
			case 6: // Chad
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 2));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 3));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 600, 2));
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.HASTE, 600, 1));
				player.sendMessage(Text.literal("§a§l[Hammer] CHAD FORM ACHIEVED§r"), false);
				break;
		}
		
		// Occasionally cause asymmetry (random effect)
		if (Math.random() < 0.15) { // 15% chance
			applyAsymmetryEffect(player);
			player.sendMessage(Text.literal("§c[Hammer] Asymmetry detected! You need cosmetic surgery..."), false);
		}
	}

	private void applySubEffect(PlayerEntity player, String message) {
		player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 300, 0));
		player.sendMessage(Text.literal(message), false);
	}

	private void applyAsymmetryEffect(PlayerEntity player) {
		// Apply temporary negative effects to simulate "asymmetry"
		player.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 200, 0));
		player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 200, 0));
	}
}
