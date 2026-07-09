package com.example.smartaccess.blockentities;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AccessReaderBlockEntity extends BlockEntity {
	private String accessCode = "";
	private boolean isActive = false;
	private long activationTime = 0;
	private static final long ACTIVE_DURATION = 2000;

	public AccessReaderBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.ACCESS_READER_BLOCK_ENTITY, pos, state);
	}

	public boolean hasCode() {
		return accessCode != null && !accessCode.isEmpty();
	}

	public boolean validateCode(String code) {
		return hasCode() && accessCode.equals(code);
	}

	public void setAccessCode(String code) {
		if (!hasCode()) {
			this.accessCode = code;
			this.markDirty();
		}
	}

	public boolean isActive() {
		return isActive;
	}

	public void activateRedstone() {
		this.isActive = true;
		this.activationTime = System.currentTimeMillis();
		this.markDirty();
		if (this.getWorld() != null) {
			BlockState state = this.getCachedState();
			this.getWorld().updateComparators(this.pos, state.getBlock());
		}
	}

	public static void tick(World world, BlockPos pos, BlockState state, AccessReaderBlockEntity entity) {
		if (entity.isActive) {
			long currentTime = System.currentTimeMillis();
			if (currentTime - entity.activationTime >= ACTIVE_DURATION) {
				entity.isActive = false;
				entity.markDirty();
				world.updateComparators(pos, state.getBlock());
			}
		}
	}

	@Override
	protected void readData(ReadView view) {
		this.accessCode = view.getString("AccessCode", "");
		this.isActive = view.getBoolean("IsActive", false);
		this.activationTime = view.getLong("ActivationTime", 0L);
	}

	@Override
	protected void writeData(WriteView view) {
		view.putString("AccessCode", accessCode);
		view.putBoolean("IsActive", isActive);
		view.putLong("ActivationTime", activationTime);
	}
}
