package ultimatedoors.client;

import org.joml.Vector3f;
import org.joml.Vector3fc;

import net.minecraft.client.renderer.block.model.BakedQuad;

/**
 * The shape and the texture of the quads of the models : they were in one array.
 */
public final class Quads
{
	private static final int STRIDE = 8;
	private static final int UV = 4;

	public static Vector3fc position(BakedQuad quad, int vertex)
	{
		int[] vertices = quad.vertices();
		int i = vertex * STRIDE;
		return new Vector3f(Float.intBitsToFloat(vertices[i]), Float.intBitsToFloat(vertices[i + 1]), Float.intBitsToFloat(vertices[i + 2]));
	}

	public static long packedUV(BakedQuad quad, int vertex)
	{
		int i = vertex * STRIDE + UV;
		return pack(Float.intBitsToFloat(quad.vertices()[i]), Float.intBitsToFloat(quad.vertices()[i + 1]));
	}

	/** The other data of the vertices, like their color, stays. */
	public static int[] withVertices(BakedQuad quad, Vector3fc[] positions, long[] uvs)
	{
		int[] vertices = quad.vertices().clone();
		for (int vertex = 0; vertex < 4; vertex++)
		{
			int i = vertex * STRIDE;
			vertices[i] = Float.floatToRawIntBits(positions[vertex].x());
			vertices[i + 1] = Float.floatToRawIntBits(positions[vertex].y());
			vertices[i + 2] = Float.floatToRawIntBits(positions[vertex].z());
			vertices[i + UV] = Float.floatToRawIntBits(unpackU(uvs[vertex]));
			vertices[i + UV + 1] = Float.floatToRawIntBits(unpackV(uvs[vertex]));
		}
		return vertices;
	}

	public static long pack(float u, float v)
	{
		return (long) Float.floatToRawIntBits(u) << 32 | Float.floatToRawIntBits(v) & 0xFFFFFFFFL;
	}

	public static float unpackU(long uv)
	{
		return Float.intBitsToFloat((int) (uv >> 32));
	}

	public static float unpackV(long uv)
	{
		return Float.intBitsToFloat((int) uv);
	}

	private Quads()
	{}
}
