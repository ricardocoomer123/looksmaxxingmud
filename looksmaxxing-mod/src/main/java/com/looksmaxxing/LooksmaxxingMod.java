package com.looksmaxxing;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.looksmaxxing.item.HammerOfDoom;
import com.looksmaxxing.config.RagdollConfig;

public class LooksmaxxingMod implements ModInitializer {
	public static final String MOD_ID = "looksmaxxing";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// Register items
	public static final Item HAMMER_OF_DOOM = registerItem("hammer_of_doom", 
		new HammerOfDoom(new FabricItemSettings().maxCount(1)));

	public static final Item LOOKS_COIN = registerItem("looks_coin",
		new Item(new FabricItemSettings().maxCount(64)));

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Looksmaxxing Mod...");
		LOGGER.info("Loading Euphoria-style ragdoll physics system...");
		LOGGER.info("Max active ragdolls: " + RagdollConfig.MAX_ACTIVE_RAGDOLLS);
		LOGGER.info("All players will now be subject to the looksmaxxing grindset.");
	}

	private static Item registerItem(String name, Item item) {
		return Registry.register(Registries.ITEM, new Identifier(MOD_ID, name), item);
	}
}
