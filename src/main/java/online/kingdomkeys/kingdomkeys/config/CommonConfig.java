package online.kingdomkeys.kingdomkeys.config;

import com.google.common.collect.Lists;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.entity.SpawningMode;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.util.List;


/**
 * Config file for config options shared between the server and the client
 */
public class CommonConfig {
	public ModConfigSpec.EnumValue<SpawningMode> heartlessSpawningMode;
	public ModConfigSpec.ConfigValue<List<? extends String>> mobSpawnRate, startingRecipes, starterKeyblades;
	public ModConfigSpec.IntValue rodHeartlessLevelScale, rodHeartlessMaxLevel, driveHeal, recipeDropChance, biomeMemoryDropChance, gummiBlueprintDropChance, gummiBlocksDropPercent, hpDropProbability, mpDropProbability, munnyDropProbability, driveDropProbability, focusDropProbability, mobLevelStats, nobodyHealthPercent, nobodyStrengthPercent, coEntranceChunkX, coEntranceChunkZ;
	public ModConfigSpec.BooleanValue respawnROD, mobLevelingUp, bombExplodeWithFire, allowBlocksInHangarArea, keybladeOpenDoors, playerSpawnHeartless, bossDespawnIfNoTarget, needKeybladeForHeartless, hideOrgNames, generateCOEntrance;
	public ModConfigSpec.DoubleValue drivePointsMultiplier, focusPointsMultiplier, shotlockMult, critMult, fuelConsumeFactor;

    CommonConfig(final ModConfigSpec.Builder builder) {
		builder.push("general");

        bombExplodeWithFire = builder
                .comment("Allow Bomb heartless to explode when lit on fire")
                .translation(KingdomKeys.MODID + ".config.bomb_explode_with_fire")
                .define("bombExplodeWithfire", true);

        keybladeOpenDoors = builder
                .comment("Allow keyblades to open iron doors with right click")
                .translation(KingdomKeys.MODID + ".config.keyblade_open_doors")
                .define("keybladeOpenDoors", true);

        driveHeal = builder
                .comment("Health % restored when using a drive form")
                .translation(KingdomKeys.MODID + ".config.drive_heal")
                .defineInRange("driveHeal",50,0,100);

        critMult = builder
                .comment("Critical Damage Multiplier")
                .translation(KingdomKeys.MODID + ".config.crit_mult")
                .defineInRange("critMult",1.5,0,100);
        
        needKeybladeForHeartless = builder
        		.comment("Force the player to need a Keyblade, an Organization weapon or a weapon enchanted with Vanquish to hurt Heartless and Nobodies")
                .translation(KingdomKeys.MODID + ".config.need_keyblade_for_heartless")
                .define("needKeybladeForHeartless", true);

        hideOrgNames = builder
                .comment("When enabled players wearing the whole Organization XIII set will not show their playername on their head and in the Tab menu")
                .translation(KingdomKeys.MODID + ".config.hide_org_names")
                .define("hideOrgNames", true);

        generateCOEntrance = builder
                .comment("Generates the structure to enter Castle Oblivion")
                .translation(KingdomKeys.MODID + ".config.generate_co_entrance")
                .define("generateCOEntrance", true);

        coEntranceChunkX = builder
                .comment("Chunk X coord to generate Castle Oblivion entrance")
                .translation(KingdomKeys.MODID + ".config.co_entrance_chunk_x")
                .defineInRange("coEntranceChunkX", 13, 0, 1000);

        coEntranceChunkZ = builder
                .comment("Chunk Z coord to generate Castle Oblivion entrance")
                .translation(KingdomKeys.MODID + ".config.co_entrance_chunk_z")
                .defineInRange("coEntranceChunkZ", 7, 0, 1000);

        builder.pop();

        builder.push("gummi");

        allowBlocksInHangarArea = builder
                .comment("Allow the player to place a hangar in a zone where there are blocks already (probably a good idea to disable on servers)")
                .translation(KingdomKeys.MODID + ".config.allow_blocks_in_hangar_area")
                .define("allowBlocksInHangarArea", true);

        gummiBlocksDropPercent = builder
                .comment("Percentage of blocks dropped when the Gummi Ship gets destroyed")
                .translation(KingdomKeys.MODID + ".config.gummi_blocks_drop_percent")
                .defineInRange("gummiBlocksDropPercent",80,0,100);

        fuelConsumeFactor = builder
                .comment("Factor of fuel consumption, the higher the more it consumes")
                .translation(KingdomKeys.MODID + ".config.fuel_consume_Factor")
                .defineInRange("fuelConsumeFactor",0.1F,0,100);

        builder.pop();

        builder.push("drops");
        hpDropProbability = builder
                .comment("HP Drops Probability")
                .translation(KingdomKeys.MODID + ".config.hp_drop_probability")
                .defineInRange("hpDropProbability",80,0,100);

        mpDropProbability = builder
                .comment("MP Drops Probability")
                .translation(KingdomKeys.MODID + ".config.mp_drop_probability")
                .defineInRange("mpDropProbability",80,0,100);

        munnyDropProbability = builder
                .comment("Munny Drops Probability")
                .translation(KingdomKeys.MODID + ".config.munny_drop_probability")
                .defineInRange("munnyDropProbability",80,0,100);

        driveDropProbability = builder
                .comment("Drive Drops Probability")
                .translation(KingdomKeys.MODID + ".config.drive_drop_probability")
                .defineInRange("driveDropProbability",80,0,100);

        focusDropProbability = builder
                .comment("Focus Drops Probability")
                .translation(KingdomKeys.MODID + ".config.focus_drop_probability")
                .defineInRange("focusDropProbability",80,0,100);

        drivePointsMultiplier = builder
                .comment("Drive Points Drop Multiplier")
                .translation(KingdomKeys.MODID + ".config.drive_points_multiplier")
                .defineInRange("drivePointsMultiplier",1.0,0,100);

        focusPointsMultiplier = builder
                .comment("Focus Points Drop Multiplier")
                .translation(KingdomKeys.MODID + ".config.focus_points_multiplier")
                .defineInRange("focusPointsMultiplier",1.0,0,100);

        recipeDropChance = builder
                .comment("Recipe drop chance")
                .translation(KingdomKeys.MODID + ".config.recipe_drop_chance")
                .defineInRange("recipeDropChance", 2, 0, 100);

        biomeMemoryDropChance = builder
                .comment("Biome Memory drop chance")
                .translation(KingdomKeys.MODID + ".config.biome_memory_drop_chance")
                .defineInRange("biomeMemoryDropChance", 1, 0, 100);

        gummiBlueprintDropChance = builder
                .comment("Chance of an enemy gummi ship dropping its blueprint")
                .translation(KingdomKeys.MODID + ".config.gummi_blueprint_drop_chance")
                .defineInRange("gummiBlueprintDropChance", 2, 0, 100);
        builder.pop();

        builder.push("spawning");
        heartlessSpawningMode = builder
                .comment("Heartless spawning mode: NEVER, ALWAYS, AFTER_KEYCHAIN (after the first keychain is synthesized), AFTER_DRAGON (after the Ender Dragon is defeated)")
                .translation(KingdomKeys.MODID + ".config.heartless_spawning_mode")
                .defineEnum("heartlessSpawningMode", SpawningMode.AFTER_KEYCHAIN);

        mobSpawnRate = builder
                .comment("Mob Spawn chance in percentage [type, chance] (if the chance doesn't add up to 100, enemies will not spawn)")
                .translation(KingdomKeys.MODID + ".config.mob_spawn")
                .defineList("mobSpawn", Lists.newArrayList("Pureblood,35", "Emblem,35", "Nobody,30"), () -> "Pureblood,35", o -> o instanceof String);

        playerSpawnHeartless = builder
                .comment("Allow a heartless and a nobody to spawn when a player gets killed by a heartless")
                .translation(KingdomKeys.MODID + ".config.player_spawn_heartless")
                .define("playerSpawnHeartless", true);

        mobLevelingUp = builder
                .comment("Allow heartless and nobodies to spawn with levels according to players")
                .translation(KingdomKeys.MODID + ".config.player_mob_leveling_up")
                .define("mobLevelingUp", true);

        
        rodHeartlessLevelScale = builder
                .comment("Heartless spawning in the ROD will increase 1 level every X blocks")
                .translation(KingdomKeys.MODID + ".config.rod_heartless_level_scale")
                .defineInRange("rodHeartlessLevelScale",10,1,1000);
        
        rodHeartlessMaxLevel = builder
                .comment("Max level for heartless spawning in ROD")
                .translation(KingdomKeys.MODID + ".config.rod_heartless_max_level")
                .defineInRange("rodHeartlessMaxLevel",200,1,10000);

        nobodyHealthPercent = builder
                .comment("Health of a player's Nobody, % of a regular Dusk at the player's level")
                .translation(KingdomKeys.MODID + ".config.nobody_health_percent")
                .defineInRange("nobodyHealthPercent", 150, 1, 1000);

        nobodyStrengthPercent = builder
                .comment("Strength of a player's Nobody, % of a regular Dusk at the player's level")
                .translation(KingdomKeys.MODID + ".config.nobody_strength_percent")
                .defineInRange("nobodyStrengthPercent", 150, 1, 1000);
        
        respawnROD = builder
                .comment("Force players who die in the Realm of Darkness to respawn there")
                .translation(KingdomKeys.MODID + ".config.respawn_rod")
                .define("respawnROD", false);

        mobLevelStats = builder
                .comment("Mob base stats multiplier out of 100% (default 10)")
                .translation(KingdomKeys.MODID + ".config.mob_level_stats")
                .defineInRange("mobLevelStats",10,0,100);

        bossDespawnIfNoTarget = builder
        		.comment("Make bosses despawn once his target disappears")
                .translation(KingdomKeys.MODID + ".config.boss_despawn_if_no_target")
                .define("bossDespawnIfNoTarget", true);
        
        builder.pop();

        builder.push("shotlock");
        shotlockMult = builder
                .comment("Shotlock Damage Multiplier (magic * multiplier)")
                .translation(KingdomKeys.MODID + ".config.shotlock_mult")
                .defineInRange("shotlockMult",0.4,0,100);
        builder.pop();

        builder.push("synthesis");
        startingRecipes = builder
                .comment("Synthesis recipes given to the player on first join, so changing this list will not give you recipes in worlds you've already created. " + Utils.RANDOM_STARTER + " is not a recipe: it stands for one of the starterKeyblades below, dealt from the player's own UUID. Name a keyblade here instead to go back to giving everybody the same one")
                .translation(KingdomKeys.MODID + ".config.starting_recipes")
                .defineList("startingRecipes", List.of(
                        Utils.RANDOM_STARTER.toString(),
                        KingdomKeys.MODID + ":" + Strings.SM_MythrilShard,
                        KingdomKeys.MODID + ":" + Strings.SM_MythrilStone,
                        KingdomKeys.MODID + ":" + Strings.SM_MythrilGem,
                        KingdomKeys.MODID + ":" + Strings.SM_MythrilCrystal,
                        KingdomKeys.MODID + ":" + Strings.potion,
                        KingdomKeys.MODID + ":" + Strings.hiPotion,
                        KingdomKeys.MODID + ":" + Strings.megaPotion,
                        KingdomKeys.MODID + ":" + Strings.ether,
                        KingdomKeys.MODID + ":" + Strings.hiEther,
                        KingdomKeys.MODID + ":" + Strings.megaEther,
                        KingdomKeys.MODID + ":" + Strings.elixir,
                        KingdomKeys.MODID + ":" + Strings.megaLixir,
                        KingdomKeys.MODID + ":" + Strings.driveRecovery,
                        KingdomKeys.MODID + ":" + Strings.hiDriveRecovery,
                        KingdomKeys.MODID + ":" + Strings.refocuser,
                        KingdomKeys.MODID + ":" + Strings.hiRefocuser,
                        KingdomKeys.MODID + ":" + Strings.powerBoost,
                        KingdomKeys.MODID + ":" + Strings.magicBoost,
                        KingdomKeys.MODID + ":" + Strings.defenseBoost,
                        KingdomKeys.MODID + ":" + Strings.apBoost
                ), () -> KingdomKeys.MODID + ":" + Strings.potion, o -> {
                    if (o instanceof String s) {
                        return ResourceLocation.tryParse(s) != null;
                    }
                    return false;
                });

        starterKeyblades = builder
                .comment("Which keyblades " + Utils.RANDOM_STARTER + " can stand for in startingRecipes. Each player is dealt one of these from their own UUID: the same player always gets the same one, and different players get different ones. Leave startingRecipes naming a keyblade outright to give everybody the same as before")
                .translation(KingdomKeys.MODID + ".config.starter_keyblades")
                .defineList("starterKeyblades", List.of(
                        KingdomKeys.MODID + ":" + Strings.kingdomKey,
                        KingdomKeys.MODID + ":" + Strings.kingdomKeyD,
                        KingdomKeys.MODID + ":" + Strings.wayToTheDawn,
                        KingdomKeys.MODID + ":" + Strings.earthshaker,
                        KingdomKeys.MODID + ":" + Strings.rainfell,
                        KingdomKeys.MODID + ":" + Strings.waywardWind,
                        KingdomKeys.MODID + ":" + Strings.starlight
                ),
                () -> KingdomKeys.MODID + ":" + Strings.kingdomKey, o -> {
                    if (o instanceof String s) {
                        return ResourceLocation.tryParse(s) != null;
                    }
                    return false;
                });

        builder.pop();
    }
  
}
