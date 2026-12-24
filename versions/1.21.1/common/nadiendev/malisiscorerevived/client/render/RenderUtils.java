package nadiendev.malisiscorerevived.client.render;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * Rendering helpers used by the Malisis block entity renderers.
 *
 * @author Ordinastie
 */
public class RenderUtils
{
	private static final Direction[] DIRECTIONS_AND_NULL = { Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST,
			Direction.EAST, null };

	/** The data of a vertex of a {@link BakedQuad}, in ints. */
	public static final int STRIDE = 8;
	public static final int X = 0;
	public static final int Y = 1;
	public static final int Z = 2;
	public static final int U = 4;
	public static final int V = 5;

	@FunctionalInterface
	public interface QuadHandler
	{
		PoseStack.@Nullable Pose getPose(BakedQuad quad);
	}

	/** One of the elements above, for one of the four vertices. */
	public static float getVertex(BakedQuad quad, int vertex, int element)
	{
		return Float.intBitsToFloat(quad.getVertices()[vertex * STRIDE + element]);
	}

	public static BakedModel getModel(BlockState state)
	{
		return Minecraft.getInstance().getBlockRenderer().getBlockModel(state);
	}

	public static List<BakedQuad> getQuads(BlockState state)
	{
		BakedModel model = getModel(state);
		RandomSource random = RandomSource.create();
		List<BakedQuad> quads = new ArrayList<>();
		for (Direction direction : DIRECTIONS_AND_NULL)
		{
			random.setSeed(42L);
			quads.addAll(model.getQuads(state, direction, random));
		}
		return quads;
	}

	public static int getLight(@Nullable BlockAndTintGetter level, BlockPos pos)
	{
		return level != null ? LevelRenderer.getLightColor(level, pos) : LightTexture.FULL_BRIGHT;
	}

	/**
	 * Gets a render type to render models or boxes textured with the block atlas.
	 *
	 * @param translucent whether the render type should support translucency
	 */
	public static RenderType blockAtlasType(boolean translucent)
	{
		return translucent ? RenderType.entityTranslucent(TextureAtlas.LOCATION_BLOCKS) : RenderType.entityCutoutNoCull(TextureAtlas.LOCATION_BLOCKS);
	}

	public static void renderBlockState(PoseStack poseStack, MultiBufferSource buffer, BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int light, int overlay)
	{
		renderBlockState(poseStack, buffer, state, level, pos, light, overlay, 1);
	}

	public static void renderBlockState(PoseStack poseStack, MultiBufferSource buffer, BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int light, int overlay, float alpha)
	{
		renderModel(poseStack, buffer, state, getQuads(state), level, pos, light, overlay, alpha, null);
	}

	public static void renderModel(PoseStack poseStack, MultiBufferSource buffer, @Nullable BlockState state, List<BakedQuad> quads, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int light, int overlay, float alpha, @Nullable QuadHandler handler)
	{
		if (quads.isEmpty() || alpha <= 0)
			return;
		VertexConsumer consumer = buffer.getBuffer(blockAtlasType(alpha < 1 || state != null && ultimatedoors.client.RenderLayers.isTranslucent(state.getBlock())));
		for (BakedQuad quad : quads)
		{
			PoseStack.Pose pose = handler != null ? handler.getPose(quad) : poseStack.last();
			if (pose != null)
				putQuad(pose, consumer, quad, state, level, pos, light, overlay, alpha);
		}
	}

	public static void putQuad(PoseStack.Pose pose, VertexConsumer consumer, BakedQuad quad, @Nullable BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int light, int overlay, float alpha)
	{
		int color = quad.isTinted() && state != null ? getTint(state, level, pos, quad.getTintIndex()) : 0xFFFFFFFF;
		putQuad(pose, consumer, quad, Math.round(alpha * 255) << 24 | color & 0xFFFFFF, light, overlay);
	}

	public static void putQuad(PoseStack.Pose pose, VertexConsumer consumer, BakedQuad quad, int color, int light, int overlay)
	{
		float[] brightness = { 1, 1, 1, 1 };
		int[] lights = { light, light, light, light };
		consumer.putBulkData(pose, quad, brightness, (color >> 16 & 255) / 255F, (color >> 8 & 255) / 255F, (color & 255) / 255F, (color >>> 24) / 255F, lights, overlay, false);
	}

	/**
	 * Gets the tint color of the {@link BlockState} (for the tint index 0), or white if the block is not tinted.
	 */
	public static int getTint(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos)
	{
		return getTint(state, level, pos, 0);
	}

	public static int getTint(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex)
	{
		return 0xFF000000 | Minecraft.getInstance().getBlockColors().getColor(state, level, pos, tintIndex);
	}

	/**
	 * Gets the sprite used by the model of the {@link BlockState} for the side.<br>
	 * Falls back to the particle sprite if the model has no quad for that side.
	 */
	public static TextureAtlasSprite getSprite(BlockState state, @Nullable Direction side)
	{
		if (side != null)
		{
			for (BakedQuad quad : getQuads(state))
			{
				if (quad.getDirection() == side)
					return quad.getSprite();
			}
		}
		return getParticleSprite(state);
	}

	@SuppressWarnings("deprecation")
	public static TextureAtlasSprite getParticleSprite(BlockState state)
	{
		return getModel(state).getParticleIcon();
	}

	/**
	 * Gets a sprite from the block atlas.
	 *
	 * @param location the location of the texture (for example "malisisdoors:block/garage_door")
	 */
	public static TextureAtlasSprite getBlockSprite(ResourceLocation location)
	{
		return Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(location);
	}

	/**
	 * Creates a copy of the {@link BakedQuad} using a different sprite.
	 */
	public static BakedQuad retexture(BakedQuad quad, TextureAtlasSprite sprite)
	{
		TextureAtlasSprite old = quad.getSprite();
		if (old == sprite)
			return quad;
		int[] vertices = quad.getVertices().clone();
		for (int i = 0; i < 4; i++)
		{
			float relU = (getVertex(quad, i, U) - old.getU0()) / (old.getU1() - old.getU0());
			float relV = (getVertex(quad, i, V) - old.getV0()) / (old.getV1() - old.getV0());
			vertices[i * STRIDE + U] = Float.floatToRawIntBits(sprite.getU0() + (sprite.getU1() - sprite.getU0()) * relU);
			vertices[i * STRIDE + V] = Float.floatToRawIntBits(sprite.getV0() + (sprite.getV1() - sprite.getV0()) * relV);
		}
		return new BakedQuad(vertices, quad.getTintIndex(), quad.getDirection(), sprite, quad.isShade());
	}

	/**
	 * Gets the center of the quad (average of its vertices).
	 */
	public static float[] getCenter(BakedQuad quad)
	{
		float x = 0, y = 0, z = 0;
		for (int i = 0; i < 4; i++)
		{
			x += getVertex(quad, i, X);
			y += getVertex(quad, i, Y);
			z += getVertex(quad, i, Z);
		}
		return new float[] { x / 4, y / 4, z / 4 };
	}

	/**
	 * Gets the minimum and maximum of the quad positions along the axis.
	 */
	public static float[] getRange(BakedQuad quad, Direction.Axis axis)
	{
		float min = Float.MAX_VALUE, max = -Float.MAX_VALUE;
		for (int i = 0; i < 4; i++)
		{
			float f = getVertex(quad, i, X + axis.ordinal());
			min = Math.min(min, f);
			max = Math.max(max, f);
		}
		return new float[] { min, max };
	}

	//#region Boxes
	/**
	 * Renders a box.
	 *
	 * @param pose the pose
	 * @param consumer the consumer (QUADS mode)
	 * @param box the box to render
	 * @param texture provides the sprite and UVs for each face
	 * @param color the ARGB color
	 * @param light the packed light
	 * @param overlay the packed overlay
	 */
	public static void renderBox(PoseStack.Pose pose, VertexConsumer consumer, AABB box, BoxTexture texture, int color, int light, int overlay)
	{
		for (Direction side : Direction.values())
		{
			if (!texture.shouldRender(side))
				continue;
			renderFace(pose, consumer, box, side, texture.getSprite(side), texture.getUVs(side, box), color, light, overlay);
		}
	}

	/**
	 * Renders a single face of a box.
	 *
	 * @param uvs the UVs (u0, v0, u1, v1) relative to the sprite (0 to 1)
	 */
	public static void renderFace(PoseStack.Pose pose, VertexConsumer consumer, AABB box, Direction side, TextureAtlasSprite sprite, float[] uvs, int color, int light, int overlay)
	{
		float x0 = (float) box.minX, y0 = (float) box.minY, z0 = (float) box.minZ;
		float x1 = (float) box.maxX, y1 = (float) box.maxY, z1 = (float) box.maxZ;
		float[][] v = switch (side)
		{
			case DOWN -> new float[][] { { x0, y0, z1 }, { x0, y0, z0 }, { x1, y0, z0 }, { x1, y0, z1 } };
			case UP -> new float[][] { { x0, y1, z0 }, { x0, y1, z1 }, { x1, y1, z1 }, { x1, y1, z0 } };
			case NORTH -> new float[][] { { x1, y1, z0 }, { x1, y0, z0 }, { x0, y0, z0 }, { x0, y1, z0 } };
			case SOUTH -> new float[][] { { x0, y1, z1 }, { x0, y0, z1 }, { x1, y0, z1 }, { x1, y1, z1 } };
			case WEST -> new float[][] { { x0, y1, z0 }, { x0, y0, z0 }, { x0, y0, z1 }, { x0, y1, z1 } };
			case EAST -> new float[][] { { x1, y1, z1 }, { x1, y0, z1 }, { x1, y0, z0 }, { x1, y1, z0 } };
		};
		// vertex order matches the vanilla FaceBakery : (u0, v0), (u0, v1), (u1, v1), (u1, v0)
		float[][] uv = { { uvs[0], uvs[1] }, { uvs[0], uvs[3] }, { uvs[2], uvs[3] }, { uvs[2], uvs[1] } };
		float nx = side.getStepX(), ny = side.getStepY(), nz = side.getStepZ();
		for (int i = 0; i < 4; i++)
		{
			consumer.addVertex(pose, v[i][0], v[i][1], v[i][2])
					.setColor(color)
					.setUv(sprite.getU0() + (sprite.getU1() - sprite.getU0()) * uv[i][0],
							sprite.getV0() + (sprite.getV1() - sprite.getV0()) * uv[i][1])
					.setOverlay(overlay)
					.setLight(light)
					.setNormal(pose, nx, ny, nz);
		}
	}

	/**
	 * Provides the sprites and UVs used to render a box.
	 */
	public interface BoxTexture
	{
		TextureAtlasSprite getSprite(Direction side);

		/**
		 * @return the UVs (u0, v0, u1, v1) relative to the sprite (0 to 1)
		 */
		float[] getUVs(Direction side, AABB box);

		default boolean shouldRender(Direction side)
		{
			return true;
		}

		/**
		 * Box texture using the same UVs as a vanilla model element (UVs derived from the position of the box inside its block).
		 */
		static BoxTexture of(Function<Direction, TextureAtlasSprite> sprites)
		{
			return new BoxTexture()
			{
				@Override
				public TextureAtlasSprite getSprite(Direction side)
				{
					return sprites.apply(side);
				}

				@Override
				public float[] getUVs(Direction side, AABB box)
				{
					return blockUVs(side, box);
				}
			};
		}

		static BoxTexture of(TextureAtlasSprite sprite)
		{
			return of(side -> sprite);
		}

		/**
		 * Box texture stretching the whole sprite over the area (UVs interpolated from the position of the box inside the area).
		 */
		static BoxTexture stretched(TextureAtlasSprite sprite, AABB area)
		{
			return new BoxTexture()
			{
				@Override
				public TextureAtlasSprite getSprite(Direction side)
				{
					return sprite;
				}

				@Override
				public float[] getUVs(Direction side, AABB box)
				{
					return areaUVs(side, box, area);
				}
			};
		}
	}

	/**
	 * Calculates the UVs of a face the same way vanilla does for model elements without explicit UVs.<br>
	 * The box is considered relative to the block containing its minimum corner.
	 */
	public static float[] blockUVs(Direction side, AABB box)
	{
		double ox = Math.floor(box.minX + 1.0E-5), oy = Math.floor(box.minY + 1.0E-5), oz = Math.floor(box.minZ + 1.0E-5);
		float minX = (float) (box.minX - ox), minY = (float) (box.minY - oy), minZ = (float) (box.minZ - oz);
		float maxX = (float) Math.min(1, box.maxX - ox), maxY = (float) Math.min(1, box.maxY - oy), maxZ = (float) Math.min(1, box.maxZ - oz);
		return switch (side)
		{
			case DOWN -> new float[] { minX, 1 - maxZ, maxX, 1 - minZ };
			case UP -> new float[] { minX, minZ, maxX, maxZ };
			case NORTH -> new float[] { 1 - maxX, 1 - maxY, 1 - minX, 1 - minY };
			case SOUTH -> new float[] { minX, 1 - maxY, maxX, 1 - minY };
			case WEST -> new float[] { minZ, 1 - maxY, maxZ, 1 - minY };
			case EAST -> new float[] { 1 - maxZ, 1 - maxY, 1 - minZ, 1 - minY };
		};
	}

	/**
	 * Calculates the UVs of a face so that the texture is stretched over the whole area.
	 */
	public static float[] areaUVs(Direction side, AABB box, AABB area)
	{
		float minX = rel(box.minX, area.minX, area.maxX), maxX = rel(box.maxX, area.minX, area.maxX);
		float minY = rel(box.minY, area.minY, area.maxY), maxY = rel(box.maxY, area.minY, area.maxY);
		float minZ = rel(box.minZ, area.minZ, area.maxZ), maxZ = rel(box.maxZ, area.minZ, area.maxZ);
		return switch (side)
		{
			case DOWN -> new float[] { minX, 1 - maxZ, maxX, 1 - minZ };
			case UP -> new float[] { minX, minZ, maxX, maxZ };
			case NORTH -> new float[] { 1 - maxX, 1 - maxY, 1 - minX, 1 - minY };
			case SOUTH -> new float[] { minX, 1 - maxY, maxX, 1 - minY };
			case WEST -> new float[] { minZ, 1 - maxY, maxZ, 1 - minY };
			case EAST -> new float[] { 1 - maxZ, 1 - maxY, 1 - minZ, 1 - minY };
		};
	}

	private static float rel(double v, double min, double max)
	{
		if (max - min <= 0)
			return 0;
		return (float) Math.max(0, Math.min(1, (v - min) / (max - min)));
	}
	//#end Boxes
}
