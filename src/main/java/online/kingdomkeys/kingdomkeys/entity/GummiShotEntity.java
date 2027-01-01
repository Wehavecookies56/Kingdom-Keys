package online.kingdomkeys.kingdomkeys.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiWeaponBlock;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class GummiShotEntity extends ThrowableProjectile{

	int maxTicks = 100;
	public float dmg;
	// Kept apart from the owner, who may be destroyed before the shot lands
	private boolean enemyFire;

	public GummiShotEntity(EntityType<? extends ThrowableProjectile> type, Level world) {
		super(type, world);
		this.blocksBuilding = true;
	}

	public GummiShotEntity(EntityType<? extends ThrowableProjectile> type, Level world, LivingEntity player, String gummiType, float dmg) {
		super(type, player, world);
        this.dmg = dmg;
        this.enemyFire = player instanceof GummiEnemyEntity;
        setShotType(gummiType);
	}

    public GummiShotEntity(Level world, String gummiType, float dmg) {
        this(ModEntities.TYPE_GUMMI_SHOT.get(), world);
        this.dmg = dmg;
        setShotType(gummiType);
    }

    public GummiShotEntity(Level world, LivingEntity player, String gummiType, float dmg) {
        this(ModEntities.TYPE_GUMMI_SHOT.get(), world, player, gummiType, dmg);
    }

    @Override
    public void tick() {
        super.tick();

        int ticks = getTicks();
        if(getShotType().isEmpty())
            return;

        GummiWeaponBlock.ShotType projectileType = GummiWeaponBlock.ShotType.valueOf(getShotType().toUpperCase());
        if(projectileType.getRootType() == GummiWeaponBlock.ShotType.GRAVITY){
            if (ticks == 80) {
                gravityExplosion();
            } else if(ticks == 97){
                float radius = projectileType == GummiWeaponBlock.ShotType.GRAVITY ? 2F : 4F;
                Utils.getEntitiesInRadius(this, radius).forEach(this::damage);
                level().playSound(null, getX(),getY(),getZ(), ModSounds.laser.get(), SoundSource.PLAYERS, 2.5F, 0.4F);
            }
        }

        if(ticks > 100) {
            super.remove(RemovalReason.KILLED);
        }

        setTicks(getTicks()+1);
    }

    public void damage(Entity e){
        float damage = dmg * 0.5F;
        if(this.getOwner() != null)
            e.hurt(e.damageSources().thrown(this, this.getOwner()), damage); //Block redstone
        else
            e.hurt(e.damageSources().magic(), damage); //Ship shot

    }

    @Override
    protected boolean canHitEntity(Entity target) {
        // Shots are stopped by the hull, never by those riding inside, by other enemies nor by the ship they come out of
        if (target.getVehicle() instanceof GummiShipEntity || enemyFire && target instanceof GummiEnemyEntity
                || getOwner() != null && getOwner().getVehicle() == target) {
            return false;
        }
        return super.canHitEntity(target);
    }

    @Override
    protected void onHit(HitResult rtRes) {
        if (ProjectileHits.hitOwner(rtRes, getOwner())) {
            return;
        }
        super.onHit(rtRes);
        if (!level().isClientSide) {
            GummiWeaponBlock.ShotType projectileType = GummiWeaponBlock.ShotType.valueOf(getShotType().toUpperCase());
            LivingEntity target = ProjectileHits.target(rtRes, getOwner());
            if (target != null) {
                target.invulnerableTime = 0;
                if(this.getOwner() != null)
                    target.hurt(target.damageSources().thrown(this, this.getOwner()), dmg);
                else
                    target.hurt(target.damageSources().magic(), dmg);

                if(projectileType.getRootType() == GummiWeaponBlock.ShotType.GRAVITY){
                    gravityExplosion();
                } else {
                    super.remove(RemovalReason.KILLED);
                }
            } else if (rtRes instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof GummiShipEntity ship) {
                if(projectileType.getRootType() == GummiWeaponBlock.ShotType.GRAVITY){
                    gravityExplosion();
                } else {
                    if(enemyFire)
                        ship.hazardHurt(ship.damageSources().thrown(this, this.getOwner()), dmg);
                    else if(this.getOwner() != null)
                        ship.hurt(ship.damageSources().thrown(this, this.getOwner()), dmg);
                    else
                        ship.hurt(ship.damageSources().magic(), dmg);
                    super.remove(RemovalReason.KILLED);
                }
            }
            if (rtRes instanceof BlockHitResult hitResult) {
                if(getTicks() > 1){
                    if (!enemyFire)
                        mineMeteorite(hitResult.getBlockPos());
                    if(projectileType.getRootType() == GummiWeaponBlock.ShotType.GRAVITY){
                        gravityExplosion();
                    } else {
                        super.remove(RemovalReason.KILLED);
                    }
                }
            }
            remove(RemovalReason.KILLED);
        }
    }

    private void mineMeteorite(BlockPos pos) {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        BlockState state = serverLevel.getBlockState(pos);

        Entity shooter = getOwner();

		// Basalt drops nothing
        if (state.is(Blocks.BASALT)) {
            serverLevel.destroyBlock(pos, false, shooter);
            return;
        }

        if (!state.is(ModBlocks.gummiMeteor.get())) {
            return;
        }

        List<ItemStack> drops = Block.getDrops(state, serverLevel, pos, serverLevel.getBlockEntity(pos), shooter, ItemStack.EMPTY);
        serverLevel.destroyBlock(pos, false, shooter);

        if (shooter instanceof ServerPlayer player) {
            Utils.giveItems(player, false,drops);
        } else {
            drops.forEach(stack -> Block.popResource(serverLevel, pos, stack));
        }
    }

    private void gravityExplosion() {
        //Stop it
        this.setTicks(81);
        shoot(0,0,0, 0, 0);
    }

    @Override
	protected double getDefaultGravity() {
		return 0D;
	}

	@Override
	public void remove(RemovalReason reason) {
		if(tickCount > 100) {
			super.remove(RemovalReason.KILLED);
		}
	}

	public int getMaxTicks() {
		return maxTicks;
	}

	public void setMaxTicks(int maxTicks) {
		this.maxTicks = maxTicks;
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		if (this.entityData.get(OWNER).isPresent()) {
			compound.putString("OwnerUUID", this.entityData.get(OWNER).get().toString());
			compound.putString("ShotType", this.entityData.get(SHOT_TYPE));
            compound.putInt("ticks", getTicks());
		}
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		this.entityData.set(OWNER, Optional.of(UUID.fromString(compound.getString("OwnerUUID"))));
		this.entityData.set(SHOT_TYPE, compound.getString("ShotType"));
        setTicks(compound.getInt("ticks"));
	}

	private static final EntityDataAccessor<Optional<UUID>> OWNER = SynchedEntityData.defineId(GummiShotEntity.class, EntityDataSerializers.OPTIONAL_UUID);
	private static final EntityDataAccessor<String> SHOT_TYPE = SynchedEntityData.defineId(GummiShotEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> TICKS = SynchedEntityData.defineId(GummiShotEntity.class, EntityDataSerializers.INT);

	public Player getCaster() {
		return this.getEntityData().get(OWNER).isPresent() ? this.level().getPlayerByUUID(this.getEntityData().get(OWNER).get()) : null;
	}

	public void setCaster(UUID uuid) {
		this.entityData.set(OWNER, Optional.of(uuid));
	}

	public String getShotType() {
		return this.getEntityData().get(SHOT_TYPE);
	}
	
	public void setShotType(String color) {
		this.entityData.set(SHOT_TYPE, color);
	}

    public void setTicks(int ticks) {
        this.entityData.set(TICKS, ticks);
    }

    public int getTicks() {
        return this.entityData.get(TICKS);
    }


    @Override
	protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
		pBuilder.define(OWNER, Optional.of(new UUID(0L, 0L)));
		pBuilder.define(SHOT_TYPE, "");
        pBuilder.define(TICKS, 0);
	}
}
