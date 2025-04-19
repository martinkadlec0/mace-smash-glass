package harou.mace_smash_glass.mixin;

import harou.mace_smash_glass.MaceSmashGlass;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
    private void onGetBlockBreakingSpeed(BlockState state, CallbackInfoReturnable<Float> cir) {
        PlayerEntity player = (PlayerEntity)(Object)this;
     
        if (MaceSmashGlass.shouldInstantBreak(player, state)) {
            float currentSpeed = cir.getReturnValue();

            // Multiply instead of constant value to make sure
            // effects such as mining fatigue still apply
            cir.setReturnValue(currentSpeed * 10.0F);
        }
    }

    @Inject(method = "getBlockBreakingSpeed", at = @At("HEAD"))
    private void onBlockBreak(BlockState state, CallbackInfoReturnable<Float> cir) {
        PlayerEntity player = (PlayerEntity)(Object)this;

        float rng = player.getWorld().random.nextFloat();
                
        if (MaceSmashGlass.shouldInstantBreak(player, state) && rng < 1f) {
            player.getMainHandStack().setDamage(player.getMainHandStack().getDamage());
        }
    }
}