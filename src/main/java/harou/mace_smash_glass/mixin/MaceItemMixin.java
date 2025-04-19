package harou.mace_smash_glass.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.MaceItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

@Mixin(MaceItem.class)
public class MaceItemMixin {
	@Inject(method = "canMine", at = @At("HEAD"), cancellable = true)
	private void onCanMine(BlockState state, World world, BlockPos pos, PlayerEntity miner, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(true);
	}
}