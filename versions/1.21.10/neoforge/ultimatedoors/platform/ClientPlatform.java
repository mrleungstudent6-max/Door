package ultimatedoors.platform;

import org.joml.Vector3fc;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import ultimatedoors.client.Quads;

/**
 * The same as {@link Platform}, for the client : some mod loaders add fields to the quads of the models.
 */
public final class ClientPlatform
{
	/** The same quad with another shape and texture. */
	public static BakedQuad withVertices(BakedQuad quad, Vector3fc[] positions, long[] uvs, TextureAtlasSprite sprite)
	{
		return new BakedQuad(Quads.withVertices(quad, positions, uvs), quad.tintIndex(), quad.direction(), sprite, quad.shade(), quad.lightEmission(), quad.hasAmbientOcclusion());
	}

	private ClientPlatform()
	{}
}
