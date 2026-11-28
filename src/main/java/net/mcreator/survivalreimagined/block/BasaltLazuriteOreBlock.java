package net.mcreator.survivalreimagined.block;

import net.neoforged.neoforge.common.util.DeferredSoundType;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

public class BasaltLazuriteOreBlock extends Block {
	public BasaltLazuriteOreBlock() {
		super(BlockBehaviour.Properties.of()
				.sound(new DeferredSoundType(1.0f, 1.0f, () -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("survival_reimagined:basalt_gem/break")), () -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.basalt.step")),
						() -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("survival_reimagined:basalt_gem/place")), () -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.basalt.hit")),
						() -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("survival_reimagined:basalt_gem/place"))))
				.strength(1.25f, 4.2f).requiresCorrectToolForDrops());
	}
}