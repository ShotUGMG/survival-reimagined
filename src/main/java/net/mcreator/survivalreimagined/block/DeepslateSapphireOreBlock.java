package net.mcreator.survivalreimagined.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

public class DeepslateSapphireOreBlock extends Block {
	public DeepslateSapphireOreBlock() {
		super(BlockBehaviour.Properties.of()
				.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("survival_reimagined:deepslate_gem/break")),
						() -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.deepslate.step")), () -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("survival_reimagined:deepslate_gem/place")),
						() -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.deepslate.hit")), () -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("survival_reimagined:deepslate_gem/place"))))
				.strength(4.5f, 3f).requiresCorrectToolForDrops());
	}
}