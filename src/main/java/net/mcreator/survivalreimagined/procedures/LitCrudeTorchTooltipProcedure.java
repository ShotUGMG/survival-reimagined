package net.mcreator.survivalreimagined.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;

import java.util.Locale;

public class LitCrudeTorchTooltipProcedure {
	public static String execute(ItemStack itemstack) {
		double percentage = 0;
		double burn = 0;
		burn = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("Burn");
		percentage = 100.0 - (burn / 2000.0 * 100.0);
		percentage = Math.max(0, Math.min(100, percentage));
		return " \u00A77Burn Life: " + String.format(Locale.ROOT, "%.1f", percentage) + "%";
	}
}