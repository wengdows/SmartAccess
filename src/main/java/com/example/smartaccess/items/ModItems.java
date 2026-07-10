package com.example.smartaccess.items;

import com.example.smartaccess.SmartAccessMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
	public static Item ACCESS_CARD;

	public static void registerModItems() {
		ACCESS_CARD = Registry.register(Registries.ITEM, SmartAccessMod.id("access_card"),
			new AccessCardItem(new Item.Settings()));

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ModItems::addItemsToRedstoneItemGroup);
	}

	private static void addItemsToRedstoneItemGroup(FabricItemGroupEntries entries) {
		entries.add(ACCESS_CARD);
	}
}