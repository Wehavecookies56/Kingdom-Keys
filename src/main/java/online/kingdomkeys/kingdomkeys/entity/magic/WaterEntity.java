package online.kingdomkeys.kingdomkeys.entity.magic;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.damagesource.KKDamageTypes;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.entity.ProjectileHits;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.stc.SCMagicEffectPacket;

import java.util.function.Supplier;

// Water, Watera, Waterga and Waterza: a shield spun around the caster that is then thrown, the higher tiers bursting where it lands
public class WaterEntity extends BaseMagicProjectile {

	public enum Tier {
		WATER(ModEntities.TYPE_WATER::get, 50, 1F, 40, 1F, 0.2F, 0),
		WATERA(ModEntities.TYPE_WATERA::get, 35, 1.2F, 50, 1.25F, 0.3F, 1),
		WATERGA(ModEntities.TYPE_WATERGA::get, 25, 1.4F, 100, 1.75F, 0.4F, 2),
		WATERZA(ModEntities.TYPE_WATERZA::get, 20, 1.6F, 100, 2F, 0.5F, 6);

		final Supplier<EntityType<WaterEntity>> type;
		// How long the shield spins before it is thrown, how wide and how fast
		public final int shieldTicks;
		public final float shieldRadius;
		public final int spin;
		final float speed;
		public final float ballRadius;
		// The burst where it lands, none for plain Water
		final float splashRadius;

		Tier(Supplier<EntityType<WaterEntity>> type, int shieldTicks, float shieldRadius, int spin, float speed, float ballRadius, float splashRadius) {
			this.type = type;
			this.shieldTicks = shieldTicks;
			this.shieldRadius = shieldRadius;
			this.spin = spin;
			this.speed = speed;
			this.ballRadius = ballRadius;
			this.splashRadius = splashRadius;
		}

		static Tier of(EntityType<?> type) {
			for (Tier tier : values()) {
				if (tier.type.get() == type) {
					return tier;
				}
			}
			return WATER;
		}
	}

	public final Tier tier;

	public WaterEntity(EntityType<? extends ThrowableProjectile> type, Level world) {
		super(type, world);
		this.tier = Tier.of(type);
	}

	public WaterEntity(Level world, LivingEntity player, float dmgMult, Tier tier) {
		super(tier.type.get(), player, world);
		this.tier = tier;
		this.dmgMult = dmgMult;
		setDamageType(KKDamageTypes.WATER);
	}

	@Override
	public void tick() {
		if(getOwner() == null)
			return;

		if(tickCount <= 1) {
			this.setDeltaMovement(0, 0, 0);

		} else if (tickCount < tier.shieldTicks) { //Shield
			setPos(getOwner().getX(), getY(), getOwner().getZ());
			double radius = tier.shieldRadius;
			dripAround(getOwner().position().add(0, 1, 0), radius);

			for (LivingEntity e : ProjectileHits.around(getOwner(), getOwner(), radius, null)) {
				damageEntity(e);
			}

		} else { //Projectile
			shootFromRotation(getOwner(), getOwner().getXRot(), getOwner().getYRot(), 0, tier.speed, 0);
			getOwner().level().playSound(null, getOwner().blockPosition(), SoundEvents.PLAYER_SWIM, SoundSource.PLAYERS, 1F, 1F);

			hurtMarked = true;
			dripAround(position(), tier.ballRadius);
			dripAround(position(), tier.ballRadius);
		}

		super.tick();
	}

	private void dripAround(Vec3 centre, double radius) {
		double angle = Math.random() * Math.PI * 2;
		level().addParticle(ParticleTypes.FALLING_WATER, centre.x + Math.cos(angle) * radius, centre.y, centre.z + Math.sin(angle) * radius, 0, 0, 0);
	}

	private void splash(float size) {
		PacketHandler.sendToAllAround(new SCMagicEffectPacket(SCMagicEffectPacket.MagicType.WATER, position(), size), this);
		((ServerLevel) level()).sendParticles(ParticleTypes.SPLASH, getX(), getY() + 0.3, getZ(), (int) (20 + size * 30), size / 2, 0.2, size / 2, 0.3);
		remove(RemovalReason.KILLED);
	}

	@Override
	protected void onImpact(HitResult hit) {
		LivingEntity struck = struck(hit);

		if (tier.splashRadius <= 0) {
			// It puts out whoever is burning and carries on, it only splashes on someone it may hurt or on the ground
			if (struck == null) {
				splash(0.8F);
			} else if (struck.isOnFire()) {
				struck.clearFire();
			} else if (canHarm(struck)) {
				damageEntity(struck);
				splash(0.8F);
			}

			interactWithBlocks(hit, 0);
			return;
		}

		if (struck != null) {
			if (struck.isOnFire()) {
				struck.clearFire();
			} else if (canHarm(struck)) {
				damageEntity(struck);
			}
		}

		float radius = tier.splashRadius;

		interactWithBlocks(hit, radius);

		// Fire around is put out whoever it is on, the splash itself only hurts those the caster may hurt
		for (LivingEntity e : everyoneAround(radius, struck)) {
			if (e.isOnFire()) {
				e.clearFire();
			} else if (canHarm(e)) {
				damageEntity(e);
			}
		}

		splash(radius);
	}
}
