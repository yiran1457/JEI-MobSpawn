package net.yiran.jei_mob_spawn.jei.recipes;

import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import net.minecraft.world.entity.SpawnPlacements;
import net.yiran.jei_mob_spawn.JeiMobSpawn;
import net.yiran.jei_mob_spawn.jei.JeiMobSpawnPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;

import java.util.List;

@SuppressWarnings("removal")
public class MobSpawnRecipeCategory extends AbstractRecipeCategory<Biome> {
    public static RecipeType<Biome> recipeType = RecipeType.create(JeiMobSpawn.MODID, "spawn_mob", Biome.class);

    public MobSpawnRecipeCategory(IGuiHelper guiHelper) {
        super(
                recipeType,
                Component.translatable("jei.category.jei_mob_pawn.spawn_mob"),
                guiHelper.createDrawableItemLike(Items.FOX_SPAWN_EGG),
                160,
                220
        );
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, Biome biome, IFocusGroup iFocusGroup) {
        builder.addSlot(RecipeIngredientRole.INPUT, getWidth() / 4, 0)
                .setStandardSlotBackground()
                .addIngredient(JeiMobSpawnPlugin.getBiomeIngredients(), biome);
        builder.addSlotToWidget(RecipeIngredientRole.RENDER_ONLY, (iRecipeExtrasBuilder, o, list) -> {
            iRecipeExtrasBuilder.addText(Component.translatable(getResourceLocation(biome).toLanguageKey("biome")), getWidth(), 10)
                    .setPosition(getWidth() / 4+24, 4);
        });
        int index;
        int index2 = 0;
        for (MobCategory spawnerType : biome.getMobSettings().getSpawnerTypes()) {
            List<MobSpawnSettings.SpawnerData> spawnerDataList = biome.getMobSettings().getMobs(spawnerType).unwrap();
            if (spawnerDataList.isEmpty()) {
                continue;
            }
            index = -18;
            index2 += 30;
            int finalIndex2 = index2;
            builder.addSlotToWidget(RecipeIngredientRole.RENDER_ONLY, (iRecipeExtrasBuilder, o, list) -> {
                iRecipeExtrasBuilder.addText(Component.translatableWithFallback("MobCategory." + spawnerType.getName() + ".name", spawnerType.getName()), getWidth(), 10)
                        .setPosition(0, finalIndex2 - 11);
            });
            for (MobSpawnSettings.SpawnerData spawnerData : spawnerDataList) {
                Item item =net.minecraftforge.common.ForgeSpawnEggItem.fromEntityType(spawnerData.type);
                if (item == null) {
                    item = Items.STRUCTURE_VOID;
                }
                index += 18;
                if (index > getWidth()) {
                    index = 0;
                    index2 += 18;
                }
                builder.addSlot(RecipeIngredientRole.OUTPUT, index, index2)
                        .setStandardSlotBackground()
                        .addTooltipCallback((iRecipeSlotView, components) -> {
                            components.clear();
                            components.add(Component.translatable("jei_mob_spawn.type.tooltip", Component.translatable(spawnerData.type.getDescriptionId())));
                            components.add(Component.translatable("jei_mob_spawn.weight.tooltip", spawnerData.getWeight()));
                            components.add(Component.translatable("jei_mob_spawn.maxCount.tooltip", spawnerData.maxCount));
                            components.add(Component.translatable("jei_mob_spawn.minCount.tooltip", spawnerData.minCount));
                            components.add(Component.translatable("jei_mob_spawn.spawnType.tooltip", Component.translatable("spawnType."+SpawnPlacements.getPlacementType(spawnerData.type).name()+".name")));
                            components.add(Component.translatable("jei_mob_spawn.heightType.tooltip", Component.translatable("heightType."+SpawnPlacements.getHeightmapType(spawnerData.type).name()+".name")));
                        })
                        .addItemLike(item);
            }
        }
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, Biome recipe, IFocusGroup focuses) {
        for (IRecipeSlotDrawable slot : builder.getRecipeSlots().getSlots()) {
        }
    }

    public static ResourceLocation getResourceLocation(Biome biome) {
        return Minecraft.getInstance().level.registryAccess().registryOrThrow(Registries.BIOME).getKey(biome);
    }
}
