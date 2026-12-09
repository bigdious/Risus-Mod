package bigdious.risus.datagen.assets;

import com.bigdious.risus.Risus;
import com.bigdious.risus.init.RisusItems;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.core.Holder;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class RisusModels extends ModelProvider {
	private final PackOutput.PathProvider items;
	private final PackOutput.PathProvider models;
	private final PackOutput.PathProvider blocks;

	public RisusModels(PackOutput output) {
		super(output, Risus.MODID);
		this.items = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "items");
		this.blocks = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "blockstates");
		this.models = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		ItemInfoCollector itemModelOutput = new ItemInfoCollector(this::getKnownItems);
		BlockStateGeneratorCollector blockModelOutput = new BlockStateGeneratorCollector(this::getKnownBlocks);
		SimpleModelCollector modelOutput = new SimpleModelCollector();
		this.registerModels(new RisusBlockModels(blockModelOutput, itemModelOutput, modelOutput), new RisusItemModels(itemModelOutput, modelOutput));
		return CompletableFuture.allOf(blockModelOutput.save(output, this.blocks), modelOutput.save(output, this.models), itemModelOutput.save(output, this.items));
	}

	@Override
	protected Stream<? extends Holder<Item>> getKnownItems() {
		return RisusItems.ITEMS.getEntries().stream();
	}
}
