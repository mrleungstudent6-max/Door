package ultimatedoors.platform;

import org.joml.Vector3fc;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

/**
 * The same as {@link Platform}, for the client : some mod loaders add fields to the quads of the models.
 */
public final class ClientPlatform
{
	/** The same quad with another shape and texture. */
	public static BakedQuad withVertices(BakedQuad quad, Vector3fc[] positions, long[] uvs, TextureAtlasSprite sprite)
	{
		return new BakedQuad(positions[0], positions[1], positions[2], positions[3], uvs[0], uvs[1], uvs[2], uvs[3], quad.tintIndex(), quad.direction(), sprite, quad.shade(), quad.lightEmission(), quad.bakedNormals(), quad.bakedColors(), quad.hasAmbientOcclusion());
	}

	private ClientPlatform()
	{}
}
