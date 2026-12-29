package online.kingdomkeys.kingdomkeys.integration.epicfight.skills;

import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.ability.ModAbilities;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.event.EntityEventListener;
import yesman.epicfight.api.event.EpicFightEventHooks;
import yesman.epicfight.api.event.types.player.ModifyComboCounter;
import yesman.epicfight.registry.EpicFightRegistries;
import yesman.epicfight.registry.entries.EpicFightSkillDataKeys;
import yesman.epicfight.registry.entries.EpicFightSkills;
import yesman.epicfight.skill.*;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;

import java.util.List;

public class ComboExtender extends Skill {
	public static final DeferredRegister<SkillDataKey<?>> DATA_KEYS = DeferredRegister.create(EpicFightRegistries.Keys.SKILL_DATA_KEY, KingdomKeys.MODID);
	//Hits done in the current combo. Epic Fight's own counter can't be used because it is limited to the size of the moveset
	public static final DeferredHolder<SkillDataKey<?>, SkillDataKey<Integer>> COMBO_HITS = DATA_KEYS.register("combo_hits", () -> SkillDataKey.createSkillDataKey(ByteBufCodecs.INT, 0, false, ComboExtender.class));

	public ComboExtender(SkillBuilder<?> builder) {
		super(builder);
	}

	@Override
	public void onInitiate(SkillContainer container, EntityEventListener eventListener) {
		super.onInitiate(container, eventListener);

		eventListener.registerEvent(EpicFightEventHooks.Player.COMBO_ATTACK, event -> selectNextAttack(container), this);

		//Any action that breaks the combo (dash, air attack, dodge...) starts it over
		eventListener.registerEvent(EpicFightEventHooks.Animation.START_ACTION, event -> container.runOnServer(patch -> {
			int hits = container.getDataManager().getDataValue(COMBO_HITS);
			hits = patch.getPrimaryItemCapability().handleComboCounter(ModifyComboCounter.Causal.ANOTHER_ACTION_ANIMATION, patch, event.getAnimation(), hits);
			container.getDataManager().setData(COMBO_HITS, hits);
		}), this);
	}

	@Override
	public void updateContainer(SkillContainer container) {
		super.updateContainer(container);
		//Same time Epic Fight takes to reset its combo
		container.runOnServer(patch -> {
			if (patch.getTickSinceLastAction() > 16)
				container.getDataManager().setData(COMBO_HITS, 0);
		});
	}

	//Sets the combo counter to the attack that Epic Fight has to play next
	private static void selectNextAttack(SkillContainer container) {
		PlayerPatch<?> patch = container.getExecutor();
		List<AnimationManager.AnimationAccessor<? extends AttackAnimation>> combo = patch.getPrimaryItemCapability().getAutoAttackMotion(patch);
		//Basic attacks + finisher + dash + air attack
		if (combo == null || combo.size() < 4)
			return;

		PlayerData playerData = PlayerData.get(patch.getOriginal());
		int finisher = combo.size() - 3;
		int basicHits = Math.max(0, finisher + playerData.getNumberOfAbilitiesEquipped(ModAbilities.COMBO_PLUS) - playerData.getNumberOfAbilitiesEquipped(ModAbilities.NEGATIVE_COMBO));
		int totalHits = basicHits + 1 + playerData.getNumberOfAbilitiesEquipped(ModAbilities.FINISHING_PLUS);

		int hits = container.getDataManager().getDataValue(COMBO_HITS);
		int nextAttack = hits < basicHits ? hits % finisher : finisher;

		patch.getSkill(EpicFightSkills.COMBO_ATTACKS.get()).getDataManager().setData(EpicFightSkillDataKeys.COMBO_COUNTER, nextAttack);
		container.getDataManager().setData(COMBO_HITS, hits + 1 >= totalHits ? 0 : hits + 1);
	}
}
