package harou.mace_smash_glass;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.EnchantmentEvents;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MaceSmashGlass implements ModInitializer {
	public static final String MOD_ID = "mace-smash-glass";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("MaceSmashGlass initialized");

		// Add Mace to Tools item group
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
			.register((itemGroup) -> itemGroup.insertAfter(Items.NETHERITE_HOE, Items.MACE));
		
		// Allow Silk Touch enchantment on Mace using Fabric API
		EnchantmentEvents.ALLOW_ENCHANTING.register((enchantment, target, context) -> {
			if (target.is(Items.MACE) && enchantment.is(Enchantments.SILK_TOUCH)) {
				return TriState.TRUE;
			}
			return TriState.DEFAULT;
		});
	}
}