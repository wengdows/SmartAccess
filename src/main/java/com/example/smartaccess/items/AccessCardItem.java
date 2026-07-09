package com.example.smartaccess.items;

import com.example.smartaccess.components.ModComponents;
import com.example.smartaccess.screenhandlers.AccessCardScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class AccessCardItem extends Item {

	public AccessCardItem(Settings settings) {
		super(settings);
	}

	@Override
	public ActionResult use(World world, PlayerEntity user, Hand hand) {
		if (!world.isClient()) {
			ItemStack stack = user.getStackInHand(hand);

			user.openHandledScreen(new ExtendedScreenHandlerFactory<ItemStack>() {
				@Override
				public Text getDisplayName() {
					return Text.translatable("screen.smartaccess.access_card");
				}

				@Override
				public ScreenHandler createMenu(int syncId, PlayerInventory inventory, PlayerEntity player) {
					return new AccessCardScreenHandler(syncId, inventory, stack);
				}

				@Override
				public ItemStack getScreenOpeningData(ServerPlayerEntity player) {
					return stack;
				}
			});
		}
		return ActionResult.SUCCESS;
	}

	public static String getCardCode(ItemStack stack) {
		return stack.getOrDefault(ModComponents.ACCESS_CARD_CODE, "");
	}

	public static void setCardCode(ItemStack stack, String code) {
		stack.set(ModComponents.ACCESS_CARD_CODE, code);
	}

	public static boolean hasCardCode(ItemStack stack) {
		return stack.contains(ModComponents.ACCESS_CARD_CODE) && !getCardCode(stack).isEmpty();
	}
}
