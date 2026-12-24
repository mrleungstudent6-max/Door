package ultimatedoors.fabric;

import com.mojang.blaze3d.vertex.VertexConsumer;

/**
 * Makes the quads transparent : the game only had an opacity for them in the later versions.
 */
public record FadedConsumer(VertexConsumer parent, float opacity) implements VertexConsumer
{
	public static VertexConsumer of(VertexConsumer parent, float opacity)
	{
		return opacity < 1 ? new FadedConsumer(parent, opacity) : parent;
	}

	@Override
	public void vertex(float x, float y, float z, float red, float green, float blue, float alpha, float u, float v, int overlay, int light, float normalX, float normalY, float normalZ)
	{
		parent.vertex(x, y, z, red, green, blue, alpha * opacity, u, v, overlay, light, normalX, normalY, normalZ);
	}

	@Override
	public VertexConsumer vertex(double x, double y, double z)
	{
		return parent.vertex(x, y, z);
	}

	@Override
	public VertexConsumer color(int red, int green, int blue, int alpha)
	{
		return parent.color(red, green, blue, Math.round(alpha * opacity));
	}

	@Override
	public VertexConsumer uv(float u, float v)
	{
		return parent.uv(u, v);
	}

	@Override
	public VertexConsumer overlayCoords(int u, int v)
	{
		return parent.overlayCoords(u, v);
	}

	@Override
	public VertexConsumer uv2(int u, int v)
	{
		return parent.uv2(u, v);
	}

	@Override
	public VertexConsumer normal(float x, float y, float z)
	{
		return parent.normal(x, y, z);
	}

	@Override
	public void endVertex()
	{
		parent.endVertex();
	}

	@Override
	public void defaultColor(int red, int green, int blue, int alpha)
	{
		parent.defaultColor(red, green, blue, alpha);
	}

	@Override
	public void unsetDefaultColor()
	{
		parent.unsetDefaultColor();
	}
}
