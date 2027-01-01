package online.kingdomkeys.kingdomkeys.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.FlyingMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiWeaponBlock;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.item.GummiShipBlueprintItem;
import online.kingdomkeys.kingdomkeys.item.ModItems;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.util.Utils;
import online.kingdomkeys.kingdomkeys.world.worldmap.GummiEnemyDesigns;

import javax.annotation.Nullable;

/** Heartless craft of the Ocean Between: circles the nearest piloted gummi ship and shoots at it */
public class GummiEnemyEntity extends FlyingMob implements Enemy {
	private static final double SIGHT = 96, ORBIT = 18, SPEED = 0.45;
	/** What a ship without weapons shoots with, the same as a Fire/G */
	private static final int UNARMED_FIREPOWER = 36;

	private static final EntityDataAccessor<CompoundTag> DESIGN = SynchedEntityData.defineId(GummiEnemyEntity.class, EntityDataSerializers.COMPOUND_TAG);

	private int fireCooldown = 40, lonelyTicks;
	private float shotDamage;
	private GummiStructure structure;
	private GummiHull.Shape hullShape;
	// Middle of the blocks actually placed, and how much room they take up
	private Vec3 centre = Vec3.ZERO;
	private float width = 2.4F, height = 1.4F, length = 2.4F;

	public GummiEnemyEntity(EntityType<? extends FlyingMob> type, Level level) {
		super(type, level);
		this.noPhysics = true;
		this.setNoGravity(true);
	}

	public static AttributeSupplier.Builder registerAttributes() {
		return Mob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 30D)
				.add(Attributes.FOLLOW_RANGE, SIGHT);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(DESIGN, new CompoundTag());
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
		super.onSyncedDataUpdated(key);
		if (DESIGN.equals(key) && !entityData.get(DESIGN).isEmpty()) {
			structure = new GummiStructure(level().registryAccess(), entityData.get(DESIGN));
			measure();
			refreshDimensions();
		}
	}

	/** Server side: gives this enemy its shape, with the armour and weapons of the ship as its health and damage */
	public void setDesign(CompoundTag design) {
		if (design == null) {
			discard();
			return;
		}
		entityData.set(DESIGN, design);
		GummiShipEntity.ShipStats stats = Utils.getShipStats(structure);
		getAttribute(Attributes.MAX_HEALTH).setBaseValue(stats.armour());
		shotDamage = Math.max(stats.offense(), UNARMED_FIREPOWER) * GummiWeaponBlock.DAMAGE_SCALE;
		setHealth(getMaxHealth());
	}

	private void measure() {
		int[] bounds = Utils.occupiedBounds(structure);
		if (bounds == null) {
			return;
		}
		centre = new Vec3((bounds[0] + bounds[1] + 1) / 2D, bounds[2], (bounds[4] + bounds[5] + 1) / 2D);
		width = bounds[1] - bounds[0] + 1;
		height = bounds[3] - bounds[2] + 1;
		length = bounds[5] - bounds[4] + 1;
		hullShape = GummiHull.Shape.of(structure, centre.reverse());
	}

	@Nullable
	public GummiHull getHull(float partialTick) {
		return hullShape == null ? null : new GummiHull(hullShape, getPosition(partialTick), Mth.rotLerp(partialTick, yRotO, getYRot()), 0, 0, Vec3.ZERO);
	}

	/** Where to shoot at it, as its middle may be empty */
	public Vec3 getCore(float partialTick) {
		GummiHull hull = getHull(partialTick);
		return hull == null ? getPosition(partialTick).add(0, getBbHeight() / 2, 0) : hull.core();
	}

	@Override
	protected EntityDimensions getDefaultDimensions(Pose pose) {
		return EntityDimensions.scalable(Math.max(width, length), height);
	}

	@Override
	public void onAddedToLevel() {
		super.onAddedToLevel();
		GummiHull.load(this);
	}

	public GummiStructure getStructure() {
		return structure;
	}

	public Vec3 getCentre() {
		return centre;
	}

	private GummiShipEntity findShip() {
		GummiShipEntity nearest = null;
		double best = SIGHT * SIGHT;
		for (Player player : level().players()) {
			if (player.getVehicle() instanceof GummiShipEntity ship && ship.getControllingPassenger() == player && ship.distanceToSqr(this) < best) {
				best = ship.distanceToSqr(this);
				nearest = ship;
			}
		}
		return nearest;
	}

	@Override
	protected void customServerAiStep() {
		// Summoned by command, so nobody gave it a shape yet
		if (structure == null) {
			setDesign(GummiEnemyDesigns.random((ServerLevel) level()));
			if (isRemoved()) {
				return;
			}
		}
		GummiShipEntity ship = findShip();
		if (ship == null) {
			if (++lonelyTicks > 200) {
				discard();
			}
			return;
		}
		lonelyTicks = 0;

		Vec3 target = ship.getBoundingBox().getCenter();
		Vec3 toShip = target.subtract(position());
		Vec3 flat = new Vec3(toShip.x, 0, toShip.z).normalize();
		Vec3 circle = new Vec3(-flat.z, 0, flat.x).scale(getId() % 2 == 0 ? 1 : -1);
		double closing = Mth.clamp((toShip.length() - ORBIT - Math.max(width, length)) / 8, -1, 1);
		Vec3 wanted = toShip.normalize().scale(closing).add(circle.scale(0.7))
				.add(0, Math.sin((tickCount + getId() * 13) * 0.08) * 0.3, 0)
				.normalize().scale(SPEED);
		setDeltaMovement(getDeltaMovement().lerp(wanted, 0.12));

		float yaw = (float) Mth.atan2(-toShip.x, toShip.z) * Mth.RAD_TO_DEG;
		setYRot(yaw);
		yBodyRot = yaw;
		yHeadRot = yaw;

		if (--fireCooldown <= 0 && toShip.length() < 40 + length) {
			fireCooldown = 40 + random.nextInt(30);
			shootAt(ship.getHull(1F).core());
		}
	}

	private void shootAt(Vec3 target) {
		Vec3 from = position().add(0, getBbHeight() / 2, 0);
		Vec3 aim = target.subtract(from).normalize();
		// From the nose, not from inside the hull
		from = from.add(aim.scale(length / 2 + 0.8));
		GummiShotEntity shot = new GummiShotEntity(level(), this, "fire", shotDamage);
		shot.setPos(from.x, from.y, from.z);
		shot.shoot(aim.x, aim.y, aim.z, 1.1F, 3F);
		level().addFreshEntity(shot);
		playSound(ModSounds.laser.get(), 2F, 0.6F);
	}

	@Override
	public void die(DamageSource source) {
		super.die(source);
		if (level() instanceof ServerLevel server) {
			server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 1, getZ(), 4, 0.6, 0.6, 0.6, 0);
			playSound(SoundEvents.GENERIC_EXPLODE.value(), 2F, 1.3F);
			// Straight to the pilot: anything dropped here would fall out of the world
			if (source.getEntity() instanceof ServerPlayer player) {
				Utils.giveItems(player, false, new ItemStack(ModItems.gummiMeteorFragment.get(), 2 + random.nextInt(3)));
				if (random.nextInt(4) == 0) {
					Utils.giveItems(player, false, new ItemStack(random.nextBoolean() ? ModItems.electrum.get() : ModItems.mythril_shard.get()));
				}
				if (structure != null && random.nextInt(100) < ModConfigs.gummiBlueprintDropChance + Utils.getLootingLevel(player)) {
					Utils.giveItems(player, false, GummiShipBlueprintItem.getShipBlueprint(structure));
				}
			}
			discard();
		}
	}

	// An empty ship picks up whatever mob touches it
	@Override
	protected boolean canRide(Entity vehicle) {
		return false;
	}

	@Override
	protected boolean shouldDespawnInPeaceful() {
		return true;
	}

	@Override
	public boolean shouldBeSaved() {
		return false;
	}
}
