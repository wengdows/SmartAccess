package com.example.smartaccess;

import com.example.smartaccess.blockentities.AccessReaderBlockEntity;
import com.example.smartaccess.blocks.ModBlocks;
import com.example.smartaccess.blockentities.ModBlockEntities;
import com.example.smartaccess.components.ModComponents;
import com.example.smartaccess.items.ModItems;
import com.example.smartaccess.network.payload.SaveReaderSettingsPayload;
import com.example.smartaccess.screenhandlers.ModScreenHandlers;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.entity.BlockEntity;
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

		// 注册网络 payload
		PayloadTypeRegistry.playC2S().register(SaveReaderSettingsPayload.ID, SaveReaderSettingsPayload.CODEC);

		// 注册服务端网络 receiver
		ServerPlayNetworking.registerGlobalReceiver(SaveReaderSettingsPayload.ID, (payload, context) -> {
			context.server().execute(() -> {
				BlockEntity blockEntity = context.player().getEntityWorld().getBlockEntity(payload.pos());
				if (blockEntity instanceof AccessReaderBlockEntity reader) {
					String code = payload.code();
					if (code != null && !code.isEmpty()) {
						reader.setAccessCode(code);
					}
					reader.setSignalDuration(payload.duration());
				}
			});
		});

		LOGGER.info("Smart Access System loaded!");
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}