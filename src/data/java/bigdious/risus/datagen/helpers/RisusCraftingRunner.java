package bigdious.risus.datagen.helpers;

import bigdious.risus.datagen.data.RisusCraftingGenerator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.concurrent.CompletableFuture;

public class RisusCraftingRunner extends RecipeProvider.Runner {
	public RisusCraftingRunner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
		return new RisusCraftingGenerator(output, provider);
	}

	@Override
	public String getName() {
		return "Risus Recipes";
	}
}
