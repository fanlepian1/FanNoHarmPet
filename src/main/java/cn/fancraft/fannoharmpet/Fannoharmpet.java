package cn.fancraft.fannoharmpet;

import cn.fancraft.fannoharmpet.gamerule.FanNoHarmPetGameRules;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class Fannoharmpet implements ModInitializer {

    @Override
    public void onInitialize() {
        FanNoHarmPetGameRules.init();

        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (!isProtectedTamedPet(entity, player, level)) {
                return InteractionResult.PASS;
            }

            return InteractionResult.FAIL;
        });
    }

    private boolean isProtectedTamedPet(Entity entity, Player attacker, Level level) {
        if (!(entity instanceof TamableAnimal tamable)) {
            return false;
        }

        if (!tamable.isTame()) {
            return false;
        }

        // Owner can always attack their own pet
        if (tamable.isOwnedBy(attacker)) {
            return false;
        }

        // getGameRules() is only on ServerLevel
        if (!(level instanceof ServerLevel serverLevel)) {
            return false;
        }

        // Check gamerule for each pet type
        if (entity instanceof Wolf) {
            return serverLevel.getGameRules().get(FanNoHarmPetGameRules.PROTECT_WOLF);
        } else if (entity instanceof Cat) {
            return serverLevel.getGameRules().get(FanNoHarmPetGameRules.PROTECT_CAT);
        } else if (entity instanceof Parrot) {
            return serverLevel.getGameRules().get(FanNoHarmPetGameRules.PROTECT_PARROT);
        }

        return false;
    }
}
