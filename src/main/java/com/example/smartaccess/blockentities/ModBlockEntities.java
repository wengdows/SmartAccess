package com.example.smartaccess.blockentities;

import com.example.smartaccess.SmartAccessMod;
import com.example.smartaccess.blocks.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModBlockEntities {
	public static BlockEntityType<AccessReaderBlockEntity> ACCESS_READER_BLOCK_ENTITY;
	
	public static void registerModBlockEntities() {
		ACCESS_READER_BLOCK_ENTITY = Registry.register(Registries.BLOCK_ENTITY_TYPE, 
			SmartAccessMod.id("access_reader"),
			FabricBlockEntityTypeBuilder.create(AccessReaderBlockEntity::new, ModBlocks.ACCESS_READER).build());
	}
}