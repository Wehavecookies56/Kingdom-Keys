package online.kingdomkeys.kingdomkeys.world.worldmap;

import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.entity.GummiEnemyEntity;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.world.dimension.ModDimensions;

import java.util.List;

/** Waves of enemies for pilots out in open space, never close to a world */
public class GummiEnemySpawner {

	private static final int INTERVAL = 20 * 15, MIN_WAVE = 2, MAX_WAVE = 4, CAP = 6;
	private static final double SAFE_MARGIN = 64;

	@SubscribeEvent
	public void tick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level) || !level.dimension().equals(ModDimensions.OCEAN_BETWEEN)
				|| level.getGameTime() % INTERVAL != 0 || level.getDifficulty() == Difficulty.PEACEFUL || !ModConfigs.SERVER.gummiEnemies.get()) {
			return;
		}
		for (ServerPlayer player : level.players()) {
			if (!(player.getVehicle() instanceof GummiShipEntity ship) || ship.getControllingPassenger() != player || nearWorld(player.position())) {
				continue;
			}
			int around = level.getEntitiesOfClass(GummiEnemyEntity.class, player.getBoundingBox().inflate(128)).size();
			int wave = Math.min(level.random.nextIntBetweenInclusive(MIN_WAVE, MAX_WAVE), CAP - around);
			if (wave <= 0) {
				continue;
			}
			List<CompoundTag> designs = GummiEnemyDesigns.load(level);
			if (designs.isEmpty()) {
				return;
			}
			double angle = level.random.nextDouble() * Math.PI * 2;
			for (int i = 0; i < wave; i++) {
				GummiEnemyEntity enemy = ModEntities.TYPE_GUMMI_ENEMY.get().create(level);
				double spread = angle + i * 0.2;
				enemy.moveTo(player.getX() + Math.cos(spread) * 56, player.getY() + level.random.nextInt(17) - 8, player.getZ() + Math.sin(spread) * 56, 0, 0);
				enemy.setDesign(Util.getRandom(designs, level.random));
				level.addFreshEntity(enemy);
			}
		}
	}

	private static boolean nearWorld(Vec3 pos) {
		return GummiWorldLoader.all().values().stream().anyMatch(world -> world.worldmapPosition().distanceTo(pos) < world.scale() + world.approachRange() + SAFE_MARGIN);
	}
}
