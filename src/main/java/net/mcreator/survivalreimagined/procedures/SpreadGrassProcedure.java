package net.mcreator.survivalreimagined.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.survivalreimagined.init.SurvivalReimaginedModBlocks;

public class SpreadGrassProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double radius = 0;
		boolean isDirt = false;
		BlockPos checkPos = BlockPos.ZERO;
		radius = 3;
		BlockPos currentPos = BlockPos.containing(x, y, z);
		for (int sx = (int) -radius; sx <= (int) radius && !isDirt; sx++) {
			for (int sz = (int) -radius; sz <= (int) radius && !isDirt; sz++) {
				checkPos = currentPos.offset(sx, 0, sz);
				if ((world.getBlockState(checkPos)).getBlock() == SurvivalReimaginedModBlocks.MEDIUM_FERTILITY_DIRT.get() || (world.getBlockState(checkPos)).getBlock() == SurvivalReimaginedModBlocks.HIGH_FERTILITY_DIRT.get())
					isDirt = true;
				if (world instanceof Level _level)
					_level.updateNeighborsAt(BlockPos.containing(x, y, z), _level.getBlockState(BlockPos.containing(x, y, z)).getBlock());
			}
		}
		if (isDirt) {
			if ((world.getBlockState(checkPos)).getBlock() == SurvivalReimaginedModBlocks.HIGH_FERTILITY_DIRT.get()) {
				world.setBlock(checkPos, SurvivalReimaginedModBlocks.HIGH_FERTILITY_GRASS.get().defaultBlockState(), 3);
			} else if ((world.getBlockState(checkPos)).getBlock() == SurvivalReimaginedModBlocks.MEDIUM_FERTILITY_DIRT.get()) {
				world.setBlock(checkPos, SurvivalReimaginedModBlocks.MEDIUM_FERTILITY_GRASS.get().defaultBlockState(), 3);
			}
		}
	}
}