package com.tk3aoa3.tk3aoa3.datagen;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import com.tk3aoa3.tk3aoa3.material.Tk3Materials;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        // AoA3矿石冶炼成匠魂熔融金属的配方 -- 后续添加
        // 示例: MeltingRecipeBuilder.melting(...)
    }
}
