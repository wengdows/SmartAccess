package com.example.smartaccess.client.screens;

import com.example.smartaccess.screenhandlers.AccessReaderScreenHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class AccessReaderScreen extends HandledScreen<AccessReaderScreenHandler> {
	private TextFieldWidget codeField;
	private int xSize = 200;
	private int ySize = 100;
	private int guiLeft;
	private int guiTop;

	public AccessReaderScreen(AccessReaderScreenHandler handler, PlayerInventory inventory, Text title) {
		super(handler, inventory, title);
	}

	@Override
	protected void init() {
		this.guiLeft = (this.width - this.xSize) / 2;
		this.guiTop = (this.height - this.ySize) / 2;

		this.codeField = new TextFieldWidget(this.textRenderer, guiLeft + 20, guiTop + 30, 160, 20, Text.translatable("screen.smartaccess.code"));
		this.codeField.setText(handler.getCode());
		this.codeField.setMaxLength(32);
		this.addDrawableChild(codeField);

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("screen.smartaccess.set"), button -> {
			String code = codeField.getText();
			if (!code.isEmpty()) {
				handler.setCode(code);
				handler.saveCode(this.client.player);
				this.client.player.closeHandledScreen();
			}
		}).dimensions(guiLeft + 65, guiTop + 60, 70, 20).build());

		this.addDrawableChild(ButtonWidget.builder(Text.translatable("screen.smartaccess.cancel"), button -> {
			this.client.player.closeHandledScreen();
		}).dimensions(guiLeft + 140, guiTop + 60, 50, 20).build());
	}

	@Override
	protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context, mouseX, mouseY, delta);
		super.render(context, mouseX, mouseY, delta);

		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.access_reader"), guiLeft + (xSize / 2) - (textRenderer.getWidth(Text.translatable("screen.smartaccess.access_reader")) / 2), guiTop + 10, 0xFFFFFF);
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.set_code"), guiLeft + 20, guiTop + 20, 0xAAAAAA);

		this.codeField.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}
