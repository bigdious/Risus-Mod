package bigdious.risus.datagen.helpers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

public abstract class RisusCraftingProvider extends RecipeProvider {
	protected RisusCraftingProvider(RecipeOutput output, HolderLookup.Provider registries) {
		super(registries, output);
	}
}

