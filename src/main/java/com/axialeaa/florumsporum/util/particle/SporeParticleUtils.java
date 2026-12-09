package com.axialeaa.florumsporum.util.particle;

import com.axialeaa.florumsporum.util.block.SporeBlossomProperties;
import com.axialeaa.florumsporum.registry.ModAttachmentTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

import java.util.Map;

public final class SporeParticleUtils {

	private static final int SPORE_RANGE = 10;

	private static final Map<Direction, AABB> AREAS_FOR_FACING = Util.makeEnumMap(Direction.class, direction -> {
		AABB box = AABB.unitCubeFromLowerCorner(Vec3.ZERO).inflate(SPORE_RANGE);
		Direction supportDir = direction.getOpposite();

		return box.contract(
			supportDir.getStepX() * SPORE_RANGE,
			supportDir.getStepY() * SPORE_RANGE,
			supportDir.getStepZ() * SPORE_RANGE
		);
	});

	private SporeParticleUtils() {}

	public static void emitSporesInBox(Level level, BlockState state, BlockPos center, RandomSource random, int count) {
		AABB area = AREAS_FOR_FACING.get(SporeBlossomProperties.getFacing(state)).move(center);

		for (int i = 0; i < count; i++) {
			Vec3 pos = getRandomPosInBox(area, random);

			if (raycastMissed(level, center, pos))
				level.addAlwaysVisibleParticle(ParticleTypes.SPORE_BLOSSOM_AIR, pos.x, pos.y, pos.z, 0.0, 0.0, 0.0);
		}
	}

	private static Vec3 getRandomPosInBox(AABB box, RandomSource random) {
		return new Vec3(
			Mth.nextDouble(random, box.minX, box.maxX),
			Mth.nextDouble(random, box.minY, box.maxY),
			Mth.nextDouble(random, box.minZ, box.maxZ)
		);
	}

	private static boolean raycastMissed(Level level, BlockPos center, Vec3 to) {
		if (!level.getAttachedOrElse(ModAttachmentTypes.SPORE_PARTICLE_RAYCASTING, true))
			return true;

		ClipContext ctx = new ClipContext(
			to,
			Vec3.atCenterOf(center),
			ClipContext.Block.OUTLINE,
			ClipContext.Fluid.NONE,
			CollisionContext.empty()
		);

		BlockHitResult blockHitResult = level.clip(ctx);
		BlockPos blockPos = blockHitResult.getBlockPos();

		return blockPos.equals(center) || blockHitResult.getType() == HitResult.Type.MISS;
	}

}