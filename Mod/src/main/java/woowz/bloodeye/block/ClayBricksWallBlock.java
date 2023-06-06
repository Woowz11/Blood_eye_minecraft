
package woowz.bloodeye.block;

import woowz.bloodeye.init.BloodEyeModItems;

import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Collections;

public class ClayBricksWallBlock extends WallBlock {
	public ClayBricksWallBlock() {
		super(BlockBehaviour.Properties.of(Material.CLAY, MaterialColor.CLAY).sound(SoundType.GRAVEL).strength(0.6f).dynamicShape());
	}

	@Override
	public List<ItemStack> getDrops(BlockState state, LootContext.Builder builder) {
		List<ItemStack> dropsOriginal = super.getDrops(state, builder);
		if (!dropsOriginal.isEmpty())
			return dropsOriginal;
		return Collections.singletonList(new ItemStack(BloodEyeModItems.CLAY_BRICK.get(), 3));
	}
}
