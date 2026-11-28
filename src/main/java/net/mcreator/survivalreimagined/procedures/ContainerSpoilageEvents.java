package net.mcreator.survivalreimagined.procedures;

import net.mcreator.survivalreimagined.tags.SurvivalReimaginedItemModTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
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
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ContainerSpoilageEvents {
    private static final int SPOILAGE_INTERVAL = 120;
    private static final int MAX_SPOILAGE = 2000;

    private static final Map<ServerLevel, Set<Long>> LOADED_CHUNKS = new ConcurrentHashMap<>();

    public ContainerSpoilageEvents() {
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
        if (chunks != null) chunks.remove(event.getChunk().getPos().toLong());
    }

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (level.getGameTime() % SPOILAGE_INTERVAL != 0) return;

        Set<Long> chunks = LOADED_CHUNKS.get(level);
        if (chunks == null || chunks.isEmpty()) return;

        for (long chunkKey : chunks) {
            ChunkPos pos = new ChunkPos(chunkKey);

            LevelChunk chunk = level.getChunkSource().getChunkNow(pos.x, pos.z);
            if (chunk == null) continue;

            for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
                if (blockEntity.isRemoved()) continue;
                if (!blockEntity.getBlockState().is(SurvivalReimaginedItemModTags.Blocks.CONTAINERS)) continue;
                if (blockEntity instanceof Container container) spoilContainer(container, level);
            }
        }
    }

    private static void spoilContainer(Container container, Level containerLevel) {
        for (int slot = 0; slot < container.getContainerSize(); slot++) {
            ItemStack stack = container.getItem(slot);
            if (stack.isEmpty()) continue;
            if (!stack.is(SurvivalReimaginedItemModTags.Items.SPOILABLE)) continue;


            CustomData customData = stack.get(DataComponents.CUSTOM_DATA);

            double currentSpoilage = customData == null ? 0 : customData.copyTag().getDouble("SpoilageMax");
            if (currentSpoilage >= MAX_SPOILAGE) continue;
            double newSpoilage = Math.min(currentSpoilage + 1, MAX_SPOILAGE);
            CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putDouble("SpoilageMax", newSpoilage));
            container.setChanged();

            if (containerLevel instanceof ServerLevel serverLevel) {
				for (ServerPlayer player : serverLevel.players()) {
					for (int menuSlot = 0; menuSlot < player.containerMenu.slots.size(); menuSlot++) {
						Slot menuSlotEntry = player.containerMenu.slots.get(menuSlot);

						if (menuSlotEntry.getItem() == stack) {
							player.connection.send(
								new ClientboundContainerSetSlotPacket(
									player.containerMenu.containerId,
									player.containerMenu.incrementStateId(),
									menuSlot, stack.copy()
								)
							);
						}
					}
				}
        	}
        }
    }
}
