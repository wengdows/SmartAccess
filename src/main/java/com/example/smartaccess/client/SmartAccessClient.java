package com.example.smartaccess.client;

import com.example.smartaccess.client.screens.AccessCardScreen;
import com.example.smartaccess.client.screens.AccessReaderScreen;
import com.example.smartaccess.screenhandlers.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class SmartAccessClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HandledScreens.register(ModScreenHandlers.ACCESS_CARD_SCREEN_HANDLER, AccessCardScreen::new);
		HandledScreens.register(ModScreenHandlers.ACCESS_READER_SCREEN_HANDLER, AccessReaderScreen::new);
	}
}