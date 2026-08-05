package net.yourmod;

import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.apoli.power.PowerTypeRegistry;
import io.github.apace100.apoli.power.factory.PowerFactory;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.yourmod.power.FullMoonBoostPower;

@Mod(YourModAddon.MOD_ID)
public class YourModAddon {

    public static final String MOD_ID = "yourmod";

    // Referenced in the origin's JSON "powers" list as: "yourmod:full_moon_boost"
    public static final ResourceLocation FULL_MOON_BOOST_ID =
            new ResourceLocation(MOD_ID, "full_moon_boost");

    public YourModAddon() {
        PowerTypeRegistry.register(FULL_MOON_BOOST_ID,
                new PowerFactory<>(FullMoonBoostPower::new));
    }
}
