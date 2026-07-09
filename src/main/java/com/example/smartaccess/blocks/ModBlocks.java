package com.example.smartaccess.blocks;

import com.example.smartaccess.SmartAccessMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModBlocks {
	public static final Block ACCESS_READER = new AccessReaderBlock(Block.Settings.create().strength(30.0f, 30.0f).requiresTool().nonOpaque());
	
	public static void registerModBlocks() {
		Registry.register(Registries.BLOCK, SmartAccessMod.id("access_reader"), ACCESS_READER);
		Registry.register(Registries.ITEM, SmartAccessMod.id("access_reader"), 
			new BlockItem(ACCESS_READER, new Item.Settings()));
		
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ModBlocks::addBlocksToRedstoneItemGroup);
	}
	
	private static void addBlocksToRedstoneItemGroup(FabricItemGroupEntries entries) {
		entries.add(ACCESS_READER);
	}
}