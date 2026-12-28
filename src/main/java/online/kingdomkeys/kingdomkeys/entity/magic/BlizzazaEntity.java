package online.kingdomkeys.kingdomkeys.entity.magic;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import online.kingdomkeys.kingdomkeys.damagesource.KKDamageTypes;
import online.kingdomkeys.kingdomkeys.effects.ModMobEffects;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.magic.MagicData;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.stc.SCMagicEffectPacket;

public class BlizzazaEntity extends BaseMagicProjectile {
	int freezeTime;

	public BlizzazaEntity(EntityType<? extends ThrowableProjectile> type, Level world) {
		super(type, world);
		this.blocksBuilding = true;
	}

	public BlizzazaEntity(Level world, LivingEntity player, float dmgMult, int freezeTime) {
		super(ModEntities.TYPE_BLIZZAZA.get(), player, world);
		this.dmgMult = dmgMult;
		this.freezeTime = freezeTime;
		setDamageType(KKDamageTypes.ICE);
	}

	float radius = 6F;

	@Override
	public void tick() {
		boolean canFreeze = canInteract(MagicData.Interaction.FREEZE_WATER) || canInteract(MagicData.Interaction.FREEZE_LAVA);

		if(canFreeze && !level().isClientSide && level().getBlockState(blockPosition()) != Blocks.AIR.defaultBlockState()) {
			for(int x=(int)(getX()-radius/2);x<getX()+radius/2;x++) {
				for(int y=(int)(getY());y<getY()+1;y++) {
					for(int z=(int)(getZ()-radius/2);z<getZ()+radius/2;z++) {
						if ((getX() - x) * (getX() - x) + (getY() - y) * (getY() - y) + (getZ() - z) * (getZ() - z) <= radius/2 * radius/2) {
							freezeFluid(new BlockPos(x, y, z));
						}
					}
				}
			}
			remove(RemovalReason.KILLED);
		}

		if (tickCount > 2) {
			for (int i = 0; i < 4; i++) {
				level().addParticle(ParticleTypes.SNOWFLAKE, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
			}
		}

		super.tick();
	}

	@Override
	protected void onImpact(HitResult hit) {
		LivingEntity struck = struck(hit);
		if (struck != null && canHarm(struck)) {
			damageEntity(struck);
			if (!struck.isOnFire() && !wasGuarded(struck)) {
				freeze(struck);
			}
		}

		interactWithBlocks(hit, radius);

		PacketHandler.sendToAllAround(new SCMagicEffectPacket(SCMagicEffectPacket.MagicType.ICICLES, struck == null ? hit.getLocation() : struck.getBoundingBox().getCenter(), radius), this);

		// Fire around is put out whoever it is on, the cold itself only reaches those the caster may hurt
		for (LivingEntity e : everyoneAround(radius, struck)) {
			if (e.isOnFire()) {
				e.clearFire();
			} else if (canHarm(e)) {
				damageEntity(e);
				freeze(e);
			}
		}

		remove(RemovalReason.KILLED);
	}

	private void freeze(LivingEntity e) {
		MobEffectInstance freeze = e.getEffect(ModMobEffects.FREEZE);
		int duration = freezeTime;
		if (freeze != null) {
			duration += freeze.getDuration();
		}
		e.addEffect(new MobEffectInstance(ModMobEffects.FREEZE, duration, 0, false, false));
	}
}