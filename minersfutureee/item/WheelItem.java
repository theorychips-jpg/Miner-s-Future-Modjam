
package minersfutureee.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class WheelItem extends Item {
	public WheelItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
