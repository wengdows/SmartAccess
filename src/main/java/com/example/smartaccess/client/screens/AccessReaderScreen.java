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
	private int ySize = 130;
	private int guiLeft;
	private int guiTop;
	private int currentDuration = 2;

	public AccessReaderScreen(AccessReaderScreenHandler handler, PlayerInventory inventory, Text title) {
		super(handler, inventory, title);
		this.currentDuration = handler.getSignalDuration();
	}

	@Override
	protected void init() {
		this.guiLeft = (this.width - this.xSize) / 2;
		this.guiTop = (this.height - this.ySize) / 2;

		// 卡密输入框
		this.codeField = new TextFieldWidget(this.textRenderer, guiLeft + 20, guiTop + 30, 160, 20, Text.translatable("screen.smartaccess.code"));
		this.codeField.setText(handler.getCode());
		this.codeField.setMaxLength(32);
		this.addDrawableChild(codeField);

		// 红石信号持续时间减少按钮
		this.addDrawableChild(ButtonWidget.builder(Text.literal("-"), button -> {
			if (currentDuration > 2) {
				currentDuration--;
				handler.setSignalDuration(currentDuration);
			}
		}).dimensions(guiLeft + 20, guiTop + 60, 20, 20).build());

		// 显示当前持续时间
		this.addDrawableChild(ButtonWidget.builder(Text.literal(currentDuration + "秒"), button -> {
		}).dimensions(guiLeft + 45, guiTop + 60, 50, 20).build());

		// 红石信号持续时间增加按钮
		this.addDrawableChild(ButtonWidget.builder(Text.literal("+"), button -> {
			if (currentDuration < 6) {
				currentDuration++;
				handler.setSignalDuration(currentDuration);
			}
		}).dimensions(guiLeft + 100, guiTop + 60, 20, 20).build());

		// 确定按钮
		this.addDrawableChild(ButtonWidget.builder(Text.translatable("screen.smartaccess.set"), button -> {
			String code = codeField.getText();
			if (!code.isEmpty()) {
				handler.setCode(code);
				handler.saveCode(this.client.player);
				this.client.player.closeHandledScreen();
			}
		}).dimensions(guiLeft + 20, guiTop + 90, 80, 20).build());

		// 取消按钮
		this.addDrawableChild(ButtonWidget.builder(Text.translatable("screen.smartaccess.cancel"), button -> {
			this.client.player.closeHandledScreen();
		}).dimensions(guiLeft + 110, guiTop + 90, 70, 20).build());
	}

	@Override
	protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context, mouseX, mouseY, delta);
		super.render(context, mouseX, mouseY, delta);

		// 标题
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.access_reader"), guiLeft + (xSize / 2) - (textRenderer.getWidth(Text.translatable("screen.smartaccess.access_reader")) / 2), guiTop + 10, 0xFFFFFF);
		
		// 卡密提示
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.set_code"), guiLeft + 20, guiTop + 20, 0xAAAAAA);
		
		// 红石信号时间提示
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.signal_duration"), guiLeft + 20, guiTop + 52, 0xAAAAAA);

		this.codeField.render(context, mouseX, mouseY, delta);

		// 更新显示按钮文本
		((ButtonWidget)this.children().toArray()[3]).setMessage(Text.literal(currentDuration + "秒"));
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}