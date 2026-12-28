package online.kingdomkeys.kingdomkeys.entity.magic;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.entity.mob.MarluxiaEntity;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.stc.SCMagicEffectPacket;
import online.kingdomkeys.kingdomkeys.util.Utils;

public class WarpEntity extends BaseMagicProjectile {
	int maxTicks = 100;
	float chanceMulti = 1;

	public WarpEntity(EntityType<? extends ThrowableProjectile> type, Level world) {
		super(type, world);
		this.blocksBuilding = true;
	}

	public WarpEntity(Level world, LivingEntity player, float dmgMult) {
		super(ModEntities.TYPE_WARP.get(), player, world);
		this.chanceMulti = dmgMult;
	}

	@Override
	protected double getDefaultGravity() {
		return 0;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {

	}

	@Override
	public void tick() {
		if (this.tickCount > maxTicks) {
			this.remove(RemovalReason.KILLED);
		}

		if (tickCount > 2) level().addParticle(ParticleTypes.DRAGON_BREATH, getX(), getY(), getZ(), 0, 0, 0);

		super.tick();
	}

	@Override
	protected void onImpact(HitResult hit) {
		float radius = 4F;
		PacketHandler.sendToAllAround(new SCMagicEffectPacket(SCMagicEffectPacket.MagicType.WARP, position().add(0, 1, 0), radius), this);

		for (LivingEntity e : targetsAround(radius, null)) {
			if (!(Utils.isHostile(e) || e instanceof ServerPlayer)) {
				continue;
			}

			if (e instanceof MarluxiaEntity || e instanceof EnderDragon || e instanceof WitherBoss || e instanceof Warden) {
				continue;
			}

			//boolean chance = level().random.nextFloat() < (0.10F + localLevel * 0.1F);
			boolean chance = level().random.nextFloat() < chanceMulti;
			if (chance) {
				if (e instanceof ServerPlayer player) {
					player.level().playSound(null, player.blockPosition(), ModSounds.warpHitPlayer.get(), SoundSource.PLAYERS, 1F, 1F);
					player.teleportRelative(Math.floor(level().random.nextDouble() * 100), 50, Math.floor(level().random.nextDouble() * 100));
				} else {
					e.kill();
				}
			}
		}
		remove(RemovalReason.KILLED);
	}
}