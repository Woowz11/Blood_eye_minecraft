package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModItems;

import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class PirateBombProjectileHitsBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
		if (immediatesourceentity == null)
			return;
		if (!((world.getBlockState(new BlockPos(x, y, z))).getBlock() instanceof LiquidBlock || (world.getBlockState(new BlockPos(x, y + 1, z))).getBlock() instanceof LiquidBlock)) {
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, (immediatesourceentity.getX()), (immediatesourceentity.getY()), (immediatesourceentity.getZ()), 4, Explosion.BlockInteraction.BREAK);
		} else {
			if (world instanceof Level _level && !_level.isClientSide()) {
				ItemEntity entityToSpawn = new ItemEntity(_level, (immediatesourceentity.getX()), (immediatesourceentity.getY()), (immediatesourceentity.getZ()), new ItemStack(BloodEyeModItems.CANNONBALL_BOMB.get()));
				entityToSpawn.setPickUpDelay(20);
				_level.addFreshEntity(entityToSpawn);
			}
		}
	}
}
