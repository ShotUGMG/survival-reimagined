package net.mcreator.survivalreimagined.procedures;

import net.mcreator.survivalreimagined.init.SurvivalReimaginedModItems;
import net.mcreator.survivalreimagined.init.SurvivalReimaginedModBlocks;
import net.mcreator.survivalreimagined.tags.SurvivalReimaginedItemModTags;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ContainerTorchBurnEvents {
	private static final int BURN_INTERVAL = 20;
	private static final int MAX_BURN = 2000;

	private static final Map<ServerLevel, Set<Long>> LOADED_CHUNKS = new ConcurrentHashMap<>();

	public ContainerTorchBurnEvents() {
		NeoForge.EVENT_BUS.register(this);
		
	}

	@SubscribeEvent
	public void onChunkLoad(ChunkEvent.Load event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;

		LOADED_CHUNKS.computeIfAbsent(level, key -> ConcurrentHashMap.newKeySet()).add(event.getChunk().getPos().toLong());
	}

	@SubscribeEvent
	public void onChunkUnload(ChunkEvent.Unload event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;

		Set<Long> chunks = LOADED_CHUNKS.get(level);
		if (chunks != null) {
			chunks.remove(event.getChunk().getPos().toLong());
		}
	}

	@SubscribeEvent
	public void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.getGameTime() % BURN_INTERVAL != 0) return;

		Set<Long> chunks = LOADED_CHUNKS.get(level);
		if (chunks == null || chunks.isEmpty()) return;

		for (long chunkKey : chunks) {
			ChunkPos pos = new ChunkPos(chunkKey);

			LevelChunk chunk = level.getChunkSource().getChunkNow(pos.x, pos.z);

			if (chunk == null) continue;
			for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
				if (blockEntity.isRemoved()) continue;

				if (blockEntity instanceof Container container) {
					burnContainerTorches(container);
				}
			}
		}
	}

	private static void burnContainerTorches(Container container) {
		for (int slot = 0; slot < container.getContainerSize(); slot++) {
			ItemStack stack = container.getItem(slot);
			if (stack.isEmpty()) continue;
			if (!stack.is(SurvivalReimaginedModItems.LIT_CRUDE_TORCH.get())) continue;

			CustomData customData = stack.get(DataComponents.CUSTOM_DATA);

			double burnClock = customData == null ? 0 : customData.copyTag().getDouble("BurnClock");
			double burn = customData == null ? 0 : customData.copyTag().getDouble("Burn");

			burnClock++;

			if (burnClock >= BURN_INTERVAL) {
				burn++;
				burnClock = 0;
			}

			final double finalBurnClock = burnClock;
			final double finalBurn = burn;

			CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> {
				tag.putDouble("BurnClock", finalBurnClock);
				tag.putDouble("Burn", finalBurn);
			});
			stack.setDamageValue((int) burn);
			
			if (burn >= MAX_BURN) {
				ItemStack burntTorch = new ItemStack(SurvivalReimaginedModBlocks.BURNT_TORCH.get());
				burntTorch.setCount(stack.getCount());
				container.setItem(slot, burntTorch);
			}
			container.setChanged();
		}
	}
}