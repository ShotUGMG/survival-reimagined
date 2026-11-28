package net.mcreator.survivalreimagined.item.inventory;

import net.neoforged.neoforge.items.ComponentItemHandler;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.common.MutableDataComponentHolder;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.component.DataComponents;

import net.mcreator.survivalreimagined.world.inventory.BackpackGUI3Menu;
import net.mcreator.survivalreimagined.init.SurvivalReimaginedModItems;

import javax.annotation.Nonnull;

@EventBusSubscriber
public class BackpackT3InventoryCapability extends ComponentItemHandler {
	@SubscribeEvent
	public static void onItemDropped(ItemTossEvent event) {
		if (event.getEntity().getItem().getItem() == SurvivalReimaginedModItems.BACKPACK_T_3.get()) {
			Player player = event.getPlayer();
			if (player.containerMenu instanceof BackpackGUI3Menu)
				player.closeContainer();
		}
	}

	public BackpackT3InventoryCapability(MutableDataComponentHolder parent) {
		super(parent, DataComponents.CONTAINER, 27);
	}

	@Override
	public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
		return stack.getItem() != SurvivalReimaginedModItems.BACKPACK_T_3.get();
	}

	@Override
	public ItemStack getStackInSlot(int slot) {
		return super.getStackInSlot(slot).copy();
	}
}