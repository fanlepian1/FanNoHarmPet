package cn.fancraft.fannoharmpet.mixin;

import cn.fancraft.fannoharmpet.gamerule.FanNoHarmPetGameRules;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TamableAnimal.class)
public class TamableAnimalMixin {

    @Inject(method = "canAttack", at = @At("HEAD"), cancellable = true)
    private void onCanAttack(LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
        TamableAnimal self = (TamableAnimal) (Object) this;

        // Only apply to tamed animals
        if (!self.isTame()) {
            return;
        }

        // Check if target is a player
        if (!(target instanceof Player)) {
            return;
        }

        // getGameRules() is only on ServerLevel
        if (!(self.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        // Check gamerule for each pet type
        boolean shouldPrevent = false;
        if (self instanceof Wolf) {
            shouldPrevent = serverLevel.getGameRules().get(FanNoHarmPetGameRules.PROTECT_WOLF);
        } else if (self instanceof Cat) {
            shouldPrevent = serverLevel.getGameRules().get(FanNoHarmPetGameRules.PROTECT_CAT);
        } else if (self instanceof Parrot) {
            shouldPrevent = serverLevel.getGameRules().get(FanNoHarmPetGameRules.PROTECT_PARROT);
        }

        if (shouldPrevent) {
            cir.setReturnValue(false);
        }
    }
}
