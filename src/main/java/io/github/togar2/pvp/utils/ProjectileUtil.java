package io.github.togar2.pvp.utils;

import net.minestom.server.collision.BoundingBox;
import net.minestom.server.collision.CollisionUtils;
import net.minestom.server.collision.PhysicsResult;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.instance.WorldBorder;
import net.minestom.server.instance.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ProjectileUtil {
	public static @NotNull PhysicsResult simulateMovement(@NotNull Pos entityPosition, @NotNull Vec entityVelocityPerTick,
	                                                      @NotNull BoundingBox entityBoundingBox, @NotNull WorldBorder worldBorder,
	                                                      @NotNull Block.Getter blockGetter, boolean entityHasPhysics,
	                                                      @Nullable PhysicsResult previousPhysicsResult,
	                                                      boolean singleCollision) {
		if (!entityHasPhysics) return CollisionUtils.blocklessCollision(entityPosition, entityVelocityPerTick);
		
		return CollisionUtils.handlePhysics(blockGetter, worldBorder, entityBoundingBox, entityPosition, entityVelocityPerTick, previousPhysicsResult, singleCollision);
	}
}
