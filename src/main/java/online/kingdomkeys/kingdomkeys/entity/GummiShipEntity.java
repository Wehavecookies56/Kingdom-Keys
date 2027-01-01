package online.kingdomkeys.kingdomkeys.entity;

import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiBlockBase;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiEngineBlock;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiHasteBlock;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiWeaponBlock;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.data.GummiShipData;
import online.kingdomkeys.kingdomkeys.datagen.init.BlockTagsGen;
import online.kingdomkeys.kingdomkeys.item.ModItems;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.CSGummiRollPacket;
import online.kingdomkeys.kingdomkeys.network.cts.CSGummiThrottlePacket;
import online.kingdomkeys.kingdomkeys.util.Utils;
import online.kingdomkeys.kingdomkeys.world.worldmap.WorldMap;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class GummiShipEntity extends KKVehicleEntity implements IEntityWithComplexSpawn {

	CompoundTag data;
	int fuel;
	public GummiStructure structure;
	public ShipStats shipStats;

	public GummiShipEntity(EntityType<? extends Entity> type, Level world) {
		super(type, world);
	}

	public record ShipStats(float speed, int weight, int armour, List<Vec3> firepower, HashMap<GummiWeaponBlock.ShotType,Integer> impact, List<Vec3> passengerSlots, int mobility, int horsepower, int cost, int offense, int hastes) {
		public static final float SPEED_SCALE = 0.03F;
		public static final float MIN_TURN = 1F, MAX_TURN = 20F;

		public int boosts() {
			return Math.min(hastes, GummiHasteBlock.MAX_BOOSTS);
		}

		public float getEffectiveSpeed(){
			return speed() * SPEED_SCALE;
		}

		public float getMeterPerSecond(){
			return getEffectiveSpeed() * 2 * 20;
		}

		public float getHandling(){
			return weight() <= 0 ? 1F : Math.min(1.5F * mobility() / weight(), 1F);
		}

		public float getTurnRate(){
			return MIN_TURN + (MAX_TURN - MIN_TURN) * getHandling();
		}

		public int getFuelPerTick(){
			int doublingWeight = ModConfigs.SERVER.gummiFuelDoublingWeight.get();
			float weightFactor = doublingWeight > 0 ? 1F + (float) weight() / doublingWeight : 1F;
			return (int)(speed() * ModConfigs.fuelConsumeFactor * weightFactor);
		}
	}

	public GummiShipEntity(Level world, GummiStructure gummiStruct) {
		this(ModEntities.TYPE_GUMMI_SHIP.get(), world);
		structure = gummiStruct;
		this.setData(structure.serializeNBT(level().registryAccess()));
		this.refreshDimensions();
	}

	// Damage from space hazards wears off, so a few hits don't scar the ship for good
	private float hazardDamage;
	private int sinceHazard;

	public void hazardHurt(DamageSource source, float amount) {
		// A ship without armour would be destroyed by the first scratch
		if (level().isClientSide || getArmour() <= 0) {
			return;
		}
		float before = getDamage();
		hurt(source, amount);
		hazardDamage += Math.max(0, getDamage() - before);
		sinceHazard = 0;
	}

	public void crash(float speed) {
		if (ModConfigs.SERVER.gummiCrashDamage.get() && WorldMap.isWorldMap(this) && sinceHazard > 10) {
			playSound(SoundEvents.ANVIL_LAND, 0.8F, 0.6F);
			hazardHurt(damageSources().flyIntoWall(), getArmour() * 0.08F * Mth.clamp(speed, 0.4F, 1.5F));
		}
	}

	/** Pilot side: throws the ship back the way it came */
	public void bounce(Vec3 motion) {
		currentSpeed *= -0.35F;
		currentStrafeSpeed *= -0.35F;
		currentVerticalSpeed *= -0.35F;
		setDeltaMovement(motion.scale(-0.45));
		boostVertically(motion.y * -0.45);
	}

	// How far shots converge, and how far off an enemy can be from the look and still be picked up
	public static final double AIM_DISTANCE = 60;
	private static final double AIM_RANGE = 64, AIM_ASSIST = Math.toRadians(8);

	/** The enemy the aim assist is holding, or null. Used by both sides, so the sight and the shots agree */
	public GummiEnemyEntity aimTarget(Player player, float partialTick) {
		Vec3 eye = player.getEyePosition(partialTick);
		Vec3 look = player.getViewVector(partialTick);
		GummiEnemyEntity best = null;
		double bestAngle = AIM_ASSIST;
		for (GummiEnemyEntity enemy : level().getEntitiesOfClass(GummiEnemyEntity.class, getBoundingBox().inflate(AIM_RANGE), GummiEnemyEntity::isAlive)) {
			Vec3 to = enemy.getCore(partialTick).subtract(eye);
			double angle = Math.acos(Mth.clamp(to.normalize().dot(look), -1, 1));
			if (angle < bestAngle && to.length() < AIM_RANGE && player.hasLineOfSight(enemy)) {
				bestAngle = angle;
				best = enemy;
			}
		}
		return best;
	}

	/** Where the shots are sent: straight ahead of the look, or a little ahead of a moving enemy */
	public Vec3 aimPoint(Player player, GummiEnemyEntity target, float shotSpeed, float partialTick) {
		if (target == null) {
			return player.getEyePosition(partialTick).add(player.getViewVector(partialTick).scale(AIM_DISTANCE));
		}
		Vec3 centre = target.getCore(partialTick);
		// Lead by the time the shots take to arrive, worked out again as the enemy will be further along by then
		Vec3 point = centre;
		for (int i = 0; i < 3; i++) {
			point = centre.add(target.getDeltaMovement().scale(flightTicks(point.distanceTo(position()), shotSpeed)));
		}
		return point;
	}

	/** Shots lose 1% of their speed every tick, and gravity ones stop after 80 */
	private static double flightTicks(double distance, float shotSpeed) {
		double left = 1 - distance * 0.01 / shotSpeed;
		return left <= 0 ? 80 : Math.min(Math.log(left) / Math.log(0.99), 80);
	}

	/** Speed the sight is drawn for: that of the fastest weapon, as each one may need a different lead */
	public float getSightSpeed() {
		float fastest = 0F;
		for (int i = 0; i < getShipStats().firepower().size(); i++) {
			GummiWeaponBlock weapon = getWeapon(i);
			if (weapon != null) {
				fastest = Math.max(fastest, weapon.getShotSpeed());
			}
		}
		return fastest > 0F ? fastest : GummiWeaponBlock.SHOT_SPEED;
	}

	int weaponCounter = 0;
	// Game time at which each weapon can shoot again, only used when they all fire together
	private long[] weaponReady = new long[0];

	public void fire(Player player, boolean rightClick) {
		if (getFuel() <= 0 || shipStats == null || shipStats.firepower().isEmpty())
			return;

		GummiEnemyEntity target = aimTarget(player, 1F);
		int weapons = shipStats.firepower().size();

		if (!ModConfigs.SERVER.gummiWeaponsFireTogether.get()) {
			if (weaponCounter >= weapons)
				weaponCounter = 0;
			if (fireWeapon(player, weaponCounter, target, false))
				weaponCounter++;
			return;
		}

		if (weaponReady.length != weapons)
			weaponReady = new long[weapons];

		// One sound for each kind of weapon: a big ship would play dozens at once
		Set<GummiWeaponBlock.ShotType> heard = EnumSet.noneOf(GummiWeaponBlock.ShotType.class);
		for (int i = 0; i < weapons; i++) {
			GummiWeaponBlock weapon = getWeapon(i);
			if (weapon == null || level().getGameTime() < weaponReady[i])
				continue;
			if (fireWeapon(player, i, target, heard.contains(weapon.shotType))) {
				heard.add(weapon.shotType);
				weaponReady[i] = level().getGameTime() + weapon.getCooldown();
			}
		}
	}

	@Nullable
	private GummiWeaponBlock getWeapon(int index) {
		Vec3 pos = getShipStats().firepower().get(index);
		return structure.getBlocks()[(int) pos.x][(int) pos.y][(int) pos.z].getBlock() instanceof GummiWeaponBlock weapon ? weapon : null;
	}

	/** False if there was no fuel for it */
	private boolean fireWeapon(Player player, int index, GummiEnemyEntity target, boolean silent) {
		GummiWeaponBlock weapon = getWeapon(index);
		if (weapon == null || getFuel() <= weapon.getFuelPerShot())
			return false;

		boolean xEven = Utils.isStructureEven(structure)[0];
		boolean zEven = Utils.isStructureEven(structure)[1];

		Vec3 weaponPos = shipStats.firepower().get(index);
		Vec3 muzzle = weapon.getMuzzleOffset(structure.getBlocks()[(int) weaponPos.x][(int) weaponPos.y][(int) weaponPos.z]);

		Vec3 posInShip = new Vec3(structure.getWidth() / 2 - weaponPos.x() + (xEven ? -0.5F : 0) + muzzle.x, (structure.getHeight() / 2F) + weaponPos.y() - structure.getHeight() / 2 + muzzle.y, structure.getDepth() / 2 - weaponPos.z() + (zEven ? 0F : 0.5F) + 0.5F + muzzle.z)
				.xRot(-this.getXRot() * ((float) Math.PI / 180F))
				.yRot(-this.getYRot() * ((float) Math.PI / 180F));
		Vec3 weaponPosWorld = posInShip.add(getX(), getY(), getZ());
		Vec3 direction = aimPoint(player, target, weapon.getShotSpeed(), 1F).subtract(weaponPosWorld).normalize();

		weapon.shoot(player, player.level(), this, weaponPosWorld, direction, silent);
		return true;
	}

	/** Whether the engines are on, even if idle */
	public boolean isRunning() {
		return hasPassenger(Player.class::isInstance) && getFuel() > 0;
	}

	/** How much of its top speed the engines are giving, from 0 to 1 */
	public float getEnginePower() {
		float top = getEffectiveSpeed();
		if (top <= 0 || getWeight() <= 0) {
			return 0F;
		}
		// Only the pilot's client knows the throttle, the rest go by how far the ship moves: twice its speed a tick, once friction evens out
		float speed = isControlledByLocalInstance() ? Math.abs(currentSpeed) : (float) Math.sqrt(distanceToSqr(xo, yo, zo)) / 2F;
		return Math.min(speed / top, 1F);
	}

	/** Which way the ship is being pushed, along its own model: X to its right, Y up and Z backwards, each about 1 at top speed */
	public Vec3 getThrust() {
		float top = getEffectiveSpeed();
		if (top <= 0 || getWeight() <= 0) {
			return Vec3.ZERO;
		}
		if (isControlledByLocalInstance()) {
			return new Vec3(currentStrafeSpeed + getRollPush(), currentVerticalSpeed, -currentSpeed).scale(1F / top);
		}

		Vec3 moved = position().subtract(xo, yo, zo).yRot(getYRot() * Mth.DEG_TO_RAD);
		float pitch = getXRot() * Mth.DEG_TO_RAD;
		double forward = moved.z / 2 / Mth.cos(pitch);
		return new Vec3(-moved.x / 2, moved.y + forward * Mth.sin(pitch), -forward).scale(1F / top);
	}

	private static final byte BOOST_EVENT = 100;
	private int boostTicks;

	// Lets everyone around see the boost
	@Override
	public void handleEntityEvent(byte id) {
		if (id == BOOST_EVENT) {
			boostTicks = 20;
		} else {
			super.handleEntityEvent(id);
		}
	}

	public boolean isBoosting() {
		return boostTicks > 0;
	}

	public void boost(Player player){
		if (getShipStats().boosts() == 0) {
			return;
		}
		level().broadcastEntityEvent(this, BOOST_EVENT);
		// Seems entity push is not needed in server
		if(shipStats.impact() == null || shipStats.impact().isEmpty()){
			return;
		}
		int size = 0;
		if(shipStats.impact().containsKey(GummiWeaponBlock.ShotType.WATER)){
			size+=1;
		}
		if(shipStats.impact().containsKey(GummiWeaponBlock.ShotType.WATERA)){
			size+=2;
		}
		if(shipStats.impact().containsKey(GummiWeaponBlock.ShotType.WATERGA)){
			size+=4;
		}

		int power = 0;
		for(Map.Entry<GummiWeaponBlock.ShotType,Integer> e : shipStats.impact().entrySet()){
			power += e.getValue();
		}
		float damage = power * GummiWeaponBlock.DAMAGE_SCALE;

		size *= 2; //Scale it for wider area

		GummiImpactEntity left = new GummiImpactEntity(level(), player, damage);
		level().addFreshEntity(left);
		left.setPos(position());
		left.shootFromRotation(this, getXRot(), getYRot() - size, 0, 3F, 0);

		GummiImpactEntity right = new GummiImpactEntity(level(), player, damage);
		level().addFreshEntity(right);
		right.setPos(position());
		right.shootFromRotation(this, getXRot(), getYRot() + size, 0, 3F, 0);

		left.link(right, position());
		right.link(left, position());

		level().playSound(null, getX(), getY(), getZ(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 0.8F, 1.4F);
		level().playSound(null, getX(), getY(), getZ(), SoundEvents.TRIDENT_RIPTIDE_3.value(), SoundSource.PLAYERS, 1.5F, 0.9F);
	}

	@Override
	public boolean hurt(DamageSource source, float amount) {
		if (!this.level().isClientSide && !this.isRemoved()) {
			if (this.isInvulnerableTo(source)) {
				return false;
			} else {
				if(this.getPassengers().contains(source.getEntity())){
					return false;
				}
				if(source.getEntity() instanceof Player player && structure != null){
					if(player.isCrouching() && structure.getOwnerID().equals(player.getUUID()) && player.getMainHandItem().getItem() == ModItems.gummiPhone.get()){
						player.displayClientMessage(Component.translatable("kingdomkeys.gummi.phone.stored"), true);
						sparkle();
						GummiShipData.get(getServer()).keep(this, GummiShipData.State.STORED);
						return false;
					}
				}
				this.setHurtDir(-this.getHurtDir());
				this.setHurtTime(10);
				this.markHurt();
				this.setDamage(this.getDamage() + amount);
				this.gameEvent(GameEvent.ENTITY_DAMAGE, source.getEntity());
				//If creative player hits a ship or accumulated damage > defense
				if (dismantledBy(source) || this.getDamage() > getArmour()) {//&& !this.shouldSourceDestroy(source)) {
					this.destroy(source);
				}

				return true;
			}
		} else {
			return true;
		}
	}

	protected Item[] getDropItems() {
		ArrayList<Item> items = new ArrayList<>();
		int sizeX = structure.getBlocks().length;
		int sizeY = structure.getBlocks()[0].length;
		int sizeZ = structure.getBlocks()[0][0].length;

		for (int x = 0; x < sizeX; x++) {
			for (int y = 0; y < sizeY; y++) {
				for (int z = 0; z < sizeZ; z++) {
					BlockState state = structure.getBlocks()[x][y][z];
					if (state != null && !state.isAir()) {
						Block block = state.getBlock();
						if (!Utils.isGummiOrigin(state)) {
							continue; //skip fake blocks
						}

						if (block.builtInRegistryHolder().is(BlockTagsGen.GUMMI_DROPS)) {
							items.add(block.asItem());
						} else {
							int number = level().random.nextInt(100);
							if (number < ModConfigs.gummiBlocksDropPercent) {
								items.add(block.asItem());
							}
						}

					}
				}
			}
		}

		return items.toArray(new Item[0]);
	}

	@Override
	protected void destroy(DamageSource source) {
		if(structure.containsBlock(Blocks.PISTON)){
			float size = structure.getBlockCount(Blocks.PISTON) / 10F;
			if (this.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
				level().explode(this,this.getX(),this.getY(),this.getZ(), size, Level.ExplosionInteraction.BLOCK);
			} else {
				level().explode(this,this.getX(),this.getY(),this.getZ(), size, Level.ExplosionInteraction.NONE);
			}
		}

		if (dismantledBy(source) || !becomeWreck()) {
			destroy(this.getDropItems());
		}
	}

	private static boolean dismantledBy(DamageSource source) {
		return source.getEntity() instanceof Player player && player.getAbilities().instabuild && player.isCrouching();
	}

	/** Keeps the ship for its owner instead of losing it. False if the config wants it to drop its blocks */
	private boolean becomeWreck() {
		ModConfigs.GummiShipLoss loss = ModConfigs.SERVER.gummiShipLoss.get();
		if (loss == ModConfigs.GummiShipLoss.DROP || getOwnerID() == null) {
			return false;
		}

		hazardDamage = 0;
		if (loss == ModConfigs.GummiShipLoss.WRECK) {
			setDamage(getArmour() * 0.9F);
			setFuel(0);
		} else {
			setDamage(0);
		}
		GummiShipData.get(getServer()).keep(this, loss == ModConfigs.GummiShipLoss.WRECK ? GummiShipData.State.WRECKED : GummiShipData.State.STORED);

		Player owner = getServer().getPlayerList().getPlayer(getOwnerID());
		if (owner != null) {
			owner.sendSystemMessage(Component.translatable("kingdomkeys.gummi.phone.wrecked", structure.getName()));
		}
		return true;
	}

	@Override
	protected void onBelowWorld() {
		if (level().isClientSide || structure == null || !becomeWreck()) {
			super.onBelowWorld();
		}
	}

	/** When it is taken in or out with the phone */
	public void sparkle() {
		((ServerLevel) level()).sendParticles(ParticleTypes.FIREWORK, getX(), getY() + 1, getZ(), getRealSize().getX() * getRealSize().getY() * getRealSize().getZ(), 0, 0, 0, 0.2);
	}

	@Nullable
	public UUID getOwnerID() {
		return structure == null ? null : structure.getOwnerID();
	}

	// Parked ships are as solid as the ground, and getting into their bounding box is not touching them
	@Override
	public void push(Entity entity) {
		if (!canBeCollidedWith()) {
			super.push(entity);
		}
	}

	@Override
	public boolean hasEnoughSpaceFor(Entity entity) {
		return super.hasEnoughSpaceFor(entity) && getHull(1F) != null && !getHull(1F).collisions(entity.getBoundingBox().inflate(0.2)).isEmpty();
	}

	@Override
	public void onAddedToLevel() {
		super.onAddedToLevel();
		GummiHull.load(this);
		if (!level().isClientSide) {
			GummiShipData.get(getServer()).onLoaded(this);
		}
	}

	@Override
	public void onRemovedFromLevel() {
		super.onRemovedFromLevel();
		if (!level().isClientSide) {
			GummiShipData.get(getServer()).onUnloaded(this);
		}
	}

	public void destroy(Item[] dropItems) {
		this.kill();
		if (this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
			Vec3i gummiSize = getRealSize();
			int scatterRadius = Math.max(Math.max(gummiSize.getX(), gummiSize.getY()), gummiSize.getZ());
			for(Item dropItem : dropItems) {
				ItemStack itemstack = new ItemStack(dropItem);
				itemstack.set(DataComponents.CUSTOM_NAME, this.getCustomName());

				int randomX = level().random.nextInt(scatterRadius*2)-scatterRadius;
				int randomY = level().random.nextInt(scatterRadius*2)-scatterRadius;
				int randomZ = level().random.nextInt(scatterRadius*2)-scatterRadius;

				ItemEntity itementity = new ItemEntity(this.level(), this.getX()+randomX, this.getY()+randomY, this.getZ()+randomZ, itemstack);
				itementity.setDefaultPickUpDelay();
				if (this.captureDrops() != null) {
					this.captureDrops().add(itementity);
				} else {
					this.level().addFreshEntity(itementity);
				}
			}
		}

	}

	@Override
	protected int getMaxPassengers() {
		return getShipStats().passengerSlots.size(); //Passengers
	}

	float getSpeed() {
		return getShipStats().speed;
	}

	float getEffectiveSpeed(){
		return getShipStats().getEffectiveSpeed();
	}

	int getWeight() {
		return getShipStats().weight;
	}

	float getArmour(){
		return getShipStats().armour;
	}

	public ShipStats getShipStats(){
		if(shipStats == null){
			shipStats = Utils.getShipStats(structure);
		}
		return shipStats;
	}

	int isXEven = -1;
	int isZEven = -1;

	@Override
	protected Vec3 getPassengerAttachmentPoint(Entity entity, EntityDimensions dimensions, float partialTick) {
		return seatOffset(entity, getRoll(partialTick));
	}

	// How far the roll has carried this passenger from their seat, where their rendered position has them
	public Vec3 getRollShift(Entity passenger, float partialTick) {
		if (rollTicks <= 0 || !hasPassenger(passenger)) {
			return Vec3.ZERO;
		}
		// Their position from last tick was set with the roll as it is now at 0, and the current one at 1
		Vec3 shown = seatOffset(passenger, getRoll(0F)).lerp(seatOffset(passenger, getRoll(1F)), partialTick);
		return shown.subtract(seatOffset(passenger, 0F));
	}

	private Vec3 seatOffset(Entity entity, float roll) {
		int i = getPassengers().indexOf(entity); //return index of the entity in the big array
		double x = getShipStats().passengerSlots.get(i).x();
		double y = getShipStats().passengerSlots.get(i).y();
		double z = getShipStats().passengerSlots.get(i).z();
		if(isXEven == -1 || isZEven == -1) {
			isXEven = Utils.isStructureEven(structure)[0] ? 1 : 0;
			isZEven = Utils.isStructureEven(structure)[1] ? 1 : 0;
		}
		boolean xEven = isXEven == 1;
		boolean zEven = isZEven == 1;

		Vec3 seat = new Vec3(structure.getWidth()/2-x + (xEven ? -0.5F: 0), (structure.getHeight()/2F)+y-structure.getHeight()/2, structure.getDepth()/2-z + (zEven ? 0.5F: 0));
		if (roll != 0F) {
			// Seats are mirrored on X against the renderer's frame, so the pivot is too
			Vec3 pivot = getRollPivot();
			seat = seat.subtract(-pivot.x, pivot.y, 0).zRot(-roll * Mth.DEG_TO_RAD).add(-pivot.x, pivot.y, 0);
		}
		return seat
				.xRot(-this.getXRot() * 0.017453292F)
				.yRot(-this.getYRot() * 0.017453292F);
	}

	public float currentSpeed = 0F;
	private final float acceleration = 0.02F;
	private final float deceleration = 0.02F;
	private final float brake = 0.5F;

	//private boolean flightType3D = false;

	public float currentRotationSpeed = 0F;
	private final float legacyRotationAcceleration = 0.08F;
	private final float legacyRotationDeceleration = 0.08F;

	public float currentVerticalSpeed = 0F;
	public float currentStrafeSpeed = 0F;
	private final float ascendAcceleration = 0.04F;
	private final float descendAcceleration = 0.04F;

	// How far up/down the ship is allowed to tilt to follow the pilot's look direction, and how fast
	// (degrees per tick) it turns to catch up to that target pitch.
	private final float maxShipPitch = 60F;
	private final float pitchTurnRate = 3F;

	// Server side: set by the pilot's client. Client side: what was last sent, so it is only sent when it changes
	public boolean pilotThrusting;

	public void setPilotThrusting(boolean thrusting) {
		pilotThrusting = thrusting;
		if (!level().isClientSide) {
			entityData.set(THRUSTING, thrusting);
		}
	}

	// The pilot's own client knows straight away; everyone else waits for the server
	public boolean isThrusting() {
		return pilotThrusting || entityData.get(THRUSTING);
	}

	// More mobility, up to MAX_ROLL_MOBILITY, makes the roll faster and dodge further
	public static final int ROLL_TICKS = 16, MIN_ROLL_TICKS = 10, MAX_ROLL_MOBILITY = 40, DOUBLE_TAP = 7;
	private static final float ROLL_DODGE = 0.2F, MAX_DODGE_DISTANCE = 1.75F;
	private int rollDir, rollTicks, rollDuration = ROLL_TICKS;
	private float rollDodge = ROLL_DODGE;
	private int tapLeft, tapRight;
	private boolean prevLeft, prevRight;
	private GummiStructure pivotFrom;
	private Vec3 rollPivot = Vec3.ZERO;

	// Centre of the blocks actually placed, in the renderer's frame once the ship is turned and tilted
	public Vec3 getRollPivot() {
		if (structure != pivotFrom) {
			pivotFrom = structure;
			rollPivot = structure == null ? Vec3.ZERO : findRollPivot(structure);
		}
		return rollPivot;
	}

	private static Vec3 findRollPivot(GummiStructure structure) {
		BlockState[][][] blocks = structure.getBlocks();
		int minX = Integer.MAX_VALUE, maxX = -1, minY = Integer.MAX_VALUE, maxY = -1;
		for (int x = 0; x < blocks.length; x++) {
			for (int y = 0; y < blocks[x].length; y++) {
				for (int z = 0; z < blocks[x][y].length; z++) {
					BlockState state = blocks[x][y][z];
					if (state != null && !state.isAir()) {
						minX = Math.min(minX, x);
						maxX = Math.max(maxX, x);
						minY = Math.min(minY, y);
						maxY = Math.max(maxY, y);
					}
				}
			}
		}
		if (maxX < 0) {
			return new Vec3(0, structure.getHeight() / 2F, 0);
		}
		// Blocks of an even ship are drawn half a block over
		float evenShift = Utils.isStructureEven(structure)[0] ? 0.5F : 0F;
		return new Vec3((minX + maxX + 1) / 2F + evenShift - structure.getWidth() / 2F, (minY + maxY + 1) / 2F, 0);
	}

	// Only Aero gummis give mobility, so rolling needs at least one
	public boolean canRoll() {
		return structure != null && getShipStats().mobility() > 0;
	}

	private void detectRoll() {
		if (tapLeft > 0)
			tapLeft--;
		if (tapRight > 0)
			tapRight--;
		if (inputLeft && !prevLeft) {
			if (tapLeft > 0)
				requestRoll(-1);
			else
				tapLeft = DOUBLE_TAP;
			tapRight = 0;
		}
		if (inputRight && !prevRight) {
			if (tapRight > 0)
				requestRoll(1);
			else
				tapRight = DOUBLE_TAP;
			tapLeft = 0;
		}
		prevLeft = inputLeft;
		prevRight = inputRight;
	}

	private void requestRoll(int dir) {
		tapLeft = tapRight = 0;
		if (rollTicks > 0 || getFuel() <= 0 || !canRoll()) {
			return;
		}
		startRoll(dir);
		PacketHandler.sendToServer(new CSGummiRollPacket(getId(), dir > 0));
	}

	public void startRoll(int dir) {
		if (rollTicks > 0 || !canRoll()) {
			return;
		}
		float f = Math.min(getShipStats().mobility(), MAX_ROLL_MOBILITY) / (float) MAX_ROLL_MOBILITY;
		rollDuration = Math.round(Mth.lerp(f, ROLL_TICKS, MIN_ROLL_TICKS));
		// The push is spread over fewer ticks, so it is scaled up to keep the distance growing
		rollDodge = ROLL_DODGE * Mth.lerp(f, 1F, MAX_DODGE_DISTANCE) * ROLL_TICKS / rollDuration;
		rollDir = dir;
		rollTicks = rollDuration;
		if (!level().isClientSide) {
			entityData.set(ROLL, (byte) dir);
		}
	}

	// Degrees around the ship's length, positive to the right
	public float getRoll(float partialTicks) {
		if (rollTicks <= 0) {
			return 0F;
		}
		float t = Math.min((rollDuration - rollTicks + partialTicks) / rollDuration, 1F);
		return rollDir * 360F * t * t * (3F - 2F * t);
	}

	private GummiStructure enginesFrom;
	private final Set<Direction> pushes = EnumSet.noneOf(Direction.class);

	/** Whether the ship can move that way, along its own model: north is forward and east is right */
	public boolean canPush(Direction way) {
		if (!ModConfigs.SERVER.gummiDirectionalEngines.get()) {
			return true;
		}
		if (structure != enginesFrom) {
			enginesFrom = structure;
			pushes.clear();
			if (structure != null) {
				for (BlockState[][] plane : structure.getBlocks()) {
					for (BlockState[] column : plane) {
						for (BlockState state : column) {
							if (state != null && state.getBlock() instanceof GummiEngineBlock engine) {
								pushes.add(engine.getFlameDirection(state).getOpposite());
							}
						}
					}
				}
			}
		}
		return pushes.contains(way);
	}

	/** Sideways push of the roll, positive to the right */
	private float getRollPush() {
		return rollTicks <= 0 || !canPush(rollDir > 0 ? Direction.EAST : Direction.WEST) ? 0F : rollDir * rollDodge * Mth.sin((rollDuration - rollTicks) / (float) rollDuration * Mth.PI);
	}

	// The ship's own friction wipes vertical motion every tick, so the boost upwards or downwards is handed out over a few
	private float boostLift;

	public void boostVertically(double lift) {
		boostLift = (float) lift * 0.5F;
	}

	private Vec3 carryWay, carryPull;
	private double carrySpeed;

	/** Pilot side: the next tick goes at least this fast that way, with a pull towards another */
	public void carry(Vec3 way, double speed, Vec3 pull) {
		carryWay = way;
		carrySpeed = speed;
		carryPull = pull;
	}

	@Override
	void controlBoat() {
		if (level().isClientSide) {
			detectRoll();
		}

		inputForward &= canPush(Direction.NORTH);
		inputBackward &= canPush(Direction.SOUTH);
		inputUp &= canPush(Direction.UP);
		inputDown &= canPush(Direction.DOWN);
		if (isFlightType3D()) { // They turn the ship in 2D
			inputLeft &= canPush(Direction.WEST);
			inputRight &= canPush(Direction.EAST);
		}

		boolean thrusting = inputLeft || inputRight || inputUp || inputDown || inputForward || inputBackward;
		if (level().isClientSide && thrusting != pilotThrusting) {
			pilotThrusting = thrusting;
			PacketHandler.sendToServer(new CSGummiThrottlePacket(getId(), thrusting));
		}

		if(getFuel() <= 0){
			inputLeft = inputRight = inputUp = inputForward = inputBackward = false;
			inputDown = true;
		}

		if (this.isVehicle()) {
			//Forward / Backwards
			float targetSpeed = 0F;
			if (this.inputForward)
				targetSpeed = getEffectiveSpeed();
			else if (this.inputBackward)
				targetSpeed = -getEffectiveSpeed()/2F;

			float delta = targetSpeed - currentSpeed;

			if(targetSpeed == 0){
				currentSpeed += delta * brake;
				if (currentSpeed < targetSpeed)
					currentSpeed = targetSpeed;
			} else {
				if (delta > 0) {
					// Forward
					if(currentSpeed < shipStats.speed()) { //Top cap so it doesn't go faster than intended
						currentSpeed += delta * acceleration;
					} else {
						currentSpeed = shipStats.speed();
					}
					if (currentSpeed > targetSpeed)
						currentSpeed = targetSpeed;
				} else {
					// Backwards
					if(currentSpeed > -shipStats.speed()) {
						currentSpeed += delta * deceleration;
					} else {
						currentSpeed = -shipStats.speed();
					}
					if (currentSpeed < targetSpeed)
						currentSpeed = targetSpeed;
				}
			}

			if (isFlightType3D()) {
				float previousYRot = this.getYRot();
				float yawTurnRate = getShipStats().getTurnRate();
				float yawDelta = Mth.wrapDegrees(this.cameraY - this.getYRot());
				float yawStep = Mth.clamp(yawDelta, -yawTurnRate, yawTurnRate);
				this.setYRot(this.getYRot() + yawStep);
				this.currentRotationSpeed = yawStep;
				this.deltaRotation = this.getYRot() - previousYRot;

				float targetPitch = Mth.clamp(this.cameraX, -maxShipPitch, maxShipPitch);
				float pitchDelta = Mth.wrapDegrees(targetPitch - this.getXRot());
				float pitchStep = Mth.clamp(pitchDelta, -yawTurnRate, yawTurnRate);
				this.setXRot(this.getXRot() + pitchStep);
			} else {
				// ============ Original 2D key-steered flight ============
				// Left / Right
				float targetRotation = 0F;

				if (this.inputLeft)
					targetRotation = -getShipStats().getTurnRate();
				else if (this.inputRight)
					targetRotation = getShipStats().getTurnRate();

				float rotationDelta = targetRotation - currentRotationSpeed;
				if(targetRotation == 0){
					currentRotationSpeed += rotationDelta * brake;
					if (Math.abs(currentRotationSpeed) < targetRotation)
						currentRotationSpeed = targetRotation;
				} else {
					if (rotationDelta > 0) {
						currentRotationSpeed += rotationDelta * legacyRotationAcceleration;
						if (currentRotationSpeed > targetRotation)
							currentRotationSpeed = targetRotation;
					} else {
						currentRotationSpeed += rotationDelta * legacyRotationDeceleration;
						if (currentRotationSpeed < targetRotation)
							currentRotationSpeed = targetRotation;
					}
				}
				this.deltaRotation = currentRotationSpeed;
				this.setYRot(this.getYRot() + this.deltaRotation);

				// Re-level the pitch back to 0 ("parking") instead of following the camera.
				float pitchDelta = Mth.wrapDegrees(0F - this.getXRot());
				float pitchStep = Mth.clamp(pitchDelta, -pitchTurnRate, pitchTurnRate);
				this.setXRot(this.getXRot() + pitchStep);
			}

			// UP / Down
			float targetVertical = 0;

			if (this.inputUp)
				targetVertical = getEffectiveSpeed();
			else if (this.inputDown)
				targetVertical = -getEffectiveSpeed()*2;

			float verticalDelta = targetVertical - currentVerticalSpeed;

			if(targetVertical == 0){
				currentVerticalSpeed += verticalDelta * brake;
				if (Math.abs(currentVerticalSpeed) < targetVertical)
					currentVerticalSpeed = targetVertical;
			} else {
				if (verticalDelta > 0) {
					// Forward
					currentVerticalSpeed += verticalDelta * ascendAcceleration;
					if (currentVerticalSpeed > targetVertical)
						currentVerticalSpeed = targetVertical;
				} else {
					// Backwards
					currentVerticalSpeed += verticalDelta * descendAcceleration;
					if (currentVerticalSpeed < targetVertical)
						currentVerticalSpeed = targetVertical;
				}
			}

			if (isFlightType3D()) {
				float targetStrafe = 0;
				if (this.inputLeft)
					targetStrafe = -getEffectiveSpeed();
				else if (this.inputRight)
					targetStrafe = getEffectiveSpeed();

				float strafeDelta = targetStrafe - currentStrafeSpeed;
				if (targetStrafe == 0) {
					currentStrafeSpeed += strafeDelta * brake;
					if (Math.abs(currentStrafeSpeed) < 0.001F) currentStrafeSpeed = 0;
				} else {
					if (strafeDelta > 0) {
						currentStrafeSpeed += strafeDelta * ascendAcceleration;
						if (currentStrafeSpeed > targetStrafe) currentStrafeSpeed = targetStrafe;
					} else {
						currentStrafeSpeed += strafeDelta * descendAcceleration;
						if (currentStrafeSpeed < targetStrafe) currentStrafeSpeed = targetStrafe;
					}
				}

				// Forward/backward follows the ship's look direction (yaw + pitch).
				// A/D strafe laterally with their own independent speed, not tied to currentSpeed.
				Vec3 lookDirection = this.calculateViewVector(this.getXRot(), this.getYRot());
				Vec3 strafeDirection = lookDirection.cross(new Vec3(0, 1, 0)).normalize();
				this.setDeltaMovement(this.getDeltaMovement()
						.add(lookDirection.scale(currentSpeed))
						.add(strafeDirection.scale(currentStrafeSpeed))
						.add(0, currentVerticalSpeed, 0));
			} else {
				currentStrafeSpeed = 0;
				this.setDeltaMovement(this.getDeltaMovement().add((Mth.sin(-this.getYRot() * 0.017453292F) * currentSpeed), currentVerticalSpeed,(Math.cos(this.getYRot() * 0.017453292F) * currentSpeed)));
			}

			if (boostLift != 0F) {
				this.setDeltaMovement(this.getDeltaMovement().add(0, boostLift, 0));
				boostLift = Math.abs(boostLift) < 0.001F ? 0F : boostLift * 0.5F;
			}

			if (carryWay != null) {
				this.setDeltaMovement(this.getDeltaMovement().add(carryPull).add(carryWay.scale(Math.max(0, carrySpeed - this.getDeltaMovement().dot(carryWay)))));
				carryWay = null;
			}

			if (rollTicks > 0) {
				Vec3 right = this.calculateViewVector(0F, this.getYRot()).cross(new Vec3(0, 1, 0)).normalize();
				this.setDeltaMovement(this.getDeltaMovement().add(right.scale(getRollPush())));
			}
		}
	}

	@Override
	protected boolean canAddPassenger(Entity passenger) {
		if(passenger instanceof Player) //If it's a player allow them
			return super.canAddPassenger(passenger);
		// Otherwise only allow them if there's an empty slot after they mount
		return getPassengers().size() < getShipStats().passengerSlots().size() - 1;
	}


	/** Returns and caches the real size */
	private GummiStructure sizedFrom;
	private Vec3i realSize;

	public Vec3i getRealSize() {
		if (realSize == null || structure != sizedFrom) {
			sizedFrom = structure;
			realSize = structure == null ? Vec3i.ZERO : Utils.getRealGummiStructureSize(structure);
		}

		return realSize;
	}

	private GummiStructure hullFrom;
	private GummiHull.Shape hullShape;

	@Nullable
	public GummiHull getHull(float partialTick) {
		if (structure != hullFrom) {
			hullFrom = structure;
			boolean[] even = Utils.isStructureEven(structure);
			hullShape = GummiHull.Shape.of(structure, new Vec3((even[0] ? 0.5 : 0) - structure.getWidth() / 2.0, 0, (even[1] ? -0.5 : 0) - structure.getDepth() / 2.0));
		}
		return hullShape == null ? null : new GummiHull(hullShape, getPosition(partialTick), getViewYRot(partialTick), getViewXRot(partialTick), getRoll(partialTick), getRollPivot());
	}

	@Override
	public EntityDimensions getDimensions(Pose pose) {
		Vec3i size = getRealSize();
		return EntityDimensions.scalable(Math.max(size.getX(), size.getZ()), size.getY());
	}

	@Override
	public void tick() {
		super.tick();
		if (boostTicks > 0) {
			boostTicks--;
		}
		if (!level().isClientSide) {
			if (GummiShipData.get(getServer()).isReplaced(this)) {
				discard();
				return;
			}
			sinceHazard++;
			// A hangar may have repaired it already
			hazardDamage = Math.min(hazardDamage, getDamage());
			if (hazardDamage > 0 && sinceHazard > 200 && sinceHazard % 20 == 0) {
				float healed = Math.min(hazardDamage, Math.max(0.5F, getArmour() * 0.02F));
				hazardDamage -= healed;
				setDamage(getDamage() - healed);
			}
		}
		// Nobody at the controls: both sides forget the throttle, so a new pilot starts from a clean state
		if (getControllingPassenger() == null) {
			setPilotThrusting(false);
			// Only as precise as it is sent to the clients, or its blocks would not be in the same place for those walking on it
			setYRot(Mth.floor(getYRot() * 256F / 360F + 0.001F) * 360F / 256F);
			setXRot(Mth.approach(getXRot(), 0F, pitchTurnRate));
		}
		if (rollTicks > 0 && --rollTicks == 0) {
			rollDir = 0;
			if (!level().isClientSide) {
				entityData.set(ROLL, (byte) 0);
			}
		}
		//setFuel(200);
		if (structure == null || structure.getBlocks().length == 0) {
			this.kill();
		} else {
			boolean empty = true;
			BlockState[][][] blocks = structure.getBlocks();
			// Stop scanning as soon as we find the first non-null block - we only need to know
			// whether the structure is empty or not, no need to keep checking every remaining cell
			// (this runs every tick, for every gummi ship, and ships can easily be 20x20x20+ cells).
			outer:
			for (int x = 0; x < structure.getWidth(); x++) {
				for (int y = 0; y < structure.getHeight(); y++) {
					for (int z = 0; z < structure.getDepth(); z++) {
						if (blocks[x][y][z] != null) {
							empty = false;
							break outer;
						}
					}
				}
			}
			if (empty) {
				this.kill();
			} else {
				this.refreshDimensions();
			}
		}

		if(!level().isClientSide && this.shipStats != null) {
			int fuelConsumption = shipStats.getFuelPerTick();

			// Only the pilot's own flying burns fuel: being pushed, knocked about or carried along does not
			boolean piloted = getControllingPassenger() != null && pilotThrusting;

			if(piloted && getYRot() != prevRot){ //If rotates remove half of what moving takes
				remFuel((int) Math.max(fuelConsumption * 0.3F,1));
			}
			boolean moved = this.position().distanceToSqr(prevX, prevY, prevZ) > 0.0001D;
			//If moves take as much fuel as engine power the ship has
			if (moved && piloted && getFuel() > 0) {
				if(getY() < prevY){//If it's landing use 70% of the fuel it should
					remFuel((int) Math.max(fuelConsumption * 0.7F,1));
				} else if(getY() > prevY){//If it's taking off use 130% of the fuel it should
					remFuel((int) Math.max(fuelConsumption * 1.3F,1));
				} else {
					remFuel(fuelConsumption);
				}
			}

			prevX = getX();
			prevY = getY();
			prevZ = getZ();
			prevRot = getYRot();
		}
	}
	private double prevX, prevY, prevZ, prevRot;

	@Override
	public InteractionResult interact(Player player, InteractionHand hand) {
		if (!this.level().isClientSide) {
			player.startRiding(this);
		}
		return InteractionResult.sidedSuccess(this.level().isClientSide);
	}

	public static AttributeSupplier.Builder registerAttributes() {
		return Mob.createLivingAttributes()
				.add(Attributes.MAX_HEALTH, 20.0D)
				.add(Attributes.MOVEMENT_SPEED, 1.0D)
				.add(Attributes.KNOCKBACK_RESISTANCE, 1000.0D)
				.add(Attributes.FOLLOW_RANGE, 0.0D)
				.add(Attributes.ATTACK_DAMAGE, 0.0D)
				.add(Attributes.ATTACK_KNOCKBACK, 1.0D)
				;
	}
	private static final EntityDataAccessor<CompoundTag> DATA = SynchedEntityData.defineId(GummiShipEntity.class, EntityDataSerializers.COMPOUND_TAG);
	private static final EntityDataAccessor<Integer> FUEL = SynchedEntityData.defineId(GummiShipEntity.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Boolean> FLIGHT_TYPE_3D = SynchedEntityData.defineId(GummiShipEntity.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> THRUSTING = SynchedEntityData.defineId(GummiShipEntity.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Byte> ROLL = SynchedEntityData.defineId(GummiShipEntity.class, EntityDataSerializers.BYTE);

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
		super.defineSynchedData(pBuilder);
		pBuilder.define(DATA, new CompoundTag());
		pBuilder.define(FUEL, 0);
		pBuilder.define(FLIGHT_TYPE_3D, false);
		pBuilder.define(THRUSTING, false);
		pBuilder.define(ROLL, (byte) 0);
	}

	public CompoundTag getData() {
		return data;
	}

	public void setData(CompoundTag struct) {
		this.entityData.set(DATA, struct);
		structure = new GummiStructure(level().registryAccess(), struct);
	}

	public int getFuel() {
		return ModConfigs.SERVER.gummiShipFuelSystem.get() ? fuel : 100000;
	}

	public void setFuel(int fuel) {
		this.entityData.set(FUEL, fuel);
		this.fuel = fuel;
	}

	public void addFuel(int fuel) {
		setFuel(Math.min(getFuel() + fuel, getMaxFuel()));
	}

	public void remFuel(int fuel) {
		if(!WorldMap.isWorldMap(this)) {
			setFuel(Math.max(getFuel() - fuel, 0));
		}
	}

	public int getMaxFuel(){
		return Utils.getFEStatsPerLevel(getShipLevel())[0]/2;
	}

	public static int getMaxFuelForSize(int size){
		return Utils.getFEStatsPerLevel((size - 5) / 2)[0]/2;
	}

	public boolean isFlightType3D() {
		return this.entityData.get(FLIGHT_TYPE_3D);
	}

	public void setFlightType3D(boolean flightType3D) {
		this.entityData.set(FLIGHT_TYPE_3D, flightType3D);
	}

	public int getShipLevel(){
		return ((structure.getWidth() - 5) / 2);
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
		super.onSyncedDataUpdated(key);
		if (key.equals(DATA)) {
			CompoundTag tag = this.entityData.get(DATA);
			structure = new GummiStructure(level().registryAccess(), tag);
		}
		if (key.equals(FUEL)) {
			this.fuel = this.entityData.get(FUEL);
		}
		// The pilot already started it
		if (key.equals(ROLL) && level().isClientSide && !isControlledByLocalInstance() && this.entityData.get(ROLL) != 0) {
			startRoll(this.entityData.get(ROLL));
		}
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		compound.put("data",structure.serializeNBT(this.level().registryAccess()));
		compound.putInt("fuel", fuel);
		compound.putFloat("damage", getDamage());
		compound.putFloat("hazardDamage", hazardDamage);
		compound.putBoolean("flightType3D", isFlightType3D());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		this.setData(compound.getCompound("data"));
		this.setFuel(compound.getInt("fuel"));
		this.setDamage(compound.getFloat("damage"));
		this.hazardDamage = compound.getFloat("hazardDamage");
		this.setFlightType3D(!compound.contains("flightType3D") || compound.getBoolean("flightType3D"));
	}

	public CompoundTag getDataManager() {
		return this.entityData.get(DATA);
	}

	public int getFuelManager() {
		return this.entityData.get(FUEL);
	}

	@Override
	public void writeSpawnData(RegistryFriendlyByteBuf buf) {
		CompoundTag nbt = structure.serializeNBT(level().registryAccess());
		buf.writeNbt(nbt);
		buf.writeInt(fuel);
		buf.writeBoolean(isFlightType3D());
	}

	@Override
	public void readSpawnData(RegistryFriendlyByteBuf buf) {
		CompoundTag nbt = buf.readNbt();
		if (nbt != null) {
			structure = new GummiStructure(level().registryAccess(), nbt);
			this.setData(nbt);
		}
		this.setFuel(buf.readInt());
		this.setFlightType3D(buf.readBoolean());
	}

	@Override
	protected void positionRider(Entity passenger, Entity.MoveFunction callback) {
		if (isFlightType3D()) {
			if (!this.hasPassenger(passenger)) return;
			Vec3 offset = this.getPassengerAttachmentPoint(passenger, passenger.getDimensions(Pose.SITTING), 1.0F);
			Vec3 worldPos = new Vec3(this.getX() + offset.x, this.getY() + offset.y, this.getZ() + offset.z);
			callback.accept(passenger, worldPos.x, worldPos.y, worldPos.z);
		} else {
			super.positionRider(passenger, callback);
		}
	}

	@Override
	public void onPassengerTurned(Entity entityToUpdate) {
		if (!isFlightType3D()) {
			super.onPassengerTurned(entityToUpdate);
		}
	}
}