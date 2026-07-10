package com.example.smartaccess.screenhandlers;

import com.example.smartaccess.blockentities.AccessReaderBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;

public class AccessReaderScreenHandler extends ScreenHandler {
	private final BlockPos pos;
	private String code = "";
	private int signalDuration = 2;

	public AccessReaderScreenHandler(int syncId, PlayerInventory inventory, BlockPos pos) {
		super(ModScreenHandlers.ACCESS_READER_SCREEN_HANDLER, syncId);
		this.pos = pos;

		// 从 BlockEntity 读取初始值
		BlockEntity blockEntity = inventory.player.getEntityWorld().getBlockEntity(pos);
		if (blockEntity instanceof AccessReaderBlockEntity reader) {
			this.signalDuration = reader.getSignalDuration();
		}

		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 9; ++j) {
				this.addSlot(new Slot(inventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
			}
		}

		for (int i = 0; i < 9; ++i) {
			this.addSlot(new Slot(inventory, i, 8 + i * 18, 142));
		}
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public BlockPos getPos() {
		return pos;
	}

	public int getSignalDuration() {
		return signalDuration;
	}

	public void setSignalDuration(int duration) {
		if (duration >= 2 && duration <= 6) {
			this.signalDuration = duration;
		}
	}

	public void saveCode(PlayerEntity player) {
		BlockEntity blockEntity = player.getEntityWorld().getBlockEntity(pos);
		if (blockEntity instanceof AccessReaderBlockEntity) {
			AccessReaderBlockEntity readerEntity = (AccessReaderBlockEntity) blockEntity;
			readerEntity.setAccessCode(code);
			readerEntity.setSignalDuration(signalDuration);
		}
	}

	public boolean isCodeSet(PlayerEntity player) {
		BlockEntity blockEntity = player.getEntityWorld().getBlockEntity(pos);
		if (blockEntity instanceof AccessReaderBlockEntity) {
			return ((AccessReaderBlockEntity) blockEntity).hasCode();
		}
		return false;
	}

	@Override
	public boolean canUse(PlayerEntity player) {
		return true;
	}

	@Override
	public ItemStack quickMove(PlayerEntity player, int slotIndex) {
		Slot slot = this.slots.get(slotIndex);
		if (slot == null || !slot.hasStack()) {
			return ItemStack.EMPTY;
		}

		ItemStack stack = slot.getStack();
		ItemStack newStack = stack.copy();

		if (slotIndex < 36) {
			if (!this.insertItem(stack, 36, this.slots.size(), true)) {
				return ItemStack.EMPTY;
			}
		} else {
			if (!this.insertItem(stack, 0, 36, false)) {
				return ItemStack.EMPTY;
			}
		}

		if (stack.isEmpty()) {
			slot.setStack(ItemStack.EMPTY);
		} else {
			slot.markDirty();
		}

		return newStack;
	}
}