
package woowz.bloodeye.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;

public class DataDisketteItem extends Item {
	public DataDisketteItem() {
		super(new Item.Properties().tab(CreativeModeTab.TAB_REDSTONE).stacksTo(1).rarity(Rarity.COMMON));
	}
}
