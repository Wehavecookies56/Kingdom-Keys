package online.kingdomkeys.kingdomkeys.integration.epicfight.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.integration.epicfight.EpicFightUtils;
import online.kingdomkeys.kingdomkeys.integration.epicfight.enums.HandStyle;
import online.kingdomkeys.kingdomkeys.integration.epicfight.style.KKFightingStyles;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.CSSummonKeyblade;
import online.kingdomkeys.kingdomkeys.util.Utils.OrgMember;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.*;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.animation.Layer;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.main.EpicFightSharedConstants;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

import java.util.HashMap;
import java.util.Map;

public class KKAnimations {

    public static AnimationManager.AnimationAccessor<? extends StaticAnimation>
        SORA_IDLE, RIKU_IDLE, RIKU_WALK, RIKU_RUN, TERRA_IDLE, TERRA_WALK, TERRA_RUN, VENTUS_IDLE, VENTUS_WALK, VENTUS_RUN, AQUA_IDLE, AQUA_WALK, AQUA_RUN, KH2_ROXAS_IDLE, KH2_ROXAS_WALK, KH2_ROXAS_RUN, KH2_ROXAS_DUAL_IDLE, KH2_ROXAS_DUAL_WALK, KH2_ROXAS_DUAL_RUN, DAYS_ROXAS_DUAL_IDLE, DAYS_ROXAS_DUAL_WALK, VALOR_FORM_IDLE, WISDOM_FORM_IDLE, MASTER_FORM_IDLE, FINAL_FORM_IDLE, ANTI_FORM_IDLE, AXEL_IDLE, DEMYX_IDLE, LARXENE_IDLE,
            LEXAEUS_IDLE, LUXORD_IDLE, MARLUXIA_IDLE, ROXAS_IDLE, SAIX_IDLE, VEXEN_IDLE, XALDIN_IDLE, XEMNAS_IDLE, XIGBAR_IDLE, ZEXION_IDLE;
    public static AnimationManager.AnimationAccessor<? extends StaticAnimation>
        ROXAS_RUN, WISDOM_FORM_RUN, MASTER_FORM_WALK, MASTER_FORM_RUN, ANTI_FORM_WALK, ANTI_FORM_RUN, XEMNAS_WALK, XEMNAS_RUN, XEMNAS_FLY, XIGBAR_WALK, XALDIN_WALK,
            XALDIN_RUN, VEXEN_WALK, LEXAEUS_WALK, LEXAEUS_RUN, ZEXION_WALK, ZEXION_RUN,
            SAIX_WALK, SAIX_RUN, AXEL_RUN, DEMYX_WALK, DEMYX_RUN, LUXORD_WALK, LUXORD_RUN, MARLUXIA_WALK, MARLUXIA_RUN,
            LARXENE_WALK, LARXENE_RUN;

    public static AnimationManager.AnimationAccessor<ComboAttackAnimation>
            VALOR_AUTO1, VALOR_AUTO2, VALOR_AUTO3,
            WISDOM_COMBO1,
            MASTER_AUTO1,
            FINAL_AUTO1,
            ROXAS_AUTO1,
            SORA_AUTO1, SORA_AUTO2, SORA_AUTO3, SORA_FINISHER1, RIKU_AUTO1, RIKU_AUTO2, RIKU_AUTO3, TERRA_AUTO1, TERRA_AUTO2, TERRA_AUTO3, TERRA_FINISHER1, VENTUS_AUTO1, VENTUS_AUTO2, VENTUS_AUTO3, VENTUS_FINISHER1, AQUA_AUTO1, AQUA_AUTO2, AQUA_AUTO3, AQUA_FINISHER1, KH2_ROXAS_AUTO1, KH2_ROXAS_AUTO2, KH2_ROXAS_AUTO3, KH2_ROXAS_FINISHER1, KH2_ROXAS_DUAL_AUTO1, KH2_ROXAS_DUAL_AUTO2, KH2_ROXAS_DUAL_AUTO3, DAYS_ROXAS_DUAL_AUTO1, DAYS_ROXAS_DUAL_AUTO2, DAYS_ROXAS_DUAL_AUTO3,
            KK_SHIELD_AUTO1, KK_SHIELD_AUTO2, KK_SHIELD_AUTO3,
            AXEL_AUTO1;

    public static AnimationManager.AnimationAccessor<ActionAnimation>
            INDIRECT_CAST, PROJECTILE_CAST,
            DRIVE_SUMMON, SORA_SUMMON, XEMNAS_SUMMON, XIGBAR_SUMMON, XALDIN_SUMMON, VEXEN_SUMMON, LEXAEUS_SUMMON,
                ZEXION_SUMMON, SAIX_SUMMON, AXEL_SUMMON, DEMYX_SUMMON, LUXORD_SUMMON, MARLUXIA_SUMMON, LARXENE_SUMMON;

    public static AnimationManager.AnimationAccessor<AttackAnimation>
            WISDOM_FINISHER;

    public static Map<OrgMember, AnimationManager.AnimationAccessor<?>> orgMap = new HashMap<>();

    public static Map<ResourceLocation, AnimationManager.AnimationAccessor<?>> singleKeybladeMap = new HashMap<>();
    public static Map<ResourceLocation, AnimationManager.AnimationAccessor<?>> dualKeybladeMap = new HashMap<>();

    public static AnimationManager.AnimationAccessor<?> summonFor(ResourceLocation style, HandStyle hand) {
        AnimationManager.AnimationAccessor<?> animation = (hand == HandStyle.DUAL ? dualKeybladeMap : singleKeybladeMap).get(style);
        return animation == null ? SORA_SUMMON : animation;
    }

    private KKAnimations() {

    }

    public static void register(AnimationManager.AnimationRegistryEvent event) {
        event.newBuilder(KingdomKeys.MODID, KKAnimations::build);
    }

    public static void initSummonMap() {
        orgMap.put(OrgMember.AXEL, KKAnimations.AXEL_SUMMON);
        orgMap.put(OrgMember.DEMYX, KKAnimations.DEMYX_SUMMON);
        orgMap.put(OrgMember.LARXENE, KKAnimations.LARXENE_SUMMON);
        orgMap.put(OrgMember.LEXAEUS, KKAnimations.LEXAEUS_SUMMON);
        orgMap.put(OrgMember.ROXAS, KKAnimations.SORA_SUMMON);
        orgMap.put(OrgMember.SAIX, KKAnimations.SAIX_SUMMON);
        orgMap.put(OrgMember.XALDIN, KKAnimations.XALDIN_SUMMON);
        orgMap.put(OrgMember.XEMNAS, KKAnimations.XEMNAS_SUMMON);
        orgMap.put(OrgMember.XIGBAR, KKAnimations.XIGBAR_SUMMON);
        orgMap.put(OrgMember.LUXORD, KKAnimations.LUXORD_SUMMON);
        orgMap.put(OrgMember.ZEXION, KKAnimations.ZEXION_SUMMON);
        orgMap.put(OrgMember.VEXEN, KKAnimations.VEXEN_SUMMON);
        orgMap.put(OrgMember.MARLUXIA, KKAnimations.MARLUXIA_SUMMON);

        singleKeybladeMap.put(KKFightingStyles.SORA, KKAnimations.SORA_SUMMON);
        singleKeybladeMap.put(KKFightingStyles.AQUA, KKAnimations.SORA_SUMMON);
        singleKeybladeMap.put(KKFightingStyles.ROXAS, KKAnimations.SORA_SUMMON);
        singleKeybladeMap.put(KKFightingStyles.RIKU, KKAnimations.SORA_SUMMON);
        singleKeybladeMap.put(KKFightingStyles.TERRA, KKAnimations.SORA_SUMMON);
        singleKeybladeMap.put(KKFightingStyles.VENTUS, KKAnimations.SORA_SUMMON);


        dualKeybladeMap.put(KKFightingStyles.KH2_ROXAS_DUAL, KKAnimations.SORA_SUMMON);
        dualKeybladeMap.put(KKFightingStyles.DAYS_ROXAS_DUAL, KKAnimations.SORA_SUMMON);

    }

    public static void initSpellFireMap() {

    }


    private static void build(AnimationManager.AnimationBuilder builder) {
        AttackAnimation.JointColliderPair[] dualKeyblade = new AttackAnimation.JointColliderPair[]{AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolR, KKCollider.KEYBLADE), AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolL, KKCollider.KEYBLADE)};
        DRIVE_SUMMON = builder.nextAccessor("biped/living/forms/drive_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.7F)
                .addEvents(AnimationEvent.InTimeEvent.create(.1f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide) {
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade(PlayerData.get((Player) ep.getOriginal()).getActiveDriveForm()));
                        }
                    }
                }, AnimationEvent.Side.BOTH)));

        VALOR_FORM_IDLE = builder.nextAccessor("biped/living/forms/valor_form/valor_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        VALOR_AUTO1 = builder.nextAccessor("biped/combat/forms/valor_form/valor_auto1", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.25F, 0.25F, 0.35F, 0.75F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.7F));
        VALOR_AUTO2 = builder.nextAccessor("biped/combat/forms/valor_form/valor_auto2", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.25F, 0.25F, 0.35F, 0.75F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.7F));
        VALOR_AUTO3 = builder.nextAccessor("biped/combat/forms/valor_form/valor_auto3", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.25F, 0.25F, 0.35F, 0.75F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.7F));

        WISDOM_FORM_IDLE = builder.nextAccessor("biped/living/forms/wisdom_form/wisdom_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.7F));
        WISDOM_FORM_RUN = builder.nextAccessor("biped/living/forms/wisdom_form/wisdom_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        WISDOM_COMBO1 = builder.nextAccessor("biped/combat/forms/wisdom_form/wisdom_shoot", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.16F, 0.5F, KKCollider.NO, Armatures.BIPED.get().rootJoint, animationAccessor, Armatures.BIPED) {
            @Override
            public boolean shouldPlayerMove(LocalPlayerPatch playerpatch) {
                return true;
            }

            @Override
            public void end(LivingEntityPatch<?> entitypatch, AssetAccessor<? extends DynamicAnimation> nextAnimation, boolean isEnd) {
                super.end(entitypatch, nextAnimation, isEnd);

                if (!isEnd && !nextAnimation.get().isMainFrameAnimation() && entitypatch.isLogicalClient()) {
                    float playbackSpeed = EpicFightSharedConstants.A_TICK * this.getPlaySpeed(entitypatch, nextAnimation.get());
                    entitypatch.getClientAnimator().baseLayer.copyLayerTo(entitypatch.getClientAnimator().baseLayer.getLayer(Layer.Priority.HIGHEST), playbackSpeed);
                }
            }

            @Override
            protected net.minecraft.world.phys.Vec3 getCoordVector(LivingEntityPatch entitypatch, AssetAccessor assetAccessor) {
                return net.minecraft.world.phys.Vec3.ZERO;
            }

            @Override
            protected void bindPhaseState(AttackAnimation.Phase phase) {
                super.bindPhaseState(phase);
                this.stateSpectrumBlueprint.removeState(EntityState.MOVEMENT_LOCKED);
            }
        }.addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, false)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.0F)
                .addEvents(AnimationEvent.InTimeEvent.create(.1f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.2f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.3f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH)).addState(EntityState.MOVEMENT_LOCKED, false));
        WISDOM_FINISHER = builder.nextAccessor("biped/combat/forms/wisdom_form/wisdom_finisher", animationAccessor -> new AttackAnimation(0.1F, 0.00F, 0.1f, 0.16F, 1.5F, KKCollider.NO, Armatures.BIPED.get().rootJoint, animationAccessor, Armatures.BIPED) {

            @Override
            public boolean shouldPlayerMove(LocalPlayerPatch playerpatch) {
                return true;
            }

            @Override
            public void end(LivingEntityPatch<?> entitypatch, AssetAccessor<? extends DynamicAnimation> nextAnimation, boolean isEnd) {
                super.end(entitypatch, nextAnimation, isEnd);

                if (!isEnd && !nextAnimation.get().isMainFrameAnimation() && entitypatch.isLogicalClient()) {
                    float playbackSpeed = EpicFightSharedConstants.A_TICK * this.getPlaySpeed(entitypatch, nextAnimation.get());
                    entitypatch.getClientAnimator().baseLayer.copyLayerTo(entitypatch.getClientAnimator().baseLayer.getLayer(Layer.Priority.HIGHEST), playbackSpeed);
                }
            }
        }.addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, false)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.0F).addEvents(
                        AnimationEvent.InTimeEvent.create(.1f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.2f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.3f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.4f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.55f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.7f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.75f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH),
                        AnimationEvent.InTimeEvent.create(.8f, (ep, animation, arr) -> WisdomProjectile.shoot(ep, Armatures.BIPED.get().toolR), AnimationEvent.Side.BOTH)).addState(EntityState.MOVEMENT_LOCKED, false));

        MASTER_FORM_IDLE = builder.nextAccessor("biped/living/forms/master_form/master_form_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        MASTER_FORM_WALK = builder.nextAccessor("biped/living/forms/master_form/master_form_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.4F));
        MASTER_FORM_RUN = builder.nextAccessor("biped/living/forms/master_form/master_form_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.5F));


        ANTI_FORM_IDLE = builder.nextAccessor("biped/living/forms/anti_form/anti_form_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) ->  1.25F));
        ANTI_FORM_WALK = builder.nextAccessor("biped/living/forms/anti_form/anti_form_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) ->  4.3F));
        ANTI_FORM_RUN = builder.nextAccessor("biped/living/forms/anti_form/anti_form_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) ->  2F));

        FINAL_FORM_IDLE = builder.nextAccessor("biped/living/forms/final_form/final_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .8f));
        FINAL_AUTO1 = builder.nextAccessor("biped/combat/forms/final_form/final_auto1", animationAccessor -> new ComboAttackAnimation(0.01F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.25F, 0.25F, 0.35F, 0.75F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .8f));

        ROXAS_AUTO1 = builder.nextAccessor("biped/combat/roxas_auto_1", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.16F, 0.7F, null, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED));
        ROXAS_IDLE = builder.nextAccessor("biped/living/organization/roxas/roxas_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        ROXAS_RUN = builder.nextAccessor("biped/living/organization/roxas/roxas_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));


        SORA_IDLE = builder.nextAccessor("biped/living/single_keyblade/sora/sora_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        RIKU_IDLE = builder.nextAccessor("biped/living/single_keyblade/riku/riku_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        RIKU_WALK = builder.nextAccessor("biped/living/single_keyblade/riku/riku_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 4f));
        RIKU_RUN = builder.nextAccessor("biped/living/single_keyblade/riku/riku_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 3f));
        TERRA_IDLE = builder.nextAccessor("biped/living/single_keyblade/terra/terra_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        TERRA_WALK = builder.nextAccessor("biped/living/single_keyblade/terra/terra_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.6f));
        TERRA_RUN = builder.nextAccessor("biped/living/single_keyblade/terra/terra_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        VENTUS_IDLE = builder.nextAccessor("biped/living/single_keyblade/ventus/ventus_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        VENTUS_WALK = builder.nextAccessor("biped/living/single_keyblade/ventus/ventus_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.4f));
        VENTUS_RUN = builder.nextAccessor("biped/living/single_keyblade/ventus/ventus_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        KH2_ROXAS_IDLE = builder.nextAccessor("biped/living/single_keyblade/roxas/roxas_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        KH2_ROXAS_WALK = builder.nextAccessor("biped/living/single_keyblade/roxas/roxas_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.4f));
        KH2_ROXAS_RUN = builder.nextAccessor("biped/living/single_keyblade/roxas/roxas_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        KH2_ROXAS_DUAL_IDLE = builder.nextAccessor("biped/living/dual_keyblade/kh2_roxas/idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        KH2_ROXAS_DUAL_WALK = builder.nextAccessor("biped/living/dual_keyblade/kh2_roxas/walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.25f));
        KH2_ROXAS_DUAL_RUN = builder.nextAccessor("biped/living/dual_keyblade/kh2_roxas/run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        DAYS_ROXAS_DUAL_IDLE = builder.nextAccessor("biped/living/dual_keyblade/days_roxas/idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1f));
        DAYS_ROXAS_DUAL_WALK = builder.nextAccessor("biped/living/dual_keyblade/days_roxas/walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 4f));
        AQUA_IDLE = builder.nextAccessor("biped/living/single_keyblade/aqua/aqua_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        AQUA_WALK = builder.nextAccessor("biped/living/single_keyblade/aqua/aqua_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.25f));
        AQUA_RUN = builder.nextAccessor("biped/living/single_keyblade/aqua/aqua_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        SORA_SUMMON = builder.nextAccessor("biped/living/single_keyblade/sora/sora_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));

        SORA_AUTO1 = builder.nextAccessor("biped/combat/sora_auto1", animationAccessor -> new ComboAttackAnimation(-0.85F, 0.05F, 0.39F, 0.4F, KKCollider.KEYBLADE, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.9f));
        SORA_AUTO2 = builder.nextAccessor("biped/combat/sora_auto2", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.39F, 0.4F, KKCollider.KEYBLADE, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));
        SORA_AUTO3 = builder.nextAccessor("biped/combat/sora_auto3", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.5F, 0.6F, KKCollider.KEYBLADE, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));
        SORA_FINISHER1 = builder.nextAccessor("biped/combat/sora_finisher1", animationAccessor -> new ComboAttackAnimation(-0.85F, 0.05F, 0.59F, 0.6F, KKCollider.KEYBLADE, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        INDIRECT_CAST = builder.nextAccessor("biped/combat/indirect_cast", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 3f));
        PROJECTILE_CAST = builder.nextAccessor("biped/combat/projectile_cast", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 2.8f));

        RIKU_AUTO1 = builder.nextAccessor("biped/combat/riku_attack1", animationAccessor -> new ComboAttackAnimation(-0.85F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.85F, 0.85F, 1.50F, 1.52F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 2.6f));

        RIKU_AUTO2 = builder.nextAccessor("biped/combat/riku_attack2", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.25F, 0.25F, 0.55F, 0.60F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 2.6f));

        RIKU_AUTO3 = builder.nextAccessor("biped/combat/riku_attack3", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.28F, 0.28F, 1.15F, 1.20F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 2.6f));

        TERRA_AUTO1 = builder.nextAccessor("biped/combat/terra_attack1", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.30F, 0.30F, 0.43F, 0.60F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        TERRA_AUTO2 = builder.nextAccessor("biped/combat/terra_attack2", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.40F, 0.40F, 0.58F, 0.75F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .8f));

        TERRA_AUTO3 = builder.nextAccessor("biped/combat/terra_attack3", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.40F, 0.40F, 0.83F, 0.95F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .65f));

        TERRA_FINISHER1 = builder.nextAccessor("biped/combat/terra_finisher1", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.70F, 0.70F, 0.87F, 1.05F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .65f));

        VENTUS_AUTO1 = builder.nextAccessor("biped/combat/ventus_attack1", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.20F, 0.20F, 0.37F, 0.50F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        VENTUS_AUTO2 = builder.nextAccessor("biped/combat/ventus_attack2", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.33F, 0.33F, 0.53F, 0.65F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        VENTUS_AUTO3 = builder.nextAccessor("biped/combat/ventus_attack3", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.37F, 0.37F, 0.53F, 0.68F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        VENTUS_FINISHER1 = builder.nextAccessor("biped/combat/ventus_finisher1", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.40F, 0.40F, 0.55F, 0.75F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .8f));

        AQUA_AUTO1 = builder.nextAccessor("biped/combat/aqua_attack1", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.20F, 0.20F, 0.37F, 0.50F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        AQUA_AUTO2 = builder.nextAccessor("biped/combat/aqua_attack2", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.25F, 0.25F, 0.50F, 0.68F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        AQUA_AUTO3 = builder.nextAccessor("biped/combat/aqua_attack3", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.22F, 0.22F, 0.37F, 0.50F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        AQUA_FINISHER1 = builder.nextAccessor("biped/combat/aqua_finisher1", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.13F, 0.13F, 0.35F, 0.55F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .8f));

        KH2_ROXAS_AUTO1 = builder.nextAccessor("biped/combat/roxas_attack1", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.27F, 0.27F, 0.40F, 0.52F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        KH2_ROXAS_AUTO2 = builder.nextAccessor("biped/combat/roxas_attack2", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.10F, 0.10F, 0.27F, 0.33F, 0.33F, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE),
                new AttackAnimation.Phase(0.33F, 0.37F, 0.37F, 0.57F, 0.70F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        KH2_ROXAS_AUTO3 = builder.nextAccessor("biped/combat/roxas_attack3", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.33F, 0.33F, 0.55F, 0.80F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .9f));

        KH2_ROXAS_FINISHER1 = builder.nextAccessor("biped/combat/roxas_finisher1", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.17F, 0.17F, 0.30F, 0.36F, 0.36F, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE),
                new AttackAnimation.Phase(0.36F, 0.40F, 0.40F, 0.58F, 0.80F, Float.MAX_VALUE, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .8f));

        KH2_ROXAS_DUAL_AUTO1 = builder.nextAccessor("biped/living/dual_keyblade/kh2_roxas/attack1", animationAccessor -> new ComboAttackAnimation(0.05F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.17F, 0.17F, 0.32F, 0.45F, 0.45F, false, InteractionHand.MAIN_HAND, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE),
                new AttackAnimation.Phase(0.45F, 0.50F, 0.50F, 0.67F, 0.80F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1f));

        KH2_ROXAS_DUAL_AUTO2 = builder.nextAccessor("biped/living/dual_keyblade/kh2_roxas/attack2", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.23F, 0.23F, 0.45F, 0.57F, 0.57F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(0.57F, 0.60F, 0.60F, 0.73F, 0.90F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, Armatures.BIPED.get().toolL, KKCollider.KEYBLADE))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1f));

        KH2_ROXAS_DUAL_AUTO3 = builder.nextAccessor("biped/living/dual_keyblade/kh2_roxas/attack3", animationAccessor -> new ComboAttackAnimation(0.16F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.00F, 0.27F, 0.27F, 0.40F, 0.43F, 0.43F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(0.43F, 0.45F, 0.45F, 0.57F, 0.70F, 0.70F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(0.70F, 0.73F, 0.73F, 0.87F, 0.90F, 0.90F, false, InteractionHand.MAIN_HAND, Armatures.BIPED.get().toolR, KKCollider.KEYBLADE),
                new AttackAnimation.Phase(0.90F, 0.93F, 0.93F, 1.08F, 1.28F, 1.28F, false, InteractionHand.MAIN_HAND, Armatures.BIPED.get().toolL, KKCollider.KEYBLADE),
                new AttackAnimation.Phase(1.28F, 1.33F, 1.33F, 1.47F, 1.70F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1f));

        DAYS_ROXAS_DUAL_AUTO1 = builder.nextAccessor("biped/living/dual_keyblade/days_roxas/attack1", animationAccessor -> new ComboAttackAnimation(-0.85F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 1.25F, 1.25F, 1.65F, 1.95F, 1.95F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(1.95F, 2.05F, 2.05F, 2.25F, 2.41F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.8f));

        DAYS_ROXAS_DUAL_AUTO2 = builder.nextAccessor("biped/living/dual_keyblade/days_roxas/attack2", animationAccessor -> new ComboAttackAnimation(-0.85F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 0.05F, 0.05F, 0.45F, 1.05F, 1.05F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(1.05F, 1.10F, 1.10F, 1.35F, 1.50F, 1.50F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(1.50F, 1.52F, 1.52F, 2.25F, 2.65F, 2.65F, false, InteractionHand.MAIN_HAND, dualKeyblade),
                new AttackAnimation.Phase(2.65F, 2.70F, 2.70F, 3.30F, 4.00F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.8f));

        DAYS_ROXAS_DUAL_AUTO3 = builder.nextAccessor("biped/living/dual_keyblade/days_roxas/attack3", animationAccessor -> new ComboAttackAnimation(-0.85F, animationAccessor, Armatures.BIPED,
                new AttackAnimation.Phase(0.0F, 1.45F, 1.45F, 2.50F, 3.00F, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, dualKeyblade))
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.8f));

        KK_SHIELD_AUTO1 = builder.nextAccessor("biped/combat/kk_shield_auto_1", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.16F, 0.7F, null, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED));
        KK_SHIELD_AUTO2 = builder.nextAccessor("biped/combat/kk_shield_auto_2", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.16F, 0.7F, null, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED));
        KK_SHIELD_AUTO3 = builder.nextAccessor("biped/combat/kk_shield_auto_3", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.16F, 0.7F, null, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED));

        AXEL_AUTO1 = builder.nextAccessor("biped/combat/chakram_auto_1", animationAccessor -> new ComboAttackAnimation(0.16F, 0.05F, 0.16F, 0.7F, null, Armatures.BIPED.get().toolR, animationAccessor, Armatures.BIPED));
        AXEL_IDLE = builder.nextAccessor("biped/living/organization/axel/axel_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        AXEL_RUN = builder.nextAccessor("biped/living/organization/axel/axel_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        XIGBAR_WALK = builder.nextAccessor("biped/living/organization/xigbar/xigbar_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        XIGBAR_IDLE = builder.nextAccessor("biped/living/organization/xigbar/xigbar_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));

        SAIX_IDLE = builder.nextAccessor("biped/living/organization/saix/saix_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        SAIX_WALK = builder.nextAccessor("biped/living/organization/saix/saix_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        SAIX_RUN = builder.nextAccessor("biped/living/organization/saix/saix_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        XEMNAS_IDLE = builder.nextAccessor("biped/living/organization/xemnas/xemnas_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        XEMNAS_WALK = builder.nextAccessor("biped/living/organization/xemnas/xemnas_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        XEMNAS_RUN = builder.nextAccessor("biped/living/organization/xemnas/xemnas_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        XEMNAS_FLY = builder.nextAccessor("biped/living/organization/xemnas/xemnas_fly", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        XALDIN_IDLE = builder.nextAccessor("biped/living/organization/xaldin/xaldin_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        XALDIN_WALK = builder.nextAccessor("biped/living/organization/xaldin/xaldin_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        XALDIN_RUN = builder.nextAccessor("biped/living/organization/xaldin/xaldin_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        DEMYX_IDLE = builder.nextAccessor("biped/living/organization/demyx/demyx_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        DEMYX_WALK = builder.nextAccessor("biped/living/organization/demyx/demyx_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        VEXEN_IDLE = builder.nextAccessor("biped/living/organization/vexen/vexen_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        VEXEN_WALK = builder.nextAccessor("biped/living/organization/vexen/vexen_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        LEXAEUS_IDLE = builder.nextAccessor("biped/living/organization/lexaeus/lexaeus_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        LEXAEUS_WALK = builder.nextAccessor("biped/living/organization/lexaeus/lexaeus_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        LEXAEUS_RUN = builder.nextAccessor("biped/living/organization/lexaeus/lexaeus_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        ZEXION_IDLE = builder.nextAccessor("biped/living/organization/zexion/zexion_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        ZEXION_WALK = builder.nextAccessor("biped/living/organization/zexion/zexion_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        ZEXION_RUN = builder.nextAccessor("biped/living/organization/zexion/zexion_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        LUXORD_IDLE = builder.nextAccessor("biped/living/organization/luxord/luxord_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        LUXORD_WALK = builder.nextAccessor("biped/living/organization/luxord/luxord_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        LUXORD_RUN = builder.nextAccessor("biped/living/organization/luxord/luxord_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        MARLUXIA_IDLE = builder.nextAccessor("biped/living/organization/marluxia/marluxia_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        MARLUXIA_WALK = builder.nextAccessor("biped/living/organization/marluxia/marluxia_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        MARLUXIA_RUN = builder.nextAccessor("biped/living/organization/marluxia/marluxia_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        LARXENE_IDLE = builder.nextAccessor("biped/living/organization/larxene/larxene_idle", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> .6f));
        LARXENE_WALK = builder.nextAccessor("biped/living/organization/larxene/larxene_walk", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));
        LARXENE_RUN = builder.nextAccessor("biped/living/organization/larxene/larxene_run", animationAccessor -> new StaticAnimation(true, animationAccessor, Armatures.BIPED));

        XEMNAS_SUMMON = builder.nextAccessor("biped/living/organization/xemnas/xemnas_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        XIGBAR_SUMMON = builder.nextAccessor("biped/living/organization/xigbar/xigbar_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        XALDIN_SUMMON = builder.nextAccessor("biped/living/organization/xaldin/xaldin_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        VEXEN_SUMMON = builder.nextAccessor("biped/living/organization/vexen/vexen_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        LEXAEUS_SUMMON = builder.nextAccessor("biped/living/organization/lexaeus/lexaeus_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        ZEXION_SUMMON = builder.nextAccessor("biped/living/organization/zexion/zexion_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        SAIX_SUMMON = builder.nextAccessor("biped/living/organization/saix/saix_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        AXEL_SUMMON = builder.nextAccessor("biped/living/organization/axel/axel_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        DEMYX_SUMMON = builder.nextAccessor("biped/living/organization/demyx/demyx_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        LUXORD_SUMMON = builder.nextAccessor("biped/living/organization/luxord/luxord_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        MARLUXIA_SUMMON = builder.nextAccessor("biped/living/organization/marluxia/marluxia_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        LARXENE_SUMMON = builder.nextAccessor("biped/living/organization/larxene/larxene_summon", animationAccessor -> new ActionAnimation(0.05F, animationAccessor, Armatures.BIPED)
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
                .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 0.8F)
                .addEvents(AnimationEvent.InTimeEvent.create(.15f, (ep, animation, arr) -> {
                    if (ep.getOriginal().level().isClientSide)
                        if (EpicFightUtils.isPlayerSummoning(ep)) {
                            PacketHandler.sendToServer(new CSSummonKeyblade());
                        }
                }, AnimationEvent.Side.BOTH)));
        initSummonMap();
    }
}
