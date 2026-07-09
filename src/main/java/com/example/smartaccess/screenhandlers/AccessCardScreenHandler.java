package com.example.smartaccess.screenhandlers;

import com.example.smartaccess.items.AccessCardItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class AccessCardScreenHandler extends ScreenHandler {
	private final ItemStack cardStack;
	private String code = "";

	public AccessCardScreenHandler(int syncId, PlayerInventory inventory, ItemStack stack) {
		super(ModScreenHandlers.ACCESS_CARD_SCREEN_HANDLER, syncId);
		this.cardStack = stack;
		this.code = AccessCardItem.getCardCode(stack);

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

	public void saveCode() {
		AccessCardItem.setCardCode(cardStack, code);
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
