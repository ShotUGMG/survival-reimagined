package net.mcreator.survivalreimagined.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.component.DataComponents;

public class TooltipHandlerProcedure {
	public static String execute(ItemStack itemstack) {
		return ((itemstack.is(ItemTags.create(ResourceLocation.parse("c:food/can_rot"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") >= 0
				&& itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") <= 499 ? "\u00A72 Fresh" : "")
				+ ""
				+ (itemstack.is(ItemTags.create(ResourceLocation.parse("c:food/can_rot"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") >= 500
						&& itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") <= 999 ? "\u00A76 Microbial Spoilage" : "")
				+ (itemstack.is(ItemTags.create(ResourceLocation.parse("c:food/can_rot"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") >= 1000
						&& itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") <= 1499 ? "\u00A74 Spoiling" : "")
				+ (itemstack.is(ItemTags.create(ResourceLocation.parse("c:food/can_rot"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") >= 1500
						&& itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") <= 1999 ? "\u00A78 Rotten" : ""))
				+ "\n"
				+ ((itemstack.is(ItemTags.create(ResourceLocation.parse("c:food/can_rot"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") > 0
						? new java.text.DecimalFormat("\u00A77 ##.##'%' Spoiled").format((float) (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("SpoilageMax") * 0.05)) + "\n"
						: "")
						+ ""
						+ ((itemstack.is(ItemTags.create(ResourceLocation.parse("c:campfire/raw"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("PercentageNumber") > 0
								? " \u00A77" + Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("PercentageNumber")) + "% Cooked"
								: "")
								+ ""
								+ (itemstack.is(ItemTags.create(ResourceLocation.parse("c:campfire/cooked"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("PercentageNumber") > 0
										? " \u00A77" + Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("PercentageNumber")) + "% Burnt"
										: "")
								+ (itemstack.is(ItemTags.create(ResourceLocation.parse("c:campfire/burnt"))) && itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("PercentageNumber") > 0
										? " \u00A77" + Math.round(itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDouble("PercentageNumber")) + "% Charred"
										: "")));
	}
}