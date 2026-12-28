package online.kingdomkeys.kingdomkeys.magic;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.effects.ModMobEffects;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.stc.SCMagicEffectPacket;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.util.List;

public class MagicZeroGravity extends Magic {

	public MagicZeroGravity(ResourceLocation registryName, int tier, ResourceLocation gmAbility) {
		super(registryName, false, gmAbility);
		setTier(tier);
	}

	@Override
	public void magicUse(LivingEntity player, LivingEntity caster, float fullMPBlastMult, LivingEntity lockOnEntity) {
		int time = (int) (casterMagicStat(caster) * getRealDamageMult(caster));
		float radius = getTier() + 1 + (getMagicLocalLevel(caster) * 0.2F);

		PacketHandler.sendToAllAround(new SCMagicEffectPacket(SCMagicEffectPacket.MagicType.ZERO_GRAVITY, player.position(), radius), player);

		List<LivingEntity> list = Utils.getLivingEntitiesInRadiusExcludingParty(caster, radius);
		list.remove(this);

		for (LivingEntity e : list) {
			e.addEffect(new MobEffectInstance(ModMobEffects.ZERO_GRAVITY, time, 1, false, false, false));
		}

		player.swing(InteractionHand.MAIN_HAND);
	}

	@Override
	public void playMagicCastSound(LivingEntity player, LivingEntity caster) {
		switch (getTier()) {
			case 0 -> player.level().playSound(null, player.position().x(), player.position().y(), player.position().z(), ModSounds.zeroGravity.get(), SoundSource.PLAYERS, 1F, 1F);
			case 1 -> player.level().playSound(null, player.position().x(), player.position().y(), player.position().z(), ModSounds.zeroGravity.get(), SoundSource.PLAYERS, 1F, 1F);
			case 2 -> player.level().playSound(null, player.position().x(), player.position().y(), player.position().z(), ModSounds.zeroGravity.get(), SoundSource.PLAYERS, 1F, 1F);
			case 3 -> player.level().playSound(null, player.position().x(), player.position().y(), player.position().z(), ModSounds.zeroGravity.get(), SoundSource.PLAYERS, 1F, 1F);
		}
	}

}
