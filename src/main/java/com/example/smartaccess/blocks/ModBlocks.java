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
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class ModBlocks {
	public static Block ACCESS_READER;

	public static void registerModBlocks() {
		Identifier id = SmartAccessMod.id("access_reader");
		RegistryKey<Block> blockKey = RegistryKey.of(Registries.BLOCK.getKey(), id);
		RegistryKey<Item> itemKey = RegistryKey.of(Registries.ITEM.getKey(), id);

		ACCESS_READER = Registry.register(Registries.BLOCK, blockKey,
			new AccessReaderBlock(Block.Settings.create().strength(30.0f, 30.0f).requiresTool().nonOpaque().registryKey(blockKey)));

		Registry.register(Registries.ITEM, itemKey,
			new BlockItem(ACCESS_READER, new Item.Settings().registryKey(itemKey)));

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ModBlocks::addBlocksToRedstoneItemGroup);
	}

	private static void addBlocksToRedstoneItemGroup(FabricItemGroupEntries entries) {
		entries.add(ACCESS_READER);
	}
}