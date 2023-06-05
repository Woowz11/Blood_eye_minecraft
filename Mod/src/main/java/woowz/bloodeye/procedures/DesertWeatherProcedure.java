package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModParticleTypes;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class DesertWeatherProcedure {
	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.player.level, event.player.getX(), event.player.getY(), event.player.getZ());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z) {
		execute(null, world, x, y, z);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
		if (world.getLevelData().isRaining()) {
			if (world.getBiome(new BlockPos(x, y, z)).value().getBaseTemperature() * 100f >= 200) {
				if (!((world.getBlockState(new BlockPos(x, y + 1, z))).getBlock() instanceof LiquidBlock)) {
					if (world.isClientSide()) {
						if (world.canSeeSkyFromBelowWater(new BlockPos(x + 2, y, z + 2)) || world.canSeeSkyFromBelowWater(new BlockPos(x + 2, y, z + 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x + 2, y, z))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x + 2, y, z - 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x + 2, y, z - 2)) || world.canSeeSkyFromBelowWater(new BlockPos(x + 1, y, z + 2))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x + 1, y, z + 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x + 1, y, z)) || world.canSeeSkyFromBelowWater(new BlockPos(x + 1, y, z - 1))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x + 1, y, z - 2)) || world.canSeeSkyFromBelowWater(new BlockPos(x, y, z + 2)) || world.canSeeSkyFromBelowWater(new BlockPos(x, y, z + 1))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x, y, z)) || world.canSeeSkyFromBelowWater(new BlockPos(x, y, z - 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x, y, z - 2))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x - 1, y, z + 2)) || world.canSeeSkyFromBelowWater(new BlockPos(x - 1, y, z + 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x - 1, y, z))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x - 1, y, z - 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x - 1, y, z - 2)) || world.canSeeSkyFromBelowWater(new BlockPos(x - 2, y, z + 2))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x - 2, y, z + 1)) || world.canSeeSkyFromBelowWater(new BlockPos(x - 2, y, z)) || world.canSeeSkyFromBelowWater(new BlockPos(x - 2, y, z - 1))
								|| world.canSeeSkyFromBelowWater(new BlockPos(x - 2, y, z - 2))) {
							for (int index0 = 0; index0 < (int) (48); index0++) {
								world.addParticle((SimpleParticleType) (BloodEyeModParticleTypes.SAND.get()), (x + GetRandomWithMinusProcedure.execute() * 5), (y + GetRandomWithMinusProcedure.execute() * 5),
										(z + GetRandomWithMinusProcedure.execute() * 5), GetRandomWithMinusProcedure.execute(), GetRandomWithMinusProcedure.execute(), GetRandomWithMinusProcedure.execute());
							}
						}
					}
				}
			}
		}
	}
}
