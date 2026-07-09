package com.example.smartaccess.blocks;

import com.example.smartaccess.blockentities.AccessReaderBlockEntity;
import com.example.smartaccess.items.AccessCardItem;
import com.example.smartaccess.items.ModItems;
import com.example.smartaccess.screenhandlers.AccessReaderScreenHandler;
import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class AccessReaderBlock extends BlockWithEntity {

	public AccessReaderBlock(Settings settings) {
		super(settings);
		this.setDefaultState(this.stateManager.getDefaultState().with(Properties.HORIZONTAL_FACING, Direction.NORTH));
	}

	@Override
	protected MapCodec<? extends AccessReaderBlock> getCodec() {
		return createCodec(AccessReaderBlock::new);
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		builder.add(Properties.HORIZONTAL_FACING);
	}

	@Override
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
		return new AccessReaderBlockEntity(pos, state);
	}

	@Override
	protected BlockRenderType getRenderType(BlockState state) {
		return BlockRenderType.MODEL;
	}

	@Override
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (!(blockEntity instanceof AccessReaderBlockEntity)) {
			return ActionResult.PASS;
		}

		AccessReaderBlockEntity readerEntity = (AccessReaderBlockEntity) blockEntity;

		if (stack.isOf(ModItems.ACCESS_CARD)) {
			if (!world.isClient()) {
				if (!readerEntity.hasCode()) {
					player.sendMessage(Text.translatable("message.smartaccess.reader_not_configured"), true);
					return ActionResult.SUCCESS;
				}

				String cardCode = AccessCardItem.getCardCode(stack);
				if (cardCode.isEmpty()) {
					player.sendMessage(Text.translatable("message.smartaccess.card_not_configured"), true);
					return ActionResult.SUCCESS;
				}

				if (readerEntity.validateCode(cardCode)) {
					readerEntity.activateRedstone();
					player.sendMessage(Text.translatable("message.smartaccess.access_granted"), true);
				} else {
					player.sendMessage(Text.translatable("message.smartaccess.access_denied"), true);
				}
			}
			return ActionResult.SUCCESS;
		}

		if (player.isSneaking() && !readerEntity.hasCode()) {
			if (!world.isClient()) {
				player.openHandledScreen(createScreenHandlerFactory(pos));
			}
			return ActionResult.SUCCESS;
		}

		return ActionResult.PASS;
	}

	@Override
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (!(blockEntity instanceof AccessReaderBlockEntity)) {
			return ActionResult.PASS;
		}

		AccessReaderBlockEntity readerEntity = (AccessReaderBlockEntity) blockEntity;

		if (player.isSneaking() && !readerEntity.hasCode()) {
			if (!world.isClient()) {
				player.openHandledScreen(createScreenHandlerFactory(pos));
			}
			return ActionResult.SUCCESS;
		}

		return ActionResult.PASS;
	}

	private ExtendedScreenHandlerFactory<BlockPos> createScreenHandlerFactory(BlockPos pos) {
		return new ExtendedScreenHandlerFactory<>() {
			@Override
			public Text getDisplayName() {
				return Text.translatable("screen.smartaccess.access_reader");
			}

			@Override
			public ScreenHandler createMenu(int syncId, PlayerInventory inventory, PlayerEntity player) {
				return new AccessReaderScreenHandler(syncId, inventory, pos);
			}

			@Override
			public BlockPos getScreenOpeningData(ServerPlayerEntity player) {
				return pos;
			}
		};
	}

	@Override
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
		if (!world.isClient() && placer instanceof PlayerEntity) {
			PlayerEntity player = (PlayerEntity) placer;
			BlockEntity blockEntity = world.getBlockEntity(pos);
			if (blockEntity instanceof AccessReaderBlockEntity) {
				AccessReaderBlockEntity readerEntity = (AccessReaderBlockEntity) blockEntity;
				if (!readerEntity.hasCode()) {
					player.openHandledScreen(createScreenHandlerFactory(pos));
				}
			}
		}
	}

	@Override
	protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
		world.updateComparators(pos, state.getBlock());
	}

	@Override
	protected boolean emitsRedstonePower(BlockState state) {
		return true;
	}

	@Override
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (!(blockEntity instanceof AccessReaderBlockEntity)) {
			return 0;
		}

		AccessReaderBlockEntity readerEntity = (AccessReaderBlockEntity) blockEntity;
		Direction facing = state.get(Properties.HORIZONTAL_FACING);

		if (direction == facing.getOpposite()) {
			return readerEntity.isActive() ? 10 : 0;
		}

		return 0;
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
		return world.isClient() ? null : (world1, pos, state1, blockEntity) -> {
			if (blockEntity instanceof AccessReaderBlockEntity) {
				AccessReaderBlockEntity.tick(world1, pos, state1, (AccessReaderBlockEntity) blockEntity);
			}
		};
	}

	@Override
	public BlockState getPlacementState(ItemPlacementContext ctx) {
		return this.getDefaultState().with(Properties.HORIZONTAL_FACING, ctx.getHorizontalPlayerFacing().getOpposite());
	}
}
