package net.yiran.jei_mob_spawn.jei;

import net.yiran.jei_mob_spawn.JeiMobSpawn;
import net.yiran.jei_mob_spawn.jei.recipes.MobSpawnRecipeCategory;
import net.yiran.jei_mob_spawn.jei.stack.BiomeIngredient;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.registration.IModIngredientRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.yiran.jei_ores.compat.jei.stack.IBiomeIngredient;

@JeiPlugin
public class JeiMobSpawnPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(JeiMobSpawn.MODID, JeiMobSpawn.MODID);
    }

    @Override
    public void registerIngredients(IModIngredientRegistration registration) {
        if (!JeiMobSpawn.oresLoaded) {
            registration.register(
                    BiomeIngredient.INSTANCE,
                    Minecraft.getInstance().level.registryAccess().registryOrThrow(Registries.BIOME).stream().toList(),
                    BiomeIngredient.INSTANCE,
                    BiomeIngredient.INSTANCE
            );
        }
    }

    public static <T extends IIngredientType<Biome> & IIngredientHelper<Biome> & IIngredientRenderer<Biome>> T getBiomeIngredients() {
        if (JeiMobSpawn.oresLoaded) {
            return (T) IBiomeIngredient.INSTANCE;
        } else {
            return (T) BiomeIngredient.INSTANCE;
        }
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new MobSpawnRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(MobSpawnRecipeCategory.recipeType, Minecraft.getInstance().level.registryAccess().registryOrThrow(Registries.BIOME).stream().toList());
    }
}
