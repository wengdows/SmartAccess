package com.example.smartaccess.items;

import com.example.smartaccess.SmartAccessMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class ModItems {
	public static Item ACCESS_CARD;

	public static void registerModItems() {
		Identifier id = SmartAccessMod.id("access_card");
		RegistryKey<Item> key = RegistryKey.of(Registries.ITEM.getKey(), id);
		ACCESS_CARD = Registry.register(Registries.ITEM, key,
			new AccessCardItem(new Item.Settings().registryKey(key)));

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ModItems::addItemsToRedstoneItemGroup);
	}

	private static void addItemsToRedstoneItemGroup(FabricItemGroupEntries entries) {
		entries.add(ACCESS_CARD);
	}
}