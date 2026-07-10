package com.example.smartaccess.components;

import com.example.smartaccess.SmartAccessMod;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;

public class ModComponents {
	public static ComponentType<String> ACCESS_CARD_CODE;

	public static void registerComponents() {
		ACCESS_CARD_CODE = Registry.register(
			Registries.DATA_COMPONENT_TYPE,
			SmartAccessMod.id("access_card_code"),
			ComponentType.<String>builder().packetCodec(PacketCodecs.STRING).build()
		);
	}
}
