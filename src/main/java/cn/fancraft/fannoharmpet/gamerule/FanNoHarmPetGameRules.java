package cn.fancraft.fannoharmpet.gamerule;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

public final class FanNoHarmPetGameRules {
    public static final GameRule<Boolean> PROTECT_WOLF = register("protect_wolf");
    public static final GameRule<Boolean> PROTECT_CAT = register("protect_cat");
    public static final GameRule<Boolean> PROTECT_PARROT = register("protect_parrot");

    private FanNoHarmPetGameRules() {}

    private static GameRule<Boolean> register(String path) {
        // Fabric handles the different vanilla argument types across 26.x.
        return GameRuleBuilder.forBoolean(true)
                .category(GameRuleCategory.MOBS)
                .buildAndRegister(Identifier.fromNamespaceAndPath("fannoharmpet", path));
    }

    public static void init() {
        // Registration happens in static initializers.
    }
}
