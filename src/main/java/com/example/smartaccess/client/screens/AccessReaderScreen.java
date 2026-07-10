package com.example.smartaccess.client.screens;

import com.example.smartaccess.blockentities.AccessReaderBlockEntity;
import com.example.smartaccess.network.payload.SaveReaderSettingsPayload;
import com.example.smartaccess.screenhandlers.AccessReaderScreenHandler;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class AccessReaderScreen extends HandledScreen<AccessReaderScreenHandler> {
	private TextFieldWidget codeField;
	private ButtonWidget durationButton;
	private int xSize = 200;
	private int ySize = 140;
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

		// 从客户端 BlockEntity 读取当前状态
		BlockEntity blockEntity = this.client.world.getBlockEntity(handler.getPos());
		if (blockEntity instanceof AccessReaderBlockEntity reader) {
			this.currentDuration = reader.getSignalDuration();
		}

		// 卡密输入框
		this.codeField = new TextFieldWidget(this.textRenderer, guiLeft + 20, guiTop + 40, 160, 20, Text.translatable("screen.smartaccess.code"));
		this.codeField.setText(handler.getCode());
		this.codeField.setMaxLength(32);
		this.addDrawableChild(codeField);

		// 红石信号持续时间控制行：【-】【时间】【+】
		int controlY = guiTop + 90;
		int centerX = guiLeft + xSize / 2;

		// 减少按钮
		this.addDrawableChild(ButtonWidget.builder(Text.literal("-"), button -> {
			if (currentDuration > 2) {
				currentDuration--;
				handler.setSignalDuration(currentDuration);
				updateDurationDisplay();
			}
		}).dimensions(centerX - 45, controlY, 24, 20).build());

		// 显示当前持续时间
		this.durationButton = ButtonWidget.builder(Text.literal(currentDuration + "s"), button -> {
		}).dimensions(centerX - 18, controlY, 36, 20).build();
		this.addDrawableChild(durationButton);

		// 增加按钮
		this.addDrawableChild(ButtonWidget.builder(Text.literal("+"), button -> {
			if (currentDuration < 6) {
				currentDuration++;
				handler.setSignalDuration(currentDuration);
				updateDurationDisplay();
			}
		}).dimensions(centerX + 21, controlY, 24, 20).build());

		// 确定按钮
		this.addDrawableChild(ButtonWidget.builder(Text.translatable("screen.smartaccess.set"), button -> {
			String code = codeField.getText();
			if (!code.isEmpty()) {
				handler.setCode(code);
				// 发送网络 packet 到服务端保存
				ClientPlayNetworking.send(new SaveReaderSettingsPayload(handler.getPos(), code, currentDuration));
				this.client.player.closeHandledScreen();
			}
		}).dimensions(guiLeft + 30, guiTop + 118, 60, 20).build());

		// 取消按钮
		this.addDrawableChild(ButtonWidget.builder(Text.translatable("screen.smartaccess.cancel"), button -> {
			this.client.player.closeHandledScreen();
		}).dimensions(guiLeft + 110, guiTop + 118, 60, 20).build());
	}

	private void updateDurationDisplay() {
		this.durationButton.setMessage(Text.literal(currentDuration + "s"));
	}

	@Override
	protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context, mouseX, mouseY, delta);
		super.render(context, mouseX, mouseY, delta);

		// 标题
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.access_reader"),
			guiLeft + (xSize / 2) - (textRenderer.getWidth(Text.translatable("screen.smartaccess.access_reader")) / 2),
			guiTop + 8, 0xFFFFFF);

		// 卡密设置提示
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.reader_code_setting"),
			guiLeft + 20, guiTop + 28, 0xAAAAAA);

		// 信号输出时间设置提示
		context.drawTextWithShadow(this.textRenderer, Text.translatable("screen.smartaccess.signal_duration_setting"),
			guiLeft + 20, guiTop + 78, 0xAAAAAA);

		this.codeField.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
}
