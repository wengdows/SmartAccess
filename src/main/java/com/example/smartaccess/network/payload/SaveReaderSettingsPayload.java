package com.example.smartaccess.network.payload;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public record SaveReaderSettingsPayload(BlockPos pos, String code, int duration) implements CustomPayload {
	public static final Id<SaveReaderSettingsPayload> ID = new Id<>(Identifier.of("smartaccess", "save_reader_settings"));

	public static final PacketCodec<RegistryByteBuf, SaveReaderSettingsPayload> CODEC = PacketCodec.tuple(
		BlockPos.PACKET_CODEC, SaveReaderSettingsPayload::pos,
		PacketCodecs.STRING, SaveReaderSettingsPayload::code,
		PacketCodecs.INTEGER, SaveReaderSettingsPayload::duration,
		SaveReaderSettingsPayload::new
	);

	@Override
	public Id<? extends CustomPayload> getId() {
		return ID;
	}
}
