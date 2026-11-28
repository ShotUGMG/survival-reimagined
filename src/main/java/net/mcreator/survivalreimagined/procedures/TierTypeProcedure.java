package net.mcreator.survivalreimagined.procedures;

import net.minecraft.world.item.ItemStack;

import net.mcreator.survivalreimagined.init.SurvivalReimaginedModItems;

public class TierTypeProcedure {
	public static String execute(ItemStack itemstack) {
		if (itemstack.getItem() == SurvivalReimaginedModItems.BACKPACK_T_1.get()) {
			return "\u00A77 Tier 1";
		} else if (itemstack.getItem() == SurvivalReimaginedModItems.BACKPACK_T_2.get()) {
			return "\u00A77 Tier 2";
		} else if (itemstack.getItem() == SurvivalReimaginedModItems.BACKPACK_T_3.get()) {
			return "\u00A77 Tier 3";
		}
		return "\n";
	}
}