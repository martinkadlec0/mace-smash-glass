package harou.mace_smash_glass;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MaceSmashGlass implements ModInitializer {
	public static final String MOD_ID = "mace-smash-glass";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("MaceSmashGlass initialized");

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
			.register((itemGroup) -> itemGroup.addAfter(Items.NETHERITE_HOE, Items.MACE));
	}

	public static boolean shouldInstantBreak(PlayerEntity player, BlockState state) {
		ItemStack heldItem = player.getMainHandStack();

		// Check if player is holding a Mace and the block is in glass/glass_pane tags
		return heldItem.isOf(Items.MACE) && (state.isIn(ConventionalBlockTags.GLASS_BLOCKS) || state.isIn(ConventionalBlockTags.GLASS_PANES));
	}
}