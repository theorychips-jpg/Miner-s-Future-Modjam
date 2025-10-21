
package minersfutureee.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class NoUseItem extends Item {
	public NoUseItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
