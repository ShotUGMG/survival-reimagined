package net.mcreator.survivalreimagined.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

import com.mojang.blaze3d.platform.InputConstants;

public class DisplayInfoRunesGemsProcedure {
	public static String execute(ItemStack itemstack) {
		String runeTypeText = "";
		String runeTypeGem = "";
		String sapphireInfo = "";
		String runeInfo = "";
		String amberInfo = "";
		String diamondInfo = "";
		String emeraldInfo = "";
		String rubyInfo = "";
		String lapisInfo = "";
		runeTypeGem = "\u00A78Unknown";
		runeTypeText = "\u00A78Unknown";
		sapphireInfo = "\u00A77Weapons: " + "\n" + " \u00A78Ocean's Wrath grows by defeating aquatic mobs" + "\n" + "\u00A77Armor: " + "\n" + " \u00A78Grants Dolphin's Grace while underwater" + "\n" + "\u00A77Tools: " + "\n"
				+ " \u00A78Increases underwater mining speed";
		amberInfo = "\u00A77Weapons: " + "\n" + " \u00A78Has chance to ignite enemies" + "\n" + "\u00A77Armor: " + "\n" + " \u00A78Full set can grant Fire Resistance" + "\n" + "\u00A77Tools: " + "\n"
				+ " \u00A78Grants bonus drops from certain blocks";
		diamondInfo = "\u00A77Weapons: " + "\n" + " \u00A78Undead kills progress Unbreaking I - IV" + "\n" + "\u00A77Armor: " + "\n" + " \u00A78Can grant Resistance when hit" + "\n" + "\u00A77Tools: " + "\n"
				+ " \u00A78Ore mining progresses Unbreaking I - IV";
		emeraldInfo = "\u00A77Weapons: " + "\n" + " \u00A78Illager kills can drop Rough Emerald" + "\n" + "\u00A77Armor: " + "\n" + " \u00A78Can grant Hero of the Village" + "\n" + "\u00A77Tools: " + "\n"
				+ " \u00A78Can drop Rough Emerald while mining";
		rubyInfo = "\u00A77Weapons: " + "\n" + " \u00A78Kills can restore health" + "\n" + "\u00A77Armor: " + "\n" + " \u00A78Full set can heal and regenerate at low health" + "\n" + "\u00A77Tools: " + "\n" + " \u00A78Can repair itself while mining";
		lapisInfo = "\u00A77Weapons: " + "\n" + " \u00A78Kills can grant extra expierence" + "\n" + "\u00A77Armor: " + "\n" + " \u00A78Periodically grants experience" + "\n" + "\u00A77Tools: " + "\n" + " \u00A78Mining can spawn experience orbs";
		if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:rune_type/gold")))) {
			runeTypeText = " \u00A76Gold";
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:rune_type/silver")))) {
			runeTypeText = " \u00A7fSilver";
		}
		if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/amber")))) {
			runeTypeGem = "\u00A76Amber";
			runeInfo = amberInfo;
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/diamond")))) {
			runeTypeGem = "\u00A7bDiamond";
			runeInfo = diamondInfo;
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/emerald")))) {
			runeTypeGem = "\u00A72Emerald";
			runeInfo = emeraldInfo;
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/lapis")))) {
			runeTypeGem = "\u00A71Lapis";
			runeInfo = lapisInfo;
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/ruby")))) {
			runeTypeGem = "\u00A74Ruby";
			runeInfo = rubyInfo;
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/sapphire")))) {
			runeTypeGem = "\u00A71Sapphire";
			runeInfo = sapphireInfo;
		} else if (itemstack.is(ItemTags.create(ResourceLocation.parse("c:runes/empty")))) {
			runeTypeGem = "Empty";
			runeInfo = "\u00A78Unknown";
		}
		if (InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), InputConstants.KEY_LSHIFT)) {
			return " \u00A77Rune Type:" + runeTypeText + "\n" + " \u00A77Crystal: " + runeTypeGem + "\n" + "\u00A78Hold [\u00A77Shift\u00A78] for more info" + "\n" + "\n" + " \u00A7fItem and Effects:" + "\n" + runeInfo;
		}
		return " \u00A77Rune Type:" + runeTypeText + "\n" + " \u00A77Crystal: " + runeTypeGem + "\n" + "\u00A78Hold [\u00A77Shift\u00A78] for more info";
	}
}