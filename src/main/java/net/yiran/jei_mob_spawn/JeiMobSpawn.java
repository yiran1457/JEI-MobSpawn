package net.yiran.jei_mob_spawn;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(JeiMobSpawn.MODID)
public class JeiMobSpawn {
    public static final String MODID = "jei_mob_spawn";
    public static boolean oresLoaded = ModList.get().isLoaded("jei_ores");
    private static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation id(String path) {
        return new ResourceLocation("MODID", path);
    }

    public JeiMobSpawn() {

    }

}
