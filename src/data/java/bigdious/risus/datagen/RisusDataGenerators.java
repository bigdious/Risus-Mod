package bigdious.risus.datagen;

import bigdious.risus.datagen.assets.RisusLangGenerator;
import bigdious.risus.datagen.assets.RisusModels;
import bigdious.risus.datagen.assets.RisusSoundDefinitions;
import bigdious.risus.datagen.data.RisusRegistryDataGenerator;
import bigdious.risus.datagen.helpers.RisusCraftingRunner;
import com.bigdious.risus.Risus;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Risus.MODID)
public class RisusDataGenerators {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		DatapackBuiltinEntriesProvider datapackProvider = new RisusRegistryDataGenerator(packOutput, event.getLookupProvider());
		generator.addProvider(true, datapackProvider);

		generator.addProvider(true, new RisusModels(packOutput));
		generator.addProvider(true, new RisusLangGenerator(packOutput));
		generator.addProvider(true, new RisusSoundDefinitions(packOutput));


		CompletableFuture<HolderLookup.Provider> lookupProvider = datapackProvider.getRegistryProvider();
		generator.addProvider(true, new RisusCraftingRunner(packOutput, lookupProvider));
	}
}
