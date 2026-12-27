package online.kingdomkeys.kingdomkeys.config;

import com.google.common.collect.Lists;
import net.neoforged.neoforge.common.ModConfigSpec;
import online.kingdomkeys.kingdomkeys.KingdomKeys;

import java.util.List;

public class ServerConfig {

    public ModConfigSpec.IntValue gummiHangarBuildCost, gummiHangarBuildDelay, gummiHangarBaseCost, gummiHangarLevelCost, finalMixVariantChance, partyRangeLimit, partyMembersLimit, shotlockMaxDist, wayfinderCD, wayfinderCDCall, struggleArenaRange, heartlessLightDistance, lockOnReach, heartlessStatLoss, nobodyLostMinutes, gummiFuelDoublingWeight;

    public ModConfigSpec.ConfigValue<List<? extends Integer>> statsMultiplier, gummiHangarUpgradePrices;

    public ModConfigSpec.EnumValue<ModConfigs.GummiShipLoss> gummiShipLoss;

    public ModConfigSpec.DoubleValue xpMultiplier, xpCurveFactor, magicXPMultiplier, heartMultiplier, partyXPShare, perMagicCooldownMultiplier;
    public ModConfigSpec.BooleanValue requireSynthTier, requireSynthTierShop, requireMeldingTier, projectorHasShop, savepointGlobal, getExpFromShop, orgJoinByRobes, allowBoosts, allowPartyKO, wayfinderParty, hostileMobsLevel, dragonLevel, gummiShipFuelSystem, gummiEnemies, gummiCrashDamage, gummiWeaponsFireTogether, gummiDirectionalEngines, gummiHangarAutoBuild, softLockOnMode, allowCastMagicIfTooExpensive, allowAllOrgLimits, perMagicCooldown, shotlockMinigames, staffCrownsUpdate, storyProgress, heartlessChaseLight;

    ServerConfig(final ModConfigSpec.Builder builder) {
        builder.push("general");

        softLockOnMode = builder
                .comment("Soft lock on allows some camera movement while locked on")
                .translation(KingdomKeys.MODID + ".config.soft_lock_on_mode")
                .define("softLockOnMode", true);

        lockOnReach = builder
                .comment("Range in blocks where a target can be locked on")
                .translation(KingdomKeys.MODID + ".config.lock_on_reach")
                .defineInRange("lockOnReach", 35, 4, 128);

        struggleArenaRange = builder
                .comment("How far from its board a struggle's arena corners and spectator spot may be set, in blocks")
                .translation(KingdomKeys.MODID + ".config.struggle_arena_range")
                .defineInRange("struggleArenaRange", 32, 1, 512);

        staffCrownsUpdate = builder
                .comment("Set whether the server checks GitHub for the list of people who get a staff crown. Turning this off falls back to the copy shipped with the mod, which only changes when the mod is updated")
                .translation(KingdomKeys.MODID + ".config.staff_crowns_update")
                .define("staffCrownsUpdate", true);

        finalMixVariantChance = builder
                .comment("Percentage chance for a spawning Heartless to use its Final Mix palette variant")
                .translation(KingdomKeys.MODID + ".config.final_mix_variant_chance")
                .defineInRange("finalMixVariantChance", 10, 0, 100);

        partyRangeLimit = builder
                .comment("Party range limit")
                .translation(KingdomKeys.MODID + ".config.party_range_limit")
                .defineInRange("partyRangeLimit", 50, 1, 150);
        
        partyMembersLimit = builder
                .comment("Party members limit")
                .translation(KingdomKeys.MODID + ".config.party_members_limit")
                .defineInRange("partyMembersLimit", 5, 1, 20);
               
        requireSynthTier = builder
                .comment("If true players will only be able to synthesise items from their tier or lower, if false they can synthesise all of them regardless of their tier")
                .translation(KingdomKeys.MODID + ".config.require_synth_tier")
                .define("requireSynthTier", false);

        requireSynthTierShop = builder
                .comment("If true players will only be able to buy items from their tier or lower, if false they can buy all of them regardless of their tier")
                .translation(KingdomKeys.MODID + ".config.require_synth_tier_shop")
                .define("requireSynthTierShop", true);

        requireMeldingTier = builder
                .comment("If true players will only be able to meld commands from their tier or lower, if false they can meld all of them regardless of their tier")
                .translation(KingdomKeys.MODID + ".config.require_melding_tier")
                .define("requireMeldingTier", true);
        
        projectorHasShop = builder
                .comment("If true moogle projectors will have the default shop available, if false only the moogles will")
                .translation(KingdomKeys.MODID + ".config.projector_has_shop")
                .define("projectorHasShop", false);

        savepointGlobal = builder
                .comment("If true savepoints will allow any player to mark it as global, if false only creative players will")
                .translation(KingdomKeys.MODID + ".config.savepoint_global")
                .define("savepointGlobal", false);
        
        getExpFromShop = builder
                .comment("If true both synthesis and moogle shop will give EXP for recipes, if false only synthesis")
                .translation(KingdomKeys.MODID + ".config.get_exp_from_shop")
                .define("getExpFromShop", false);
        
        orgJoinByRobes = builder
                .comment("If true wearing the full Organization robes is enough to join it. If false players have to become a Nobody first: wearing the robes, kill their Nobody, and use the Memory drop. Robes are always enough when playerSpawnHeartless is off, as no Nobody would ever show up")
                .translation(KingdomKeys.MODID + ".config.org_join_by_robes")
                .define("orgJoinByRobes", false);
        
        allowBoosts = builder
                .comment("If true then boosts like Power Boost, Magic Boost and Defense Boost will be enabled, if false they won't add stats")
                .translation(KingdomKeys.MODID + ".config.allow_boosts")
                .define("allowBoosts", true);
        
        allowPartyKO = builder
                .comment("If true then when a player in a party (with more party members online) dies, they will be put in a KO state allowing to cast cure or potions to be revived")
                .comment("IMPORTANT! If supplementaries is installed we recommend to change in supplementaries-client.toml \"send_chat_on_death = true\" to false, since by default it sends a - at the end and might cause issues.")
                .translation(KingdomKeys.MODID + ".config.allow_party_ko")
                .define("allowPartyKO", true);

        wayfinderCD = builder
                .comment("Cooldown (in seconds) for the Wayfinder after a successful teleport")
                .translation(KingdomKeys.MODID + ".config.wayfinder_cd")
                .defineInRange("wayfinderCD", 300,1,10000);

        wayfinderCDCall = builder
                .comment("Cooldown (in seconds) for the Wayfinder after a call")
                .translation(KingdomKeys.MODID + ".config.wayfinder_cd_call")
                .defineInRange("wayfinderCDCall", 30,1,10000);

        wayfinderParty = builder
                .comment("If true then players will only be able to use the Wayfinder with other party members, if false with anyone")
                .translation(KingdomKeys.MODID + ".config.wayfinder_party")
                .define("wayfinderParty", true);
        
        hostileMobsLevel = builder
                .comment("If true other hostile mobs will level up alongside the player level the same way heartless do")
                .translation(KingdomKeys.MODID + ".config.hostile_mobs_level")
                .define("hostileMobsLevel", true);

        dragonLevel = builder
                .comment("If true the Enderdragon will level up too")
                .translation(KingdomKeys.MODID + ".config.dragon_level")
                .define("dragonLevel", true);

        shotlockMaxDist = builder
                .comment("Shotlock max distance for locking")
                .translation(KingdomKeys.MODID + ".config.shotlock_max_dist")
                .defineInRange("shotlockMaxDist", 200, 1, 1000);

        allowCastMagicIfTooExpensive = builder
                .comment("If true it will allow you to cast a magic which is too expensive even if you don't have the req. Max MP (eg. Stop at level 4)")
                .translation(KingdomKeys.MODID + ".config.allow_magic_too_expensive")
                .define("allowCastMagicIfTooExpensive", true);

        perMagicCooldown = builder
                .comment("If true each magic has its own cooldown, so casting one does not lock the rest (Birth by Sleep style). If false a single shared cooldown blocks every magic")
                .translation(KingdomKeys.MODID + ".config.per_magic_cooldown")
                .define("perMagicCooldown", false);

        perMagicCooldownMultiplier = builder
                .comment("Multiplies magic cooldowns while perMagicCooldown is on")
                .translation(KingdomKeys.MODID + ".config.per_magic_cooldown_multiplier")
                .defineInRange("perMagicCooldownMultiplier", 4D, 0.1D, 100D);

        shotlockMinigames = builder
                .comment("If true, landing a full Shotlock with a level 2+ Shotlock item starts a follow-up minigame (mash, timing ring or WASD prompts)")
                .translation(KingdomKeys.MODID + ".config.shotlock_minigames")
                .define("shotlockMinigames", true);

        allowAllOrgLimits = builder
                .comment("If true it will allow any Organization XIII member to use any limit, if false only the associated member ones")
                .translation(KingdomKeys.MODID + ".config.allow_all_org_limits")
                .define("allowAllOrgLimits", false);

        storyProgress = builder
                .comment("If true, the story moves on by itself, like the master showing up one morning")
                .translation(KingdomKeys.MODID + ".config.story_progress")
                .define("storyProgress", true);

        heartlessChaseLight = builder
                .comment("If true a player turned Heartless has to chase their light to become human again. If false they have to be struck down by a Keyblade while apprentices come hunting them, and dying any other way brings them back as a Shadow")
                .translation(KingdomKeys.MODID + ".config.heartless_chase_light")
                .define("heartlessChaseLight", false);

        heartlessLightDistance = builder
                .comment("Roughly how many blocks away the light a player turned Heartless has to reach drifts off to wait for them")
                .translation(KingdomKeys.MODID + ".config.heartless_light_distance")
                .defineInRange("heartlessLightDistance", 128, 4, 1024);

        heartlessStatLoss = builder
                .comment("Percentage of Strength, Magic and Defense a player loses when turned into a Heartless, given back by the memory their Nobody drops")
                .translation(KingdomKeys.MODID + ".config.heartless_stat_loss")
                .defineInRange("heartlessStatLoss", 20, 0, 100);

        nobodyLostMinutes = builder
                .comment("Minutes a player's Nobody can go without being loaded anywhere before it is given up on, and the next Dusk that turns up near them takes its place")
                .translation(KingdomKeys.MODID + ".config.nobody_lost_minutes")
                .defineInRange("nobodyLostMinutes", 10, 1, 1440);

        builder.pop();

        builder.push("gummi");
        gummiShipFuelSystem = builder
                .comment("Set whether to enable Gummi Ships fuel system")
                .translation(KingdomKeys.MODID + ".config.gummi_fuel_system")
                .define("gummiShipFuelSystem", true);

        gummiFuelDoublingWeight = builder
                .comment("Weight at which a Gummi Ship burns twice the fuel an empty one would, the lower it is the more heavy ships burn. 0 makes weight not matter")
                .translation(KingdomKeys.MODID + ".config.gummi_fuel_doubling_weight")
                .defineInRange("gummiFuelDoublingWeight", 100, 0, 100000);

        gummiEnemies = builder
                .comment("Set whether enemy ships attack Gummi Ships in the Ocean Between")
                .translation(KingdomKeys.MODID + ".config.gummi_enemies")
                .define("gummiEnemies", true);

        gummiShipLoss = builder
                .comment("What happens to a destroyed Gummi Ship. WRECK: its owner can call it back almost broken and without fuel. DROP: it breaks into its blocks. KEEP: its owner can call it back repaired and with its fuel")
                .translation(KingdomKeys.MODID + ".config.gummi_ship_loss")
                .defineEnum("gummiShipLoss", ModConfigs.GummiShipLoss.WRECK);

        gummiCrashDamage = builder
                .comment("Set whether crashing into meteorites in the Ocean Between damages a Gummi Ship")
                .translation(KingdomKeys.MODID + ".config.gummi_crash_damage")
                .define("gummiCrashDamage", true);

        gummiDirectionalEngines = builder
                .comment("Set whether Gummi Ships can only move the ways their engines push them: without an engine pushing up they can't raise, and so on. Turning needs none")
                .translation(KingdomKeys.MODID + ".config.gummi_directional_engines")
                .define("gummiDirectionalEngines", false);

        gummiWeaponsFireTogether = builder
                .comment("Set whether all the weapons of a Gummi Ship fire at once, each one again after its own cooldown (set in its gummi_stats file). If false they take turns, faster the more weapons there are up to one shot per tick")
                .translation(KingdomKeys.MODID + ".config.gummi_weapons_fire_together")
                .define("gummiWeaponsFireTogether", false);

        gummiHangarAutoBuild = builder
                .comment("Set whether a Gummi Hangar showing a blueprint builds it on its own, spending stored energy and taking the blocks from any container placed against it")
                .translation(KingdomKeys.MODID + ".config.gummi_hangar_auto_build")
                .define("gummiHangarAutoBuild", true);

        gummiHangarBuildCost = builder
                .comment("Energy a Gummi Hangar spends on each block it places on its own")
                .translation(KingdomKeys.MODID + ".config.gummi_hangar_build_cost")
                .defineInRange("gummiHangarBuildCost", 20, 0, 100000);

        gummiHangarBuildDelay = builder
                .comment("Ticks a Gummi Hangar waits between rounds of placing blocks on its own. Each round places one block per hangar level")
                .translation(KingdomKeys.MODID + ".config.gummi_hangar_build_delay")
                .defineInRange("gummiHangarBuildDelay", 20, 1, 1200);

        // 11 at most because the hangar block has levels 0 to 10
        gummiHangarUpgradePrices = builder
                .comment("Munny price of each Gummi Hangar level. The first one is the level it is placed with, so its price is not used. The amount of prices sets the highest level hangars can be upgraded to, and with it the size of the ships: 5 blocks for the first level and 2 more for each one after it, up to 11 levels (25 blocks). Hangars that are already over the limit keep their level")
                .translation(KingdomKeys.MODID + ".config.gummi_hangar_upgrade_prices")
                .defineList(List.of("gummiHangarUpgradePrices"), () -> List.of(0, 15000, 30000, 70000, 130000), () -> 200000, o -> o instanceof Integer price && price >= 0, ModConfigSpec.Range.of(1, 11));

        gummiHangarBaseCost = builder
                .comment("Base cost a gummi hangar has without any cost limit upgrade")
                .translation(KingdomKeys.MODID + ".config.gummi_hangar_base_cost")
                .defineInRange("gummiHangarBaseCost", 400, 1, 50000);
        gummiHangarLevelCost = builder
                .comment("Cost upgrade a gummi hangar gets per each cost limit upgrade")
                .translation(KingdomKeys.MODID + ".config.gummi_hangar_level_cost")
                .defineInRange("gummiHangarLevelCost", 300, 1, 50000);
        builder.pop();

        builder.push("leveling");

        xpMultiplier = builder
                .comment("XP Multiplier")
                .translation(KingdomKeys.MODID + ".config.xp_multiplier")
                .defineInRange("xpMultiplier", 1F, 0, 1000);

        xpCurveFactor = builder
                .comment("How steeply the XP needed to level up grows, higher values make high levels cheaper")
                .translation(KingdomKeys.MODID + ".config.xp_curve_factor")
                .defineInRange("xpCurveFactor", 7F, 1F, 1000F);

        magicXPMultiplier = builder
                .comment("Magic spells XP Multiplier")
                .translation(KingdomKeys.MODID + ".config.magic_xp_multiplier")
                .defineInRange("magicXPMultiplier", 0.4F, 0, 1000);

        heartMultiplier = builder
                .comment("Hearts Multiplier")
                .translation(KingdomKeys.MODID + ".config.heart_multiplier")
                .defineInRange("heartMultiplier", 1F, 0, 1000);
        
        partyXPShare = builder
        		.comment("XP Share in party (killer gets 100%, the rest of party members the % specified here)")
                .translation(KingdomKeys.MODID + ".config.party_xp_share")
                .defineInRange("partyXPShare", 0F, 0, 100);


        statsMultiplier = builder
                .comment("Strength, Magic and Defense multiplier in % for players")
                .translation(KingdomKeys.MODID + ".config.stats_multiplier")
                .defineList("statsMultiplier", Lists.newArrayList(100, 100, 100), () -> 100, o -> o instanceof Integer);

        builder.pop();
        
    }

}
