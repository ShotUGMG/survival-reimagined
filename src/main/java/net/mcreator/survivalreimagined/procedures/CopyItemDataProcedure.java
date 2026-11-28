package net.mcreator.survivalreimagined.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.ItemStack;

import net.mcreator.survivalreimagined.init.SurvivalReimaginedModItems;

import javax.annotation.Nullable;

@EventBusSubscriber
public class CopyItemDataProcedure {
	@SubscribeEvent
	public static void onItemCraftedAdv(PlayerEvent.ItemCraftedEvent event) {
		if (event != null && event.getEntity() != null) {
			ItemStack _slot1 = event.getInventory().getItem((int) 0);
			ItemStack _slot2 = event.getInventory().getItem((int) 1);
			ItemStack _slot3 = event.getInventory().getItem((int) 2);
			ItemStack _slot4 = event.getInventory().getItem((int) 3);
			ItemStack _slot5 = ItemStack.EMPTY;
			ItemStack _slot6 = ItemStack.EMPTY;
			ItemStack _slot7 = ItemStack.EMPTY;
			ItemStack _slot8 = ItemStack.EMPTY;
			ItemStack _slot9 = ItemStack.EMPTY;
			if (event.getInventory().getContainerSize() > 4) {
				_slot5 = event.getInventory().getItem((int) 4);
				_slot6 = event.getInventory().getItem((int) 5);
				_slot7 = event.getInventory().getItem((int) 6);
				_slot8 = event.getInventory().getItem((int) 7);
				_slot9 = event.getInventory().getItem((int) 8);
			}
			execute(event, event.getCrafting(), _slot5);
		}
	}

	public static void execute(ItemStack itemstack, ItemStack slot5) {
		execute(null, itemstack, slot5);
	}

	private static void execute(@Nullable Event event, ItemStack itemstack, ItemStack slot5) {
		if (itemstack.getItem() == SurvivalReimaginedModItems.BACKPACK_T_2.get() || itemstack.getItem() == SurvivalReimaginedModItems.BACKPACK_T_3.get()) {
			itemstack.applyComponents(slot5.getComponents());
		}
	}
}