package bigdious.risus.datagen.assets;

import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.world.level.block.Block;
import org.lwjgl.system.ffm.mapping.Mapping;

public class RisusTextureMapping {
	public static TextureMapping twoLayerBlock(Block block, String suffix) {
		return TextureMapping.cube(TextureMapping.getBlockTexture(block, suffix))
			.put(RisusTextureSlot.ALL_2, TextureMapping.getBlockTexture(block, suffix));
	}

	public static TextureMapping smilingRemains(Block block, int number) {
		return TextureMapping.cube(TextureMapping.getBlockTexture(block, "/"+number))
			.put(RisusTextureSlot.ALL_2, TextureMapping.getBlockTexture(block, "/overlay_"+number));
	}
}
