package online.kingdomkeys.kingdomkeys.magic;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.stc.SCMagicEffectPacket;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.util.List;

public class MagicStatusEffectRadius extends Magic {

	Holder<MobEffect> effectType;
	SoundEvent sound;
	int color;

	public MagicStatusEffectRadius(ResourceLocation registryName, int tier, ResourceLocation gmAbility, Holder<MobEffect> effectType, SoundEvent sound, int color) {
		super(registryName, true, gmAbility);
		this.effectType = effectType;
		this.sound = sound;
		this.color = color;
		setTier(tier);
	}

	@Override
	public void magicUse(LivingEntity player, LivingEntity caster, float fullMPBlastMult, LivingEntity lockOnEntity) {
		int time = (int) (casterMagicPool(caster) * (4F + getRealDamageMult(caster) / 2F)); //in ticks

		if (is(Strings.Magic_Bind) || is(Strings.Magic_Mini))
			time = (int) (casterMagicStat(caster) * getRealDamageMult(caster));

		float radius = 2 + (getMagicLocalLevel(caster) * 0.2F);
		PacketHandler.sendToAllAround(new SCMagicEffectPacket(SCMagicEffectPacket.MagicType.STATUS, player.position(), radius, color), player);

		List<LivingEntity> list = Utils.getLivingEntitiesInRadiusExcludingParty(caster, radius);
		list.remove(this);

		for (LivingEntity e : list) {
			e.addEffect(new MobEffectInstance(effectType, time, getTier(), false, false, false));
		}
		caster.swing(InteractionHand.MAIN_HAND);
	}

	@Override
	public void playMagicCastSound(LivingEntity player, LivingEntity caster) {
		player.level().playSound(null, player.position().x(), player.position().y(), player.position().z(), sound, SoundSource.PLAYERS, 1F, 1F);
	}

}