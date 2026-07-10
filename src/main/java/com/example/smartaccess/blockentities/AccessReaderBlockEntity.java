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
	private int signalDuration = 2; // 默认2秒，范围2-6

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

	public int getSignalDuration() {
		return signalDuration;
	}

	public void setSignalDuration(int duration) {
		if (duration >= 2 && duration <= 6) {
			this.signalDuration = duration;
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
			long durationMs = entity.signalDuration * 1000L; // 动态持续时间
			if (currentTime - entity.activationTime >= durationMs) {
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
		this.signalDuration = view.getInt("SignalDuration", 2);
	}

	@Override
	protected void writeData(WriteView view) {
		view.putString("AccessCode", accessCode);
		view.putBoolean("IsActive", isActive);
		view.putLong("ActivationTime", activationTime);
		view.putInt("SignalDuration", signalDuration);
	}
}