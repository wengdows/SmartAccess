package com.example.smartaccess.items;

import com.example.smartaccess.SmartAccessMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
	public static final Item ACCESS_CARD = new AccessCardItem(new Item.Settings());
	
	public static void registerModItems() {
		Registry.register(Registries.ITEM, SmartAccessMod.id("access_card"), ACCESS_CARD);
		
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ModItems::addItemsToRedstoneItemGroup);
	}
	
	private static void addItemsToRedstoneItemGroup(FabricItemGroupEntries entries) {
		entries.add(ACCESS_CARD);
	}
}