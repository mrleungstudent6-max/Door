package ultimatedoors.platform;

import org.joml.Vector3fc;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;

/**
 * The same as {@link Platform}, for the client : some mod loaders add fields to the quads of the models.
 */
public final class ClientPlatform
{
	/** The same material with another texture. */
	public static BakedQuad.MaterialInfo withSprite(BakedQuad.MaterialInfo info, TextureAtlasSprite sprite)
	{
		return new BakedQuad.MaterialInfo(sprite, info.layer(), info.itemRenderType(), info.itemGlintRenderType(), info.itemGlintSpecialRenderType(), info.tintIndex(), info.shadeDirectionOverride(), info.lightEmission(), info.ambientOcclusion());
	}

	/** The same quad with another shape. */
	public static BakedQuad withVertices(BakedQuad quad, Vector3fc[] positions, long[] uvs)
	{
		return new BakedQuad(positions[0], positions[1], positions[2], positions[3], uvs[0], uvs[1], uvs[2], uvs[3], quad.direction(), quad.materialInfo(), quad.bakedNormals(), quad.bakedColors());
	}

	private ClientPlatform()
	{}
}
