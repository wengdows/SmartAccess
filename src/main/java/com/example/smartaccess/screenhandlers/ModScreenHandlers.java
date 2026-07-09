package com.example.smartaccess.screenhandlers;

import com.example.smartaccess.SmartAccessMod;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.math.BlockPos;

public class ModScreenHandlers {
	public static ExtendedScreenHandlerType<AccessCardScreenHandler, ItemStack> ACCESS_CARD_SCREEN_HANDLER;
	public static ExtendedScreenHandlerType<AccessReaderScreenHandler, BlockPos> ACCESS_READER_SCREEN_HANDLER;

	public static void registerScreenHandlers() {
		ACCESS_CARD_SCREEN_HANDLER = Registry.register(Registries.SCREEN_HANDLER,
			SmartAccessMod.id("access_card"),
			new ExtendedScreenHandlerType<>(AccessCardScreenHandler::new, ItemStack.PACKET_CODEC));

		ACCESS_READER_SCREEN_HANDLER = Registry.register(Registries.SCREEN_HANDLER,
			SmartAccessMod.id("access_reader"),
			new ExtendedScreenHandlerType<>(AccessReaderScreenHandler::new, PacketCodec.of((pos, buf) -> buf.writeBlockPos(pos), buf -> buf.readBlockPos())));
	}
}
