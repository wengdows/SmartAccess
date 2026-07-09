package com.example.smartaccess;

import com.example.smartaccess.blocks.ModBlocks;
import com.example.smartaccess.blockentities.ModBlockEntities;
import com.example.smartaccess.components.ModComponents;
import com.example.smartaccess.items.ModItems;
import com.example.smartaccess.screenhandlers.ModScreenHandlers;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SmartAccessMod implements ModInitializer {
	public static final String MOD_ID = "smartaccess";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModComponents.registerComponents();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModBlockEntities.registerModBlockEntities();
		ModScreenHandlers.registerScreenHandlers();
		
		LOGGER.info("Smart Access System loaded!");
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}