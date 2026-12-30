package online.kingdomkeys.kingdomkeys.datagen.init;

import net.minecraft.data.DataGenerator;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.ability.ModAbilities;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.datagen.provider.KKLanguageProvider;
import online.kingdomkeys.kingdomkeys.driveform.ModDriveForms;
import online.kingdomkeys.kingdomkeys.effects.ModMobEffects;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.handler.InputHandler;
import online.kingdomkeys.kingdomkeys.item.ModItems;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.limit.ModLimits;
import online.kingdomkeys.kingdomkeys.magic.ModMagic;
import online.kingdomkeys.kingdomkeys.reactioncommands.ModReactionCommands;
import online.kingdomkeys.kingdomkeys.shotlock.ModShotlocks;

import static online.kingdomkeys.kingdomkeys.KingdomKeys.MODID;
import static online.kingdomkeys.kingdomkeys.lib.Strings.*;

public class LanguageENUS extends KKLanguageProvider {

    public LanguageENUS(DataGenerator gen) {
        super(gen, "en_us");
    }

    @SuppressWarnings("all")
    @Override
    protected void addTranslations() {
        //Config category keys
        //CLIENT
        add(KingdomKeys.MODID + ".configuration.gui", "GUI related settings");
        add(KingdomKeys.MODID + ".configuration.hud_data", "HUD data related settings, do NOT edit them from here");
        add(KingdomKeys.MODID + ".configuration.command_menu", "Command Menu settings");
        add(KingdomKeys.MODID + ".configuration.hp_bar", "Health Bar settings");
        add(KingdomKeys.MODID + ".configuration.lock_on", "Lock-On settings");
        add(KingdomKeys.MODID + ".configuration.party", "Party HUD settings");

        //COMMON
        add(KingdomKeys.MODID + ".configuration.general", "General settings");
        add(KingdomKeys.MODID + ".configuration.gummi", "Gummi Ship settings");
        add(KingdomKeys.MODID + ".configuration.spawning", "Spawning settings");
        add(KingdomKeys.MODID + ".configuration.drops", "Drops settings");
        add(KingdomKeys.MODID + ".configuration.shotlock", "Shotlock settings");
        add(KingdomKeys.MODID + ".configuration.synthesis", "Synthesis settings");

        //SERVER
        add(KingdomKeys.MODID + ".configuration.leveling", "Leveling settings");


        //CLIENT
        addConfigKey(ModConfigs.getClientConfig().summonTogether, "Summon weapon and armor together");
        addConfigKey(ModConfigs.getClientConfig().auto3rdPersonShip, "Auto 3rd person ship");
        addConfigKey(ModConfigs.getClientConfig().gummiPlacementPreview, "Gummi block placement preview");
        addConfigKey(ModConfigs.getClientConfig().seasonalEvents, "Enable Seasonal Events");
        addConfigKey(ModConfigs.getClientConfig().hideSkinLayerUnderArmor, "Hide skin layer under armor");
        addConfigKey(ModConfigs.getClientConfig().showGuiToggle, "Toggle HUD visibility");
        addConfigKey(ModConfigs.getClientConfig().customFont, "Toggle the custom font");
        addConfigKey(ModConfigs.getClientConfig().bakeDisplayedModels, "Cache large displayed item models on the GPU");
        addConfigKey(ModConfigs.getClientConfig().bakeHeldModels, "Cache large held item models on the GPU");
        addConfigKey(ModConfigs.getClientConfig().hiddenMagic, "Magic hidden in the Command Menu");
        addConfigKey(ModConfigs.getClientConfig().cmTextXOffset, "Command Menu text X offset");
        addConfigKey(ModConfigs.getClientConfig().cmHeaderTextVisible, "Show Command Menu header text");
        addConfigKey(ModConfigs.getClientConfig().cmClassicColors, "Use classic Command Menu colors");
        addConfigKey(ModConfigs.getClientConfig().cmSelectedXOffset, "Command Menu selected X offset");
        addConfigKey(ModConfigs.getClientConfig().cmSubXOffset, "Command Menu submenu X offset (%)");
        addConfigKey(ModConfigs.getClientConfig().cmEndLWidth, "Command Menu left end segment width");
        addConfigKey(ModConfigs.getClientConfig().cmEndRWidth, "Command Menu right end segment width");
        addConfigKey(ModConfigs.getClientConfig().cmHeaderEndLWidth, "Command Menu header left end width");
        addConfigKey(ModConfigs.getClientConfig().cmHeaderEndRWidth, "Command Menu header right end width");
        addConfigKey(ModConfigs.getClientConfig().cmReactionEndLWidth, "Reaction command left end width");
        addConfigKey(ModConfigs.getClientConfig().cmReactionEndRWidth, "Reaction command right end width");
        addConfigKey(ModConfigs.getClientConfig().hpShowHearts, "Show hearts in Health Bar");
        addConfigKey(ModConfigs.getClientConfig().hpAlarm, "Low HP alarm volume");
        addConfigKey(ModConfigs.getClientConfig().lockOnIconScale, "Lock-On icon scale (%)");
        addConfigKey(ModConfigs.getClientConfig().lockOnIconRotation, "Lock-On icon rotation speed");
        addConfigKey(ModConfigs.getClientConfig().lockOnHpPerBar, "Lock-On HP per bar");
        addConfigKey(ModConfigs.getClientConfig().lockOnKH1Bar, "Lock-On KH1 style HP bar");
        addConfigKey(ModConfigs.getClientConfig().lockOnHideLabels, "Lock-On hide name and HP label");
        addConfigKey(ModConfigs.getClientConfig().hideMobNameplates, "Hide mob name and level");
        addConfigKey(ModConfigs.getClientConfig().partyYDistance, "Party HUD Y offset");
        addConfigKey(ModConfigs.getClientConfig().shoulderSurfingDecoupled, "Shoulder Surfing Mod: Use decoupled camera when not locked on");

        //COMMON
        addConfigKey(ModConfigs.getCommonConfig().recipeDropChance, "Recipe drop chance");
        addConfigKey(ModConfigs.getCommonConfig().gummiBlueprintDropChance, "Enemy gummi ship blueprint drop chance");
        addConfigKey(ModConfigs.getCommonConfig().bombExplodeWithFire, "Bomb Heartless explode on fire");
        addConfigKey(ModConfigs.getCommonConfig().keybladeOpenDoors, "Keyblade open iron doors");
        addConfigKey(ModConfigs.getCommonConfig().driveHeal, "Drive form heal");
        addConfigKey(ModConfigs.getCommonConfig().drivePointsMultiplier, "Drive Points Multiplier");
        addConfigKey(ModConfigs.getCommonConfig().focusPointsMultiplier, "Focus Points Multiplier");
        addConfigKey(ModConfigs.getCommonConfig().critMult, "Critical hit multiplier");
        addConfigKey(ModConfigs.getCommonConfig().needKeybladeForHeartless, "Need Keyblade to hurt KKMobs");
        addConfigKey(ModConfigs.getCommonConfig().allowBlocksInHangarArea, "Allow blocks in hangar area");
        addConfigKey(ModConfigs.getCommonConfig().gummiBlocksDropPercent, "Gummi blocks dropped");
        addConfigKey(ModConfigs.getCommonConfig().heartlessSpawningMode, "Heartless spawning mode");
        addConfigKey(ModConfigs.getCommonConfig().mobSpawnRate, "Mob type spawn rate");
        addConfigKey(ModConfigs.getCommonConfig().playerSpawnHeartless, "Spawn player Heartless and Nobody");
        addConfigKey(ModConfigs.getCommonConfig().mobLevelingUp, "Enemies level up");
        addConfigKey(ModConfigs.getCommonConfig().rodHeartlessLevelScale, "RoD heartless level scale");
        addConfigKey(ModConfigs.getCommonConfig().rodHeartlessMaxLevel, "RoD heartless max level");
        addConfigKey(ModConfigs.getCommonConfig().nobodyHealthPercent, "Player Nobody health (%)");
        addConfigKey(ModConfigs.getCommonConfig().nobodyStrengthPercent, "Player Nobody strength (%)");
        addConfigKey(ModConfigs.getCommonConfig().respawnROD, "Force respawn in RoD");
        addConfigKey(ModConfigs.getCommonConfig().mobLevelStats, "Mob level stats scale");
        addConfigKey(ModConfigs.getCommonConfig().bossDespawnIfNoTarget, "Boss despawn if no target");
        addConfigKey(ModConfigs.getCommonConfig().hpDropProbability, "HP Drops Probability");
        addConfigKey(ModConfigs.getCommonConfig().mpDropProbability, "MP Drops Probability");
        addConfigKey(ModConfigs.getCommonConfig().munnyDropProbability, "Munny Drops Probability");
        addConfigKey(ModConfigs.getCommonConfig().driveDropProbability, "Drive Drops Probability");
        addConfigKey(ModConfigs.getCommonConfig().focusDropProbability, "Focus Drops Probability");
        addConfigKey(ModConfigs.getCommonConfig().shotlockMult, "Shotlock Damage Multiplier");
        addConfigKey(ModConfigs.getCommonConfig().startingRecipes, "Starter recipes");
        addConfigKey(ModConfigs.getCommonConfig().starterKeyblades, "Starter keyblades");

        //SERVER
        addConfigKey(ModConfigs.getServerConfig().gummiShipFuelSystem, "Gummi fuel system");
        addConfigKey(ModConfigs.getServerConfig().gummiEnemies, "Gummi enemies");
        addConfigKey(ModConfigs.getServerConfig().gummiCrashDamage, "Gummi crash damage");
        addConfigKey(ModConfigs.getServerConfig().gummiDirectionalEngines, "Directional engines");
        addConfigKey(ModConfigs.getServerConfig().gummiWeaponsFireTogether, "Fire all weapons at once");
        addConfigKey(ModConfigs.getServerConfig().gummiShipLoss, "Destroyed Gummi Ship");
        addConfigKey(ModConfigs.getServerConfig().gummiFuelDoublingWeight, "Gummi weight for double fuel");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarAutoBuild, "Hangar builds blueprints");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarBuildCost, "Energy per placed block");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarBuildDelay, "Ticks between placements");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarUpgradePrices, "Hangar upgrade prices");
        addConfigKey(ModConfigs.getServerConfig().partyRangeLimit, "Party range limit");
        addConfigKey(ModConfigs.getServerConfig().partyMembersLimit, "Party members limit");
        addConfigKey(ModConfigs.getServerConfig().requireSynthTier, "Require Synthesis tier");
        addConfigKey(ModConfigs.getServerConfig().projectorHasShop, "Moogle Projector has shop");
        addConfigKey(ModConfigs.getServerConfig().getExpFromShop, "Get synthesis exp. from shop");
        addConfigKey(ModConfigs.getServerConfig().orgJoinByRobes, "Join Organization XIII by wearing its robes");
        addConfigKey(ModConfigs.getServerConfig().storyProgress, "Story progress");
        addConfigKey(ModConfigs.getServerConfig().heartlessLightDistance, "Heartless light distance");
        addConfigKey(ModConfigs.getServerConfig().heartlessStatLoss, "Heartless stat loss (%)");
        addConfigKey(ModConfigs.getServerConfig().nobodyLostMinutes, "Minutes before a lost Nobody is replaced");
        addConfigKey(ModConfigs.getServerConfig().lockOnReach, "Lock on reach");
        addConfigKey(ModConfigs.getServerConfig().allowBoosts, "Stat boosts");
        addConfigKey(ModConfigs.getServerConfig().allowPartyKO, "Party KO system");
        addConfigKey(ModConfigs.getServerConfig().wayfinderParty, "Restrict Wayfinder to party");
        addConfigKey(ModConfigs.getServerConfig().dragonLevel, "Allow the Enderdragon to level up");
        addConfigKey(ModConfigs.getServerConfig().hostileMobsLevel, "Hostile mobs level up (non KK enemies)");
        addConfigKey(ModConfigs.getServerConfig().shotlockMaxDist, "Shotlock max distance");
        addConfigKey(ModConfigs.getServerConfig().xpMultiplier, "XP Multiplier");
        addConfigKey(ModConfigs.getServerConfig().xpCurveFactor, "XP curve factor");
        addConfigKey(ModConfigs.getServerConfig().heartMultiplier, "Hearts Multiplier");
        addConfigKey(ModConfigs.getServerConfig().partyXPShare, "XP Share in party");
        addConfigKey(ModConfigs.getServerConfig().statsMultiplier, "Stats multiplier");


        //Advancements
        addAdvancement("root","Welcome to Kingdom Keys!", "Install Kingdom Keys");
        addAdvancement("press_m_hint","Press M to begin", "It's time to make a choice");
        addAdvancement("to_soa","Is this... my heart?!", "Deep dive into your heart");
        addAdvancement("choice","A sword, shield and staff?", "Make a choice");
        addAdvancement("visit_moogle","A Moogle can help", "Visit a Moogle");
        addAdvancement("obtain_recipe","I better take this to a Moogle", "Obtain a recipe");
        addAdvancement("obtain_projector","A sacrifice had to be made", "Obtain a moogle projector");
        addAdvancement("summon_keyblade","Am I the choosen one?", "Summon your keyblade");
        addAdvancement("upgrade_keyblade","It can be even stronger", "Upgrade your keyblade through the use of the Keyblade Forge");
        addAdvancement("levelup1","Woah!", "Level up");
        addAdvancement("levelup50","Halfway there", "Reach level 50");
        addAdvancement("levelup100","I'm at the top!", "Reach level 100");
        addAdvancement("obtain_drive","Do I need a license?", "Obtain your first Drive Form orb");
        addAdvancement("obtain_keychain","These moogles know how to work", "Obtain your first keychain");
        addAdvancement("obtain_kiblade","One key to rule them all!", "Obtain the legendary \u03c7-Blade");
        addAdvancement("obtain_magic","Like a Wizard!", "Obtain your first Magic Spell");
        addAdvancement("obtain_org","Nobody wore this", "Obtain the organization robes");
        addAdvancement("to_rod","Darkness within darkness awaits you", "Get sucked into the Realm of Darkness");
        addAdvancement("obtain_winner_stick","Looks like my summer vacation is...", "Get a winner stick");
        addAdvancement("munny_hoarder","Deep Pockets", "Accumulate 100,000 munny");
        addAdvancement("munny_millionaire","Munnillionare!", "Accumulate 1,000,000 munny");
        addAdvancement("all_advancements","The King of Hearts", "Earn every Kingdom Keys advancement");
        addAdvancement("dual_wield_oblivion_oathkeeper","Bonds of Light and Darkness", "Wield Oblivion and Oathkeeper at the same time");
        addAdvancement("get_stick","That's a stick", "Craft a wooden stick");
        addAdvancement("get_struggle_weapon","Beginning to struggle", "Craft a Struggle bat");
        addAdvancement("get_pauldron","Armor on demand", "Obtain a pauldron");
        addAdvancement("play_music_disc","Now Playing", "Obtain one of the mod's music discs");
        addAdvancement("open_menu","Exploring the menu", "Open the main menu");
        addAdvancement("obtain_all_drive_forms","Drive Master", "Obtain every Drive Form");
        addAdvancement("max_keyblade_level","Fully Forged", "Level a keyblade up to its maximum level");
        addAdvancement("reach_castle_oblivion","Naught but memories", "Set foot in Castle Oblivion");
        addAdvancement("craft_estelleste_skull","The mastermind", "Craft a tribute skull for Estelleste");
        addAdvancement("craft_abelatox_skull","The blamed", "Craft a tribute skull for Abelatox");
        addAdvancement("craft_wyndftw_skull","The forgotten", "Craft a tribute skull for wyndftw");
        addAdvancement("craft_stel1034_skull","The blender", "Craft a tribute skull for stel312");
        addAdvancement("craft_xephirovt_skull","The helping hand", "Craft a tribute skull for XephiroVT");
        addAdvancement("all_dev_skulls","Hall of Creators", "Craft all of the creators' tribute skulls");

        //Onboarding hints (persistent HUD text, see HintGui - not advancement toasts)

        /**GUIS**/
        //Containers
        add("container.magical_chest", "Magical Chest");
        add("container.pedestal", "Pedestal");
        add(Container_GummiHangar, "Gummi Hangar");

        add(Container_GummiHangar + ".gummifound","There's already a Gummi Ship in the building area");
        add(Container_GummiHangar + ".gummitoobig","There's a Gummi Ship too big for the hangar in the building area");
        add(Container_GummiHangar + ".noname","You need to name your Gummi Ship");
        add(Container_GummiHangar + ".save_file", "Save file");
        add(Container_GummiHangar + ".load_file", "Load file");
        add(Container_GummiHangar + ".file_saved", "Saved to kingdomkeys/gummi_ships/%s.nbt");
        add(Container_GummiHangar + ".file_loaded", "Loaded %s into the blueprint");
        add(Container_GummiHangar + ".no_saved_ships", "Nothing saved yet in kingdomkeys/gummi_ships");
        add(Container_GummiHangar + ".file_unwritable", "Couldn't write the file, see the log");
        add(Container_GummiHangar + ".nothing_to_save", "Put a blueprint with a ship on it in the slot first");
        add(Container_GummiHangar + ".moveshipfw","Move ship forward");
        add(Container_GummiHangar + ".moveshipbw","Move ship backwards");
        add(Container_GummiHangar + ".moveshipleft","Move ship to the left");
        add(Container_GummiHangar + ".moveshipright","Move ship to the right");
        add(Container_GummiHangar + ".moveshiphigher","Move ship higher");
        add(Container_GummiHangar + ".moveshiplower","Move ship lower");
        add(Container_GummiHangar + ".rotateshipcw","Rotate ship 90º clockwise");
        add(Container_GummiHangar + ".rotateshipccw","Rotate ship 90º counterclockwise");
        add(Container_GummiHangar + ".centership","Center ship in the area");
        add(Container_GummiHangar + ".page.ship", "Ship");
        add(Container_GummiHangar + ".page.blueprint", "Blueprint");
        add(Container_GummiHangar + ".page.settings", "Build area settings");
        add(Container_GummiHangar + ".panel.show", "Show stats");
        add(Container_GummiHangar + ".panel.hide", "Hide stats");
        add(Container_GummiHangar + ".empty", "Nothing to show");
        add(Container_GummiHangar + ".noblueprint", "Put a blueprint in the slot");
        add(Container_GummiHangar + ".noblocks", "There are no blocks in the building area");
        add(Container_GummiHangar + ".save", "Save");
        add(Container_GummiHangar + ".save.tooltip", "Saves the ship in the building area to the blueprint");
        add(Container_GummiHangar + ".load", "Load");
        add(Container_GummiHangar + ".load.tooltip", "Shows a hologram of the ship to build it");
        add(Container_GummiHangar + ".build.tooltip", "Builds the ship of the creative blueprint at once");
        add(Container_GummiHangar + ".hide", "Hide");
        add(Container_GummiHangar + ".hide.tooltip", "Hides the hologram");
        add(Container_GummiHangar + ".area_size", "Area size");
        add(Container_GummiHangar + ".area_smaller", "Smaller building area");
        add(Container_GummiHangar + ".area_smaller.cut", "Part of the ship would be left out of the area");
        add(Container_GummiHangar + ".area_bigger", "Bigger building area, up to the level of the hangar");
        add(Container_GummiHangar + ".area_detect", "Auto");
        add(Container_GummiHangar + ".area_detect.tooltip", "Set borders to match the ship");
        add(Container_GummiHangar + ".upgrade", "Upgrade");
        add(Container_GummiHangar + ".upgrade.max", "The hangar is at its highest level");
        add(Container_GummiHangar + ".position", "Ship");
        add(Container_GummiHangar + ".fuel", "Fuel");

        add(Container_GummiHangar + ".noblueprintname","You need to specify the blueprint name");

        add(Container_GummiHangar + ".build","Build");
        add(Container_GummiHangar + ".autobuild","Auto build");
        add(Container_GummiHangar + ".autobuild.tooltip","Places the blueprint block by block, spending stored energy and taking the pieces from any container next to the hangar");
        add(Container_GummiHangar + ".autobuild.disabled","Disabled in the server config");
        add(Container_GummiHangar + ".autobuild.nochest","No container next to the hangar");
        add(Container_GummiHangar + ".edit","Edit");

        add(Container_GummiHangar + ".power","Engine power");
        add(Container_GummiHangar + ".firepower","Firepower");
        add(Container_GummiHangar + ".weight","Weight");
        add(Container_GummiHangar + ".fuel_use","Fuel use");
        add(Container_GummiHangar + ".armor","Armor");
        add(Container_GummiHangar + ".effectivespeed","Speed");
        add(Container_GummiHangar + ".seats","Seats");
        add(Container_GummiHangar + ".cost","Cost");
        add(Container_GummiHangar + ".com.over_cost","This ship's cost is %1$s, right now you can only build a ship whose cost does not exceed %2$s");
        add(Container_GummiHangar + ".mobility","Mobility");
        add(Container_GummiHangar + ".chart.hp","HP");
        add(Container_GummiHangar + ".chart.offense","Offense");
        add(Container_GummiHangar + ".chart.speed","Speed");
        add(Container_GummiHangar + ".chart.power","Power");
        add(Container_GummiHangar + ".chart.mobility","Mobility");
        add(Container_GummiHangar + ".chart.seats","Seats");
        add(Container_GummiHangar + ".chart.hp.tooltip","Damage the ship can take before it breaks. Every block adds at least 1 armor.");
        add(Container_GummiHangar + ".chart.offense.tooltip","Offense of all its weapons added up. Each volley deals a tenth of its weapon's offense.");
        add(Container_GummiHangar + ".chart.power.tooltip","Horsepower of all its engines. To carry this weight at top speed it takes %s.");
        add(Container_GummiHangar + ".chart.mobility.tooltip","From Aero gummis. The more for its weight, the faster it turns (%s%% handling). Barrel rolls need at least one and get faster up to %s.");
        add(Container_GummiHangar + ".chart.seats.tooltip","Seats in its cockpits. Each passenger takes one.");
        add(Container_GummiHangar + ".chart.speed.tooltip","The best engine sets its range. The more power for its weight, the closer it gets to its top speed.");

        // Gummi - ships, phone, hangar and blueprints
        add(Gummi_Block + ".shape_size_2x1x2", "Shape size: 2x1x2");
        add(Gummi_Block + ".shape_size_2x2x2", "Shape size: 2x2x2");
        add(Gummi_Block + ".shape_size_1x1x2", "Shape size: 1x1x2");
        add(Gummi_Block + ".shape_size_1x1x3", "Shape size: 1x1x3");
        add(Gummi_Block + ".stat.cost", "Cost: %s");
        add(Gummi_Block + ".stat.armor", "Armor: %s");
        add(Gummi_Block + ".stat.top_speed", "Top speed: %s");
        add(Gummi_Block + ".stat.low_speed", "Low speed: %s");
        add(Gummi_Block + ".stat.horsepower", "Horsepower: %s");
        add(Gummi_Block + ".stat.firepower", "Firepower: %s");
        add(Gummi_Block + ".stat.fuel_per_shot", "Fuel per shot: %s");
        add(Gummi_Block + ".stat.mobility", "Mobility: %s");
        add(Gummi_Block + ".stat.seats", "Seats: %s");
        add(Gummi_Block + ".place_corner", "Place in the bottom-left corner of the area for correct orientation");
        add(Gummi_Block + ".sneak_lying", "Sneak while placing to lay it on its back");
        add(Gummi_Block + ".haste", "Each one gives the ship a boost, up to %s");
        add(Gummi_Blueprint + ".blank", "(blank)");
        add(Gummi_Hangar + ".cant_place", "You can't place the Gummi Hangar here");
        add(Gummi_Hangar + ".stored_fuel", "Stored fuel: ");
        add(Gummi_Phone + ".call_ship", "Call Gummi Ship: ");
        add(Gummi_Phone + ".health", "Health: ");
        add(Gummi_Phone + ".fuel", "Fuel: ");
        add(Gummi_Phone + ".no_ship", "You don't have any Gummi Ship");
        add(Gummi_Phone + ".store_hint", "Sneak + left click on your Gummi Ship to store it");
        add(Gummi_Phone + ".stored", "Gummi Ship stored");
        add(Gummi_Phone + ".title", "Gummi Ships");
        add(Gummi_Phone + ".open_hint", "Right click to choose one of your ships");
        add(Gummi_Phone + ".state.away", "Away");
        add(Gummi_Phone + ".state.stored", "Stored");
        add(Gummi_Phone + ".state.wrecked", "Wrecked");
        add(Gummi_Phone + ".not_yours", "The Gummi Ship in this phone belongs to another player");
        add(Gummi_Phone + ".called", "Your Gummi Ship has arrived");
        add(Gummi_Phone + ".wreck_recovered", "Recovered your wrecked Gummi Ship. Repair it at a hangar");
        add(Gummi_Phone + ".wrecked", "Your Gummi Ship %s was destroyed. Call it with your Gummiphone to recover it");
        add(Gummi_Phone + ".nothing_to_call", "That Gummi Ship is no longer available");
        add(Gummi_Phone + ".occupied", "Someone is on board of your Gummi Ship");
        add(Gummi_Phone + ".no_room", "There is no room for your Gummi Ship here");
        add(Gummi_Phone + ".in_combat", "You can't call a Gummi Ship while taking damage");


        //Gummi Ship HUD
        add(Container_GummiShip + ".movement", "Movement");
        add(Container_GummiShip + ".up", "Up");
        add(Container_GummiShip + ".down", "Down");
        add(Container_GummiShip + ".boost", "Boost");
        add(Container_GummiShip + ".3d_flight", "3D flight");

        add(Container_GummiShip + ".facing", "Facing");

        add(Container_GummiShip + ".fuel", "Fuel");
        add(Container_GummiShip + ".speed", "Speed");
        add(Container_GummiShip + ".eng_power", "Engine power");
        add(Container_GummiShip + ".armor", "Armor");
        add(Container_GummiShip + ".numofweapons", "Num. of weapons");

        add(Container_GummiShip + ".ready", "Ready");
        add(Container_GummiShip + ".not_ready", "Not ready");

        // Organization portals
        add("kingdomkeys.org_portal.now_yours", "This is now your portal");
        add("kingdomkeys.org_portal.no_slots", "You have no empty slots for portals");
        add("kingdomkeys.org_portal.destination_gone", "Portal destination disappeared");
        add("kingdomkeys.org_portal.no_destinations", "You don't have any portal destinations");
        add("kingdomkeys.org_portal.gui.title", "Org Portal");
        add("kingdomkeys.org_portal.gui.set_name", "Set name");

        // Save points
        add("kingdomkeys.save_point.data_not_loaded", "Savepoint data not loaded");
        add("kingdomkeys.save_point.cannot_upgrade", "This item cannot be used to upgrade anything");
        add("kingdomkeys.save_point.old_savepoint", "ERROR, this is probably an old savepoint, break and place it again to correct it");

        //Menu
        add(Gui_Menu_Back, "Back");
        add(Gui_Menu_Back + ".desc", "Go back to the previous menu.");
        add(Gui_Menu_Search, "Search...");
        add(Gui_Menu_Accept, "Accept");
        add(Gui_Menu_Cancel, "Cancel");
        add(Gui_Menu_Main_Title, "Menu");

        add(Gui_Menu_Main_Button_Items, "Items");
        add(Gui_Menu_Main_Button_Items + ".desc", "Access to your equipables (weapon, potions...) and your inventory.");
        add(Gui_Menu_Main_Button_Abilities, "Abilities");
        add(Gui_Menu_Main_Button_Abilities + ".desc", "Equip or unequip your abilities.");
        add(Gui_Menu_Main_Button_Customize, "Customize");
        add(Gui_Menu_Main_Button_Customize + ".desc", "Customize the magic shortcuts");
        add(Gui_Menu_Main_Button_Party, "Party");
        add(Gui_Menu_Main_Button_Party + ".desc", "Create and manage your party.");
        add(Gui_Menu_Main_Button_Status, "Status");
        add(Gui_Menu_Main_Button_Status + ".desc", "Check your stats.");
        add(Gui_Menu_Main_Button_Journal, "Journal");
        add(Gui_Menu_Main_Button_Journal + ".desc", "");
        add(Gui_Menu_Main_Button_Config, "Config");
        add(Gui_Menu_Main_Button_Config + ".desc", "Configure various graphical aspects of the HUD.");
        add(Gui_Menu_Main_Button_Style, "Combat Style");
        add(Gui_Menu_Main_Button_Style + ".desc", "Set your combat style with Epic Fight");

        add(Gui_Menu_Main_Synthesis_Tier, "Synthesis Tier");
        add(Gui_Menu_Main_Munny, "Munny");
        add(Gui_Menu_Main_Lux, "Lux");
        add(Duel_Begin, "Begin");
        add(Duel_Lost, "Enough");
        add(Duel_Lost_Sub, "Rest, and come back when you are ready");
        add("kingdomkeys.encounter.easy", "Easy");
        add("kingdomkeys.encounter.medium", "Medium");
        add("kingdomkeys.encounter.hard", "Hard");
        add("kingdomkeys.encounter.dynamic", "Dynamic");

        add(Dialogue_FirstMeeting + ".greeting.1", "So it was you. I felt a new keyblade wake, and the world" + " " + "it belongs to open along with it.");
        add(Dialogue_FirstMeeting + ".greeting.2", "I have traveled from a far place following that feeling. Give me a moment of your morning.");
        add(Dialogue_FirstMeeting + ".who.1", "I am {speaker}, one of five union leaders. Each of us was given a book that tells what is coming, and a union to carry through it.");
        add(Dialogue_FirstMeeting + ".who.2", "Ours is {union}. We'll be the voice you will hear when there is something you need to know.");
        add(Dialogue_FirstMeeting + ".why.1", "A keyblade is not a tool. It is a door, and doors open both ways. The darkness surely has noticed you the same way as I have.");
        add(Dialogue_FirstMeeting + ".why.2", "Untaught, it will find you long before you are ready for it. I would rather prefer you being ready for it.");
        add(Dialogue_FirstMeeting_Answer + ".who", "Who are you?");
        add(Dialogue_FirstMeeting_Answer + ".why", "Why me?");
        add(Dialogue_FirstMeeting + ".offer.1", "Then let me teach you. Not here, where every shadow is listening, but where unions keep order.");
        add(Dialogue_FirstMeeting + ".offer.2", "I will open the way from where we stand, and leave it active. Come and go as you need to, bring what you must, this is not an afternoon's work.");
        add(Dialogue_FirstMeeting + ".offer.3", "Ask me when you want to come back and I will send you. When you have learned enough to be worth the walk, the way will close, and after that you come to me by Gummi Ship like everybody else.");
        add(Dialogue_FirstMeeting_Answer + ".come", "Where are you taking me?");
        add(Dialogue_FirstMeeting_Answer + ".open", "Open it.");
        add(Dialogue_FirstMeeting_Answer + ".leave", "I need to think about this.");

        add(Dialogue_Foreteller + ".greeting", "Hello, what do you want?");
        add(Dialogue_Foreteller + ".lessons", "Orbs, is it? Say how hard you want it.");
        add(Dialogue_Foreteller + ".duels", "Against me? Choose the amount of effort you want me to put in.");
        add(Dialogue_Foreteller_Answer + ".train", "I want to train!");
        add(Dialogue_Foreteller_Answer + ".spar", "I want to face you.");
        add(Dialogue_Foreteller_Answer + ".shop", "I have Lux to spend.");
        add(Dialogue_Foreteller_Answer + ".leave", "Nothing. Sorry to bother you.");
        add(Dialogue_Foreteller + ".darkness.1", "Since you are going to face the darkness, you had better know how it fights.");
        add(Dialogue_Foreteller + ".darkness.2", "So I will imbue the orbs with a little of it. Better you face it here than out there.");
        add(Dialogue_Foreteller_Answer + ".ready", "Do it.");
        add(Dialogue_Foreteller_Answer + ".notyet", "Not yet.");
        add(Dialogue_Foreteller_Answer + ".back", "Let me think about it...");
        add(Dialogue_Foreteller + ".home", "You're leaving already? Go and get what you need and come back, your training is not done yet.");
        add(Dialogue_Foreteller_Answer + ".home", "I want to go back.");
        add(Dialogue_Foreteller_Answer + ".send", "I will be back!");
        add(Dialogue_Foreteller + ".graduation.1", "That is the last of what I can teach you right now. The rest is out there, and you will find it on your own.");
        add(Dialogue_Foreteller + ".graduation.2", "I am closing the way I opened. Not to punish you, a door left hanging in the world is a door something else can find.");
        add(Dialogue_Foreteller + ".graduation.3", "Build yourself a Gummi Ship. Come back to me after you've developed your own power and I will show you what the hard lessons look like, and cross keyblades with me.");
        add(Dialogue_Foreteller + ".graduation.4", "Keep gathering Lux out there. When you return I will have goods worth trading it for, bring me a good amount and I will be able to bequeath you my keyblade.");
        add(Dialogue_Foreteller_Answer + ".graduate", "That one was harder...");

        add(Dialogue_Foreteller + ".theory", "Ask, then. Better you learn it from me than from something in the dark.");
        add(Dialogue_Foreteller_Answer + ".ask", "There are things I do not understand.");
        add(Dialogue_Foreteller_Answer + ".theory.keyblade", "What is a keyblade?");
        add(Dialogue_Foreteller_Answer + ".theory.lux", "And what is Lux for?");

        add(Dialogue_Foreteller + ".theory_keyblade.1", "A weapon is a thing you pick up. A keyblade is a thing that picks you: it answers to the heart holding it, and to no other.");
        add(Dialogue_Foreteller + ".theory_keyblade.2", "That is why it opens what is locked and closes what should be. A door, a chest, the way between two worlds... they are all locks to it.");
        add(Dialogue_Foreteller + ".theory_keyblade.3", "And it is why the darkness wants the ones who carry them. Take the wielder and you have taken the key.");

        add(Dialogue_Foreteller + ".theory_lux.1", "Lux is the physical manifestation of the light. Every heart gives some off; a joyful heart shines more.");
        add(Dialogue_Foreteller + ".theory_lux.2", "When you strike down a Heartless you are not destroying light, you are letting go what it swallowed. The goal is to defeat the darkness that attempts to corrupt the worlds.");
        add(Dialogue_Foreteller + ".theory_lux.3", "Your union counts what you bring in, but so do the other four, take it as a friendly competition.");


        add(Information + ".title", "INFORMATION");
        add(Information + ".training", "Defeat all the orbs");
        add(Information + ".duel", "Defeat your master");
        add(Information + ".spar", "Win the spar");

        add(Dialogue_Apprentice_Greeting + ".1", "Careful with that thing, you nearly took my arm off.");
        add(Dialogue_Apprentice_Greeting + ".2", "They say the Foretellers watch every one of us. Do you believe that?");
        add(Dialogue_Apprentice_Greeting + ".3", "I have been out here since dawn and I have collected barely any Lux.");
        add(Dialogue_Apprentice_Greeting + ".4", "My union keeps telling me to train. My legs keep telling me otherwise.");
        add(Dialogue_Apprentice_Greeting + ".5", "You are the one everybody talks about, are you not?");
        add(Dialogue_Apprentice_Greeting + ".6", "The clock tower is the best spot in town. Do not tell anyone I said so.");
        add(Dialogue_Apprentice_Greeting + ".7", "One day I will carry a strong keyblade like the masters do. One day.");
        add(Dialogue_Apprentice_Greeting + ".8", "Heartless in the outskirts again. Somebody should do something about that.");
        add(Dialogue_Apprentice_Greeting + ".9", "Do you ever second guess the union you picked? I sometimes do...");
        add(Dialogue_Apprentice_Greeting + ".10", "I traded three days of Lux for this tunic. Worth it, I think.");
        add(Dialogue_Apprentice_Greeting + ".11", "My friend swears she saw a Heartless the size of a house. I do not believe her.");
        add(Dialogue_Apprentice_Greeting + ".12", "The masters never sleep. Have you noticed? I have never once seen one sit down.");
        add(Dialogue_Apprentice_Greeting + ".13", "If you find a good spot for Lux, keep it to yourself. That is my advice.");
        add(Dialogue_Apprentice_Greeting + ".14", "Somebody left a keyblade lying in the fountain yesterday. Nobody has claimed it.");
        add(Dialogue_Apprentice_Greeting + ".15", "I am not afraid of the dark. I simply prefer the daytime, that is all.");
        add(Dialogue_Apprentice_Greeting + ".16", "They keep telling us the light is running out. It looks fine to me.");
        add(Dialogue_Apprentice_Greeting + ".17", "Between you and me, I still cannot summon mine on the first try.");
        add(Dialogue_Apprentice_Greeting + ".18", "Careful past the outer walls. That is where the ones that scratch are.");
        add(Dialogue_Apprentice_Greeting + ".19", "I hear the other unions are ahead of us this week. Again.");
        add(Dialogue_Apprentice_Greeting + ".20", "Do you think it ever ends? The Lux gathering I mean.");
        add(Dialogue_Apprentice_Greeting + ".21", "My hands ache. Nobody warned me a keyblade would be this heavy.");
        add(Dialogue_Apprentice_Greeting + ".22", "Some of us are only here because our families sent us. Not me. I chose this.");
        add(Dialogue_Apprentice_Greeting + ".23", "If you see my brother, tell him I am still waiting on that Lux he owes me.");
        add(Dialogue_Apprentice_Greeting + ".24", "Good hunting out there. Try to come back in one piece.");
        add(Dialogue_Apprentice_Answer + ".spar", "Wanna spar?");
        add(Dialogue_Apprentice_Answer + ".leave", "See you around.");
        add(Training_Won, "Well done");
        add(Training_Won_Sub, "That is enough for today");
        add(Training_Lost, "Enough");
        add(Training_Left, "Training over");
        add(Gui_Menu_Main_Hearts, "Hearts");
        add(Gui_Menu_Main_Time, "World Time");
        add(Gui_Menu_Main_Time_Spent, "Global Time");

        //Items Sub-menu
        add(Gui_Menu_Items, "Items");
        add(Gui_Menu_Items_Equipment, "Equipment");
        add(Gui_Menu_Items_Equipment + ".desc", "Equip your weapon and various equipables.");
        add(Gui_Menu_Items_Melding, "Melding");
        add(Gui_Menu_Items_Melding + ".desc", "Combine various magics together to create new ones.");
        add(Gui_Menu_Items_Melding_Meld, "Meld");
        add(Gui_Menu_Items_Melding_Meldables, "Filter");
        add(Gui_Menu_Items_Melding_ItemAcquired, "Item Obtained!");
        add(Gui_Menu_Items_Melding_RareItemAcquired, "Rare Item Obtained!");
        add(Gui_Menu_Items_Stock, "Stock");
        add(Gui_Menu_Items_Stock + ".desc", "Check your inventory.");
        add(Gui_Menu_Items_Stock_Take, "Take item");
        add(Gui_Menu_Items_Equipment_Weapon, "Weapon");
        add(Gui_Menu_Items_Equipment_Weapon_Keyblades, "Keyblades");
        add(Gui_Menu_Items_Equipment_Shotlock, "Shotlock");
        add(Gui_Menu_Items_Equipment_Accessories, "Accessories");
        add(Gui_Menu_Items_Equipment_Armor, "Armor");
        add(Gui_Menu_Items_Equipment_Magic, "Magic");
        add(Gui_Menu_Items_Equipment_Pauldron, "Pauldron");
        add(Gui_Menu_Items_Equipment_Items, "Items");
        add(Gui_Menu_Customize, "Customize");
        add(Gui_Menu_Customize + ".shortcuts", "Shortcuts");
        add(Gui_Menu_Customize + ".shortcut", "Shortcut");
        add(Gui_Menu_Customize + ".magic", "Magic Visibility");
        add(Gui_Menu_Customize + ".unequip", "Unequip");
        add(Gui_Menu_Party, "Party");
        add(Gui_Menu_Party_Create, "Create party");
        add(Gui_Menu_Party_Create + ".desc", "Create a new party.");
        add(Gui_Menu_Party_Create_Name, "Name");
        add(Gui_Menu_Party_Create_Accessibility, "Accessibility and limit");
        add(Gui_Menu_Party_Create_Accessibility_Public, "Public");
        add(Gui_Menu_Party_Create_Accessibility_Private, "Private");
        add(Gui_Menu_Party_Join, "Join party");
        add(Gui_Menu_Party_Join + ".desc", "Join an already created party.");
        add(Gui_Menu_Party_Leader_Invite, "Invite");
        add(Gui_Menu_Party_Leader_Settings, "Settings");
        add(Gui_Menu_Party_Leader_Promote, "Promote");
        add(Gui_Menu_Party_Leader_Kick, "Kick");
        add(Gui_Menu_Party_Leader_Disband, "Disband");
        add(Gui_Menu_Party_Member_Leave, "Leave");
        add(Gui_Menu_Status, "Status");
        add(Gui_Menu_Status_Choice, "Choice");
        add(Gui_Menu_Status_Level, "Level");
        add(Gui_Menu_Status_TotalExp, "Experience");
        add(Gui_Menu_Status_NextLevel, "Next LV");
        add(Gui_Menu_Status_HP, "HP");
        add(Gui_Menu_Status_MP, "MP");
        add(Gui_Menu_Status_AP, "AP");
        add(Gui_Menu_Status_DriveGauge, "Drive Gauge");
        add(Gui_Menu_Status_Strength, "Strength");
        add(Gui_Menu_Status_Magic, "Magic");
        add(Gui_Menu_Status_Defense, "Defense");
        add(Gui_Menu_Status_FireRes, "Fire Resistance");
        add(Gui_Menu_Status_BlizzardRes, "Blizzard Resistance");
        add(Gui_Menu_Status_ThunderRes, "Thunder Resistance");
        add(Gui_Menu_Status_LightRes, "Light Resistance");
        add(Gui_Menu_Status_AirRes, "Air Resistance");
        add(Gui_Menu_Status_WaterRes, "Water Resistance");
        add(Gui_Menu_Status_DarkRes, "Dark Resistance");
        add(Gui_Menu_Status_FireResShort, "Fire Res.");
        add(Gui_Menu_Status_BlizzardResShort, "Blizzard Res.");
        add(Gui_Menu_Status_ThunderResShort, "Thunder Res.");
        add(Gui_Menu_Status_LightResShort, "Light Res.");
        add(Gui_Menu_Status_AirResShort, "Air Res.");
        add(Gui_Menu_Status_WaterResShort, "Water Res.");
        add(Gui_Menu_Status_DarkResShort, "Dark Res.");
        add(Gui_Menu_Status_FormLevel, "Form Level");
        add(Gui_Menu_Status_FormGauge, "Form Gauge");
        add(Gui_Menu_Status_Abilities, "Abilities");

        add(Gui_Menu_Config, "Config");
        add(Gui_Menu_Config + ".bg", "Background");
        add(Gui_Menu_Config + ".hud", "Adjust HUD");
        add(Gui_Menu_Config + ".reset_defaults", "Reset to defaults");
        add(Gui_Menu_Config + ".reset_rp", "Reset to resource pack");
        add(Gui_Menu_Config + ".hud.help0", "Hold %s to see help");
        add(Gui_Menu_Config + ".hud.help1", "First of all select the anchor point by clicking the element and SPACE");
        add(Gui_Menu_Config + ".hud.help2", "LEFT CLICK and drag an element to move it");
        add(Gui_Menu_Config + ".hud.help3", "Use ARROW KEYS to move it in bigger gaps");
        add(Gui_Menu_Config + ".hud.help4", "Hold CTRL + ARROW KEYS to move it in tiny gaps");
        add(Gui_Menu_Config + ".hud.help5", "Use SCROLL WHEEL to scale it up");
        add(Gui_Menu_Config + ".hud.help6", "Hold X + SCROLL WHEEL to scale it horizontally");
        add(Gui_Menu_Config + ".hud.help7", "Hold Y + SCROLL WHEEL to scale it vertically");
        add(Gui_Menu_Config + ".hud.help8", "Use SHIFT + SCROLL WHEEL to rotate it");
        add(Gui_Menu_Config + ".hud.help9", "Press LEFT ALT to show or hide outlines");
        add(Gui_Menu_Config + ".hud.help10", "RIGHT CLICK on a selected item to reset it to Resourcepack defaults");
        add(Gui_Menu_Config + ".hud.help11", "SHIFT + RIGHT CLICK on a selected item to reset it to base defaults");
        add(Gui_Menu_Config + ".hud.help12", "Press V to show or hide an element");
        add(Gui_Menu_Config + ".hud.help13", "LEFT CLICK without dragging to pick the next element under the cursor");
        add(Gui_Menu_Config + ".hud.help14", "Selected element data:");
        add(Gui_Menu_Config + ".font", "Font");
        add(Gui_Menu_Config + ".command_menu", "Command Menu");
        add(Gui_Menu_Config + ".hp", "HP Bar");
        add(Gui_Menu_Config + ".player_skin", "Player");
        add(Gui_Menu_Config + ".lock_on_hp", "Lock On");
        add(Gui_Menu_Config + ".party", "Party");
        add(Gui_Menu_Config + ".custom_font", "Custom Font");
        add(Gui_Menu_Config + ".classic_colors", "Classic colors");
        add(Gui_Menu_Config + ".selected_x_pos", "Selected X Offset");
        add(Gui_Menu_Config + ".y_dist", "Y Distance");
        add(Gui_Menu_Config + ".sub_x_offset", "Submenu X Offset");
        add(Gui_Menu_Config + ".header_title", "Header Title");
        add(Gui_Menu_Config + ".text_x_offset", "Text X Offset");
        add(Gui_Menu_Config + ".snap_chat", "Chat above menu");
        add(Gui_Menu_Config + ".icon_scale", "Lock On Icon Scale");
        add(Gui_Menu_Config + ".icon_rotation", "Lock On Icon Rotation Speed");
        add(Gui_Menu_Config + ".hp_per_bar", "HP Per Bar");
        add(Gui_Menu_Config + ".kh1_hp_bar", "KH1 style HP bar");
        add(Gui_Menu_Config + ".hide_labels", "Hide name and HP label");
        add(Gui_Menu_Config + ".hide_mob_nameplates", "Hide mob name and level");
        add(Gui_Menu_Config + ".show_hearts", "Show hearts on HUD");
        add(Gui_Menu_Config + ".hp_alarm", "Low HP Alarm volume");
        add(Gui_Menu_Config + ".import_export", "Import/Export");
        add(Gui_Menu_Config + ".notif", "Notification");
        add(Gui_Menu_Config + ".armor.glint.short", "Glint");
        add(Gui_Menu_Config + ".armor", "Armor");
        add(Gui_Menu_Config + ".nobody", "Nobody Name");
        add(Gui_Menu_Config + ".nobody.save", "Save");
        add(Gui_Menu_Config + ".nobody.rule", "Must be an anagram of:");
        add(Gui_Menu_Config + ".nobody.valid", "Valid name");
        add(Gui_Menu_Config + ".nobody.invalid", "Not an anagram of your name + X");

        add(Gui_Menu_Journal, "Journal");
        add(Gui_Menu_Style, "Combat Style");
        add(Gui_Menu_Style + ".single", "Single");
        add(Gui_Menu_Style + ".dual", "Dual");
        add(Gui_Menu_Style + ".sora", "Sora");
        add(Gui_Menu_Style + ".roxas", "Roxas");
        add(Gui_Menu_Style + ".riku", "Riku");
        add(Gui_Menu_Style + ".terra", "Terra");
        add(Gui_Menu_Style + ".aqua", "Aqua");
        add(Gui_Menu_Style + ".ventus", "Ventus");
        add(Gui_Menu_Style + ".kh2roxasdual", "Roxas (KH2)");
        add(Gui_Menu_Style + ".daysroxasdual", "Roxas (358/2 Days)");


        //Synthesis
        add(Gui_Synthesis, "Item Workshop");
        add(Gui_Synthesis_Exp, "Exp");
        add(Gui_Synthesis_Exp_MoogleLevel, "Moogle level");
        add(Gui_Synthesis_Exp_NextLevel, "Next level");
        add(Gui_Synthesis_Synthesise, "Synthesise Items");
        add(Gui_Synthesis_Synthesise_Title, "Synthesis");
        add(Gui_Synthesis_Synthesise_Create, "Create");
        add(Gui_Synthesis_Synthesise_Track, "Track");
        add(Gui_Synthesis_Synthesise_Untrack, "Untrack");
        add(Gui_Synthesis_Forge_Upgrade, "Upgrade");
        add(Gui_Synthesis_Forge, "Keyblade Forge");
        add(Gui_Synthesis_Forge_Title, "Forge");
        add(Gui_Synthesis_Materials, "Material List");
        add(Gui_Synthesis_Materials_Deposit, "Deposit");
        add(Gui_Synthesis_Materials_Take, "Take");

        add(Gui_Shop, "Shop");
        add(Gui_Shop_Buy, "Buy");
        add(Gui_Shop_Sell, "Sell");
        add(Gui_Shop_Buy_Price, "Price:");
        add(Gui_Shop_NoSpace, "Not enough space");
        add(Gui_Shop_Tier, "Tier:");
        add(Gui_Shop_Main_Title, "Shop");
        add(Gui_Shop_Buy_Cost, "Cost:");
        add(Gui_Shop_Buy_Quantity, "Quantity");
        add(Gui_Synthesis_Moogle_Name, "%s's Moogle Shop");

        //Command Menu
        add(Gui_CommandMenu_Command, "COMMAND");
        add(Gui_CommandMenu_Attack, "Attack");
        add(Gui_CommandMenu_Portal, "Portal");
        add(Gui_CommandMenu_Magic, "Magic");
        add(Gui_CommandMenu_Items, "Items");
        add(Gui_CommandMenu_Drive, "Drive");
        add(Gui_CommandMenu_Drive_Revert, "Revert");
        add(Gui_CommandMenu_Limit, "Limit");
        add(Gui_CommandMenu_Target,"Target");
        add(Gui_CommandMenu_Portals_Title, "PORTALS");
        add(Gui_CommandMenu_Magic_Title, "MAGIC");
        add(Gui_CommandMenu_Items_Title, "ITEMS");
        add(Gui_CommandMenu_Drive_Title, "FORMS");
        add(Gui_CommandMenu_Limit_Title, "LIMITS");

        add("kingdomkeys.helmet", "Helmet");
        add("kingdomkeys.chestplate", "Chestplate");
        add("kingdomkeys.leggings", "Leggings");
        add("kingdomkeys.boots", "Boots");

        //Synthesis Bag
        add("gui.synthesisbag.upgrade", "Upgrade size");
        add("gui.synthesisbag.munny", "Munny");
        add("gui.synthesisbag.notenoughmunny", "Not enough munny");

        add("gui.statboost.increased","Increased %s, now it's %s");
        add("gui.statboost.tooltip", "Increases %s by 1");

        add("gui.magicspell.equip","Equip in the menu to use it");
        add("gui.magicspell.exp","Experience: %s/%s");
        add("gui.magicspell.exp_short","Exp: %s/%s");
        add("gui.magicspell.lvl_short","Lv. %s");
        add("gui.shotlockitem.equip","Equip in the menu to use it");
        add("gui.shotlockitem.max_locks","Max Locks: %s");

        add("kingdomkeys.chests.moogle_house","Moogle House");

        add(Gui_Shotlock_Minigame + ".mash","MASH!");
        add(Gui_Shotlock_Minigame + ".hits","%s hits");
        add(Gui_Shotlock_Minigame + ".perfect","PERFECT!");
        add(Gui_Shotlock_Minigame + ".good","GOOD");
        add(Gui_Shotlock_Minigame + ".bad","BAD");
        add(Gui_Shotlock_Minigame + ".miss","MISS");

        add("gui.driveformorb.tooltip", "Upgrades %s Form");
        add("gui.driveformorb.upgrade", "%s Form has obtained %s exp");

        //Spells bag
        add("gui.spells_bag.complain","You should only have a single spells bag in your inventory");
        add("gui.cards_bag.complain","You should only have a single cards bag in your inventory");
        add("gui.shotlocks_bag.complain","You should only have a single shotlocks bag in your inventory");
        add("gui.keychains_bag.complain","You should only have a single keychains bag in your inventory");
        add("gui.consumables_bag.complain","You should only have a single consumables bag in your inventory");

        //Proof of Heart
        add("gui.proofofheart.desc", "Use this to leave Organization XIII");
        add("gui.proofofheart.desc2", "You won't be able to use it if you're wearing the Organization XIII robes");
        add("gui.proofofheart.notinorg", "You are not in Organization XIII");
        add("gui.proofofheart.leftorg", "You have left Organization XIII");
        add("gui.proofofheart.unequip", "First unequip your Organization XIII armor");

        //Organization XIII
        add(Gui_Org + ".line1", "By donning the Dark Robe you are now a member of Organization XIII.");
        add(Gui_Org + ".line1.nobody", "Now one with your Nobody, you can become a member of Organization XIII.");
        add(Gui_Org + ".line2", "Choose a member of Organization XIII you align with.");
        add(Gui_Org + ".line3", "Your choice will determine the weapon you start with.");
        add(Gui_Org + ".line4", "You wish to align with %1$s?");
        add(Gui_Org + ".line5", "It will cost to change this after you have made your choice.");
        add(Gui_Org + ".ok", "Ok");
        add(Gui_Org + ".select", "Select");
        add(Gui_Org + ".cancel", "Cancel");
        add(Gui_Org + ".confirm", "Confirm");

        //Save Point
        add(Gui_Save_Creation_Title, "Name Save Point");
        add(Gui_Save_Creation_Prompt, "Enter a name for this Save Point");
        add(Gui_Save_Creation_Global, "Set globally visible");
        add(Gui_Save_Creation_Global_Desc, "Makes this save point accessible to all players");
        add(Gui_Save_Creation_Accept, "Save");

        add(Gui_Save_Main_CurrentPosition, "You are here");
        add(Gui_Save_Main_Sort, "Sort:");
        add(Gui_Save_Main_Rename, "Rename");
        add(Gui_Save_Main_Retake, "Retake");

        add(Gui_Save_Sorting_ByRecent, "Recent");
        add(Gui_Save_Sorting_ByName, "Name");
        add(Gui_Save_Sorting_ByDimension, "Dimension");
        add(Gui_Save_Sorting_ByOwner, "Owner");
        add(Gui_Save_Sorting_Ascending, "Ascending");
        add(Gui_Save_Sorting_Descending, "Descending");

        //K.O. Screen
        add(Gui_KO_Die, "Give Up");
        add(Gui_KO_Quit, "Exit");

        //Item Get screen
        add(Gui_ItemGet_Obtained, "OBTAINED");

        //Level up messages
        add(Stats_LevelUp_Str, "Strength increased!");
        add(Stats_LevelUp_Def, "Defense increased!");
        add(Stats_LevelUp_Magic, "Magic increased!");
        add(Stats_LevelUp_HP, "Maximum HP increased!");
        add(Stats_LevelUp_MP, "Maximum MP increased!");
        add(Stats_LevelUp_AP, "Maximum AP increased!");
        add(Stats_LevelUp_FormGauge, "Form Gauge Powered Up!");
        add(Stats_LevelUp_MaxAccessories, "Gained accessory slot!");
        add(Stats_LevelUp_MaxArmors,"Gained armor slot!");
        add(Stats_LevelUp_MaxMagics,"Gained spell slot!");
        add(Stats_LevelUp_MaxItems,"Gained item slot!");
        add(Stats_LevelNext, "Next LV");
        add(Stats_MunnyGet, "Munny Get!");

        /**Blocks**/
        //Blox
        addBlock(ModBlocks.normalBlox, "Normal Blox");
        addBlock(ModBlocks.hardBlox, "Hard Blox");
        addBlock(ModBlocks.metalBlox, "Metal Blox");
        addBlock(ModBlocks.dangerBlox, "Danger Blox");
        addBlock(ModBlocks.bounceBlox, "Bounce Blox");
        addBlock(ModBlocks.blastBlox, "Blast Blox");
        addBlock(ModBlocks.ghostBlox, "Ghost Blox");
        addBlock(ModBlocks.prizeBlox, "Prize Blox");
        addBlock(ModBlocks.rarePrizeBlox, "Rare Prize Blox");
        addBlock(ModBlocks.magnetBlox, "Magnet Blox");
        addTintedBlock(ModBlocks.flowmotionRails, "Flowmotion Rail (%s)");
        addBlock(ModBlocks.pairBlox, "Pair Blox");
        addBlock(ModBlocks.infestedNormalBlox, "Infested Normal Blox");
        addBlock(ModBlocks.gummiMeteor, "Gummi Meteorite");
        addBlock(ModBlocks.magicTarget, "Magic Target");

        //Ores
        addBlock(ModBlocks.blazingOre, "Blazing Ore");
        addBlock(ModBlocks.blazingOreN, "Nether Blazing Ore");
        addBlock(ModBlocks.blazingOreD, "Deepslate Blazing Ore");
        addBlock(ModBlocks.soothingOre, "Soothing Ore");
        addBlock(ModBlocks.soothingOreD, "Deepslate Soothing Ore");
        addBlock(ModBlocks.writhingOre, "Writhing Ore");
        addBlock(ModBlocks.writhingOreN, "Nether Writhing Ore");
        addBlock(ModBlocks.writhingOreE, "End Writhing Ore");
        addBlock(ModBlocks.writhingOreD, "Deepslate Writhing Ore");
        addBlock(ModBlocks.betwixtOre, "Betwixt Ore");
        addBlock(ModBlocks.betwixtOreD, "Deepslate Betwixt Ore");
        addBlock(ModBlocks.betwixtOreE, "End Betwixt Ore");
        addBlock(ModBlocks.wellspringOre, "Wellspring Ore");
        addBlock(ModBlocks.wellspringOreN, "Nether Wellspring Ore");
        addBlock(ModBlocks.frostOre, "Frost Ore");
        addBlock(ModBlocks.frostOreD, "Deepslate Frost Ore");
        addBlock(ModBlocks.lucidOre, "Lucid Ore");
        addBlock(ModBlocks.lightningOre, "Lightning Ore");
        addBlock(ModBlocks.pulsingOre, "Pulsing Ore");
        addBlock(ModBlocks.pulsingOreD, "Deepslate Pulsing Ore");
        addBlock(ModBlocks.pulsingOreE, "End Pulsing Ore");
        addBlock(ModBlocks.remembranceOre, "Remembrance Ore");
        addBlock(ModBlocks.hungryOre, "Hungry Ore");
        addBlock(ModBlocks.sinisterOre, "Sinister Ore");
        addBlock(ModBlocks.sinisterOreD, "Deepslate Sinister Ore");
        addBlock(ModBlocks.stormyOre, "Stormy Ore");
        addBlock(ModBlocks.stormyOreD, "Deepslate Stormy Ore");
        addBlock(ModBlocks.tranquilityOre, "Tranquility Ore");
        addBlock(ModBlocks.twilightOre, "Twilight Ore");
        addBlock(ModBlocks.twilightOreD, "Deepslate Twilight Ore");
        addBlock(ModBlocks.twilightOreN, "Nether Twilight Ore");

        //Other
        addBlock(ModBlocks.mosaic_stained_glass, "Mosaic Stained Glass");
        addBlock(ModBlocks.orgPortal, "Organization Portal");
        addBlock(ModBlocks.moogleProjector, "Moogle Projector");
        addBlock(ModBlocks.struggleBoard, "Struggle Board");
        addBlock(ModBlocks.station_of_awakening_core, "Station of Awakening Platform Core");
        addBlock(ModBlocks.magicalChest, "Magical Chest");
        addBlock(ModBlocks.treasureChest, "Treasure Chest");
        addBlock(ModBlocks.pedestal, "Pedestal");
        addBlock(ModBlocks.savepoint, "Save Point");
        add("block." + MODID + ".linked_savepoint", "Linked Save Point");
        add("block." + MODID + ".warp_point", "Warp Point");
        addBlock(ModBlocks.soADoor, "Mysterious Door");
        addBlock(ModBlocks.gummiHangar, "Gummi Hangar");
        addBlock(ModBlocks.sorCore, "Station of Sorrow Core");
        add("enchantment." + MODID + ".vanquish", "Vanquish");
        add("enchantment." + MODID + ".vanquish.desc", "Lets the weapon strike Heartless and Nobodies, which only keyblades and Organization weapons can otherwise.");
        addBlock(ModBlocks.dataPortal, "Data Portal");
        addBlock(ModBlocks.airstepTarget, "Airstep point");
        addItem(ModItems.struggle_poster, "Struggle Poster");

        add(Poster + ".saved", "Struggle board location saved!");
        add(Poster + ".no_target", "This poster doesn't point to any board.");
        add(Poster + ".retuned", "Compass re-tuned to the Struggle board!");
        add(Poster + ".dimension", "Dimension: ");
        add(Poster + ".coords", "Coords: ");
        add(Poster + ".save_hint", "Sneak + right click on a Struggle board to save it's location!");
        add(Poster + ".use_compass","Right click it with a compass in hand to tune it!");


        add(Savepoint + ".healing","healing");
        add(Savepoint + ".magic","magic restoration");
        add(Savepoint + ".feed","feeding");
        add(Savepoint + ".focus","focus restoration");
        add(Savepoint + ".drive","drive restoration");
        add(Savepoint + ".upgrade","Savepoint %s speed is now at %s%%");
        add(Savepoint + ".maxed","Savepoint %s speed is already maxed");
        add(Savepoint + ".upgrade_type","Savepoint upgraded to %s");
        add(Savepoint + ".max_upgrade","Max upgrade reached");
        add(Savepoint + ".unavailable","This savepoint does not offer %s");
        add(Savepoint_Tooltip + ".dimension", "Dimension");
        add(Savepoint_Tooltip + ".owner", "Owner");
        add(Savepoint_Stat + ".hp", "HP");
        add(Savepoint_Stat + ".mp", "MP");
        add(Savepoint_Stat + ".hunger", "Food");
        add(Savepoint_Stat + ".focus", "Focus");
        add(Savepoint_Stat + ".drive", "Drive");

        //Castle Oblivion
        addBlock(ModBlocks.cardDoor, "Card Door");
        addBlock(ModBlocks.structureWall, "Structure Wall");
        addBlock(ModBlocks.risingWater, "Rising Water");
        addItem(ModItems.risingWaterBucket, "Rising Water Bucket");
        addBlock(ModBlocks.castleOblivionWall, "Oblivion Block");
        addBlock(ModBlocks.castleOblivionWallChiseled, "Chiseled Oblivion Block");
        addBlock(ModBlocks.castleOblivionWall2, "Dark Oblivion Block");
        addBlock(ModBlocks.castleOblivionWall3, "Darker Oblivion Block");
        addBlock(ModBlocks.castleOblivionPillar, "Oblivion Pillar");
        addBlock(ModBlocks.castleOblivionStairs, "Oblivion Stairs");
        addBlock(ModBlocks.castleOblivionSlab, "Oblivion Slab");

        //Realm of Darkness
        addBlock(ModBlocks.rodCrackedStone, "Dark Cracked Stone");
        addBlock(ModBlocks.rodSand, "Dark Sand");
        addBlock(ModBlocks.rodStone, "Dark Stone");

        //Gummi
        //Angular
        addTintedBlock(ModBlocks.gummiCubes, "Angular/G-01 (Cube %s)");
        addTintedBlock(ModBlocks.gummiShellCubes, "Angular/Shell-G-01 (Cube %s)");
        addTintedBlock(ModBlocks.gummiDispelCubes, "Angular/Dispel-G-01 (Cube %s)");
        addTintedBlock(ModBlocks.gummiWedges, "Angular/G-02 (Wedge %s)");
        addTintedBlock(ModBlocks.gummiShellWedges, "Angular/Shell-G-02 (Wedge %s)");
        addTintedBlock(ModBlocks.gummiDispelWedges, "Angular/Dispel-G-02 (Wedge %s)");
        addTintedBlock(ModBlocks.gummiPyramids, "Angular/G-03 (Pyramid %s)");
        addTintedBlock(ModBlocks.gummiShellPyramids, "Angular/Shell-G-03 (Pyramid %s)");
        addTintedBlock(ModBlocks.gummiDispelPyramids, "Angular/Dispel-G-03 (Pyramid %s)");
        addTintedBlock(ModBlocks.gummiInnerCorners, "Angular/G-04 (Inner Corner %s)");
        addTintedBlock(ModBlocks.gummiShellInnerCorners, "Angular/Shell-G-04 (Inner Corner %s)");
        addTintedBlock(ModBlocks.gummiDispelInnerCorners, "Angular/Dispel-G-04 (Inner Corner %s)");
        addTintedBlock(ModBlocks.gummiSquarePyramids, "Angular/G-05 (Square Pyramid %s)");
        addTintedBlock(ModBlocks.gummiShellSquarePyramids, "Angular/Shell-G-05 (Square Pyramid %s)");
        addTintedBlock(ModBlocks.gummiDispelSquarePyramids, "Angular/Dispel-G-05 (Square Pyramid %s)");
        addTintedBlock(ModBlocks.gummiSquarePyramidBases, "Angular/G-06 (Square Pyramid Base %s)");
        addTintedBlock(ModBlocks.gummiShellSquarePyramidBases, "Angular/Shell-G-06 (Square Pyramid Base %s)");
        addTintedBlock(ModBlocks.gummiDispelSquarePyramidBases, "Angular/Dispel-G-06 (Square Pyramid Base %s)");
        addTintedBlock(ModBlocks.gummiSquarePyramidTips, "Angular/G-07 (Square Pyramid Tip %s)");
        addTintedBlock(ModBlocks.gummiShellSquarePyramidTips, "Angular/Shell-G-07 (Square Pyramid Tip %s)");
        addTintedBlock(ModBlocks.gummiDispelSquarePyramidTips, "Angular/Dispel-G-07 (Square Pyramid Tip %s)");
        addTintedBlock(ModBlocks.gummiSteepWedgeBases, "Angular/G-08 (Steep Wedge Base %s)");
        addTintedBlock(ModBlocks.gummiShellSteepWedgeBases, "Angular/Shell-G-08 (Steep Wedge Base %s)");
        addTintedBlock(ModBlocks.gummiDispelSteepWedgeBases, "Angular/Dispel-G-08 (Steep Wedge Base %s)");
        addTintedBlock(ModBlocks.gummiSteepWedgeTips, "Angular/G-09 (Steep Wedge Tip %s)");
        addTintedBlock(ModBlocks.gummiShellSteepWedgeTips, "Angular/Shell-G-09 (Steep Wedge Tip %s)");
        addTintedBlock(ModBlocks.gummiDispelSteepWedgeTips, "Angular/Dispel-G-09 (Steep Wedge Tip %s)");
        addTintedBlock(ModBlocks.gummiTriangularPyramids, "Angular/G-10 (Triangular Pyramid %s)");
        addTintedBlock(ModBlocks.gummiShellTriangularPyramids, "Angular/Shell-G-10 (Triangular Pyramid %s)");
        addTintedBlock(ModBlocks.gummiDispelTriangularPyramids, "Angular/Dispel-G-10 (Triangular Pyramid %s)");
        addTintedBlock(ModBlocks.gummiTriangularPyramidBases, "Angular/G-11 (Triangular Pyramid Base %s)");
        addTintedBlock(ModBlocks.gummiShellTriangularPyramidBases, "Angular/Shell-G-11 (Triangular Pyramid Base %s)");
        addTintedBlock(ModBlocks.gummiDispelTriangularPyramidBases, "Angular/Dispel-G-11 (Triangular Pyramid Base %s)");
        addTintedBlock(ModBlocks.gummiTriangularPyramidTips, "Angular/G-12 (Triangular Pyramid Tip %s)");
        addTintedBlock(ModBlocks.gummiShellTriangularPyramidTips, "Angular/Shell-G-12 (Triangular Pyramid Tip %s)");
        addTintedBlock(ModBlocks.gummiDispelTriangularPyramidTips, "Angular/Dispel-G-12 (Triangular Pyramid Tip %s)");
        //Cylindrical
        addTintedBlock(ModBlocks.gummiCylinders, "Cylindrical/G-01 (Cylinder %s)");
        addTintedBlock(ModBlocks.gummiShellCylinders, "Cylindrical/Shell-G-01 (Cylinder %s)");
        addTintedBlock(ModBlocks.gummiDispelCylinders, "Cylindrical/Dispel-G-01 (Cylinder %s)");
        addTintedBlock(ModBlocks.gummiDomes, "Cylindrical/G-02 (Dome %s)");
        addTintedBlock(ModBlocks.gummiShellDomes, "Cylindrical/Shell-G-02 (Dome %s)");
        addTintedBlock(ModBlocks.gummiDispelDomes, "Cylindrical/Dispel-G-02 (Dome %s)");
        addTintedBlock(ModBlocks.gummiCones, "Cylindrical/G-03 (Cone %s)");
        addTintedBlock(ModBlocks.gummiShellCones, "Cylindrical/Shell-G-03 (Cone %s)");
        addTintedBlock(ModBlocks.gummiDispelCones, "Cylindrical/Dispel-G-03 (Cone %s)");
        //Rounded
        addTintedBlock(ModBlocks.gummiPies, "Rounded/G-01 (Pie %s)");
        addTintedBlock(ModBlocks.gummiShellPies, "Rounded/Shell-G-01 (Pie %s)");
        addTintedBlock(ModBlocks.gummiDispelPies, "Rounded/Dispel-G-01 (Pie %s)");
        addTintedBlock(ModBlocks.gummiRoundCorners, "Rounded/G-02 (Round Corner %s)");
        addTintedBlock(ModBlocks.gummiShellRoundCorners, "Rounded/Shell-G-02 (Round Corner %s)");
        addTintedBlock(ModBlocks.gummiDispelRoundCorners, "Rounded/Dispel-G-02 (Round Corner %s)");
        //Cockpits
        addTintedBlock(ModBlocks.gummiBubbleHelms, "Bubble Helm/G (%s)");
        addTintedBlock(ModBlocks.gummiMiniHelms, "Mini Helm/G (%s)");
        //Weapons
        addBlock(ModBlocks.gummiFire, "Fire/G");
        addBlock(ModBlocks.gummiFira, "Fira/G");
        addBlock(ModBlocks.gummiFiraga, "Firaga/G-01");
        addBlock(ModBlocks.gummiFiraga2, "Firaga/G-02");
        addBlock(ModBlocks.gummiBlizzard, "Blizzard/G");
        addBlock(ModBlocks.gummiBlizzara, "Blizzara/G");
        addBlock(ModBlocks.gummiBlizzaga, "Blizzaga/G-01");
        addBlock(ModBlocks.gummiBlizzaga2, "Blizzaga/G-02");
        addBlock(ModBlocks.gummiGravity, "Gravity/G");
        addBlock(ModBlocks.gummiGravira, "Gravira/G");
        addBlock(ModBlocks.gummiGraviga, "Graviga/G-01");
        addBlock(ModBlocks.gummiGraviga2, "Graviga/G-02");
        addBlock(ModBlocks.gummiWater, "Water/G");
        addBlock(ModBlocks.gummiWatera, "Watera/G");
        addBlock(ModBlocks.gummiWaterga, "Waterga/G-01");
        addBlock(ModBlocks.gummiWaterga2, "Waterga/G-02");

        addBlock(ModBlocks.gummiCore, "Core/G");

        //Aeros
        addTintedBlock(ModBlocks.gummiAeroTriangles, "Aero/G-02 (Triangle %s)");
        addTintedBlock(ModBlocks.gummiAeroSquares, "Aero/G-01 (Square %s)");

        //Engines
        addBlock(ModBlocks.gummiVernier, "Vernier/G");
        addBlock(ModBlocks.gummiThruster, "Thruster/G");
        addTintedBlock(ModBlocks.gummiBoosters, "Booster/G %s");
        addTintedBlock(ModBlocks.gummiHolys, "Holy/G %s");
        addTintedBlock(ModBlocks.gummiFlares, "Flare/G %s");
        addTintedBlock(ModBlocks.gummiHastes, "Haste/G %s");

        /**KK stuff**/
        //Abilities
        addAbilityWithDesc(ModAbilities.AUTO_VALOR, "Auto Valor", "Automatically sets the Reaction Command to Valor in a pinch, if Valor Form is usable.");
        addAbilityWithDesc(ModAbilities.AUTO_WISDOM, "Auto Wisdom", "Automatically sets the Reaction Command to Wisdom in a pinch, if Wisdom Form is usable.");
        addAbilityWithDesc(ModAbilities.AUTO_LIMIT, "Auto Limit", "Automatically sets the Reaction Command to Limit in a pinch, if Limit Form is usable.");
        addAbilityWithDesc(ModAbilities.AUTO_MASTER, "Auto Master", "Automatically sets the Reaction Command to Master in a pinch, if Master Form is usable.");
        addAbilityWithDesc(ModAbilities.AUTO_FINAL, "Auto Final", "Automatically sets the Reaction Command to Final in a pinch, if Final Form is usable.");
        addAbilityWithDesc(ModAbilities.FLOWSTEP, "Flowstep", "Right click while using shotlock to airstep to the last targeted entity.");

        addGrowthAbility(ModAbilities.HIGH_JUMP, "Now you can jump really high!", "High Jump LV.1", "High Jump LV.2", "High Jump LV.3", "High Jump MAX");
        addGrowthAbility(ModAbilities.QUICK_RUN, "If you press the action button while running you will sprint.", "Quick Run LV.1", "Quick Run LV.2", "Quick Run LV.3", "Quick Run MAX");
        addGrowthAbility(ModAbilities.DODGE_ROLL, "If you press the action button while walking you will perform a dodge roll.", "Dodge Roll LV.1", "Dodge Roll LV.2", "Dodge Roll LV.3", "Dodge Roll MAX");
        addGrowthAbility(ModAbilities.AERIAL_DODGE, "In the air you can press jump again to double jump.", "Aerial Dodge LV.1", "Aerial Dodge LV.2", "Aerial Dodge LV.3", "Aerial Dodge MAX");
        addGrowthAbility(ModAbilities.GLIDE,"In the air, hold the jump key to glide.", "Glide LV.1", "Glide LV.2", "Glide LV.3", "Glide MAX");
        addAbilityWithDesc(ModAbilities.AIR_SLIDE, "Air slide", "Press the action button while in the air to dash forward. Stack more to increase the effect.");
        addAbilityWithDesc(ModAbilities.WALL_KICK,"Wall Kick", "Air slide into a wall to kick off it and enter flowmotion. Stack more to increase the rebounds.");
        addAbilityWithDesc(ModAbilities.SUPERJUMP, "Superjump", "While in flowmotion, press jump to catapult into the air. Stack more to increase the effect.");
        addAbilityWithDesc(ModAbilities.AERIAL_RECOVERY, "Aerial Recovery", "Quickly regains balance with Jump when knocked down.");
        addAbilityWithDesc(ModAbilities.GUARD, "Guard", "Blocks and shoots back enemy attacks using a parrying action with right click. Not available in Epic Fight combat mode.");
        addAbilityWithDesc(ModAbilities.COUNTERGUARD, "Counterguard", "Counterattacks nearby enemies with Attack while performing Guard.");
        addAbilityWithDesc(ModAbilities.SUPERSLIDE, "Superslide", "While in flowmotion, press the action key to air dash a long distance. Stack more to increase the effect.");

        addAbilityWithDesc(ModAbilities.SCAN, "Scan", "Inspect the target's current HP.");
        addAbilityWithDesc(ModAbilities.ZERO_EXP, "Zero EXP", "Disables the gaining of experience.");
        addAbilityWithDesc(ModAbilities.MP_HASTE, "MP Haste", "Increases MP restoration speed after MP is fully consumed.");
        addAbilityWithDesc(ModAbilities.MP_HASTERA, "MP Hastera", "Increases MP restoration speed even more after MP is fully consumed.");
        addAbilityWithDesc(ModAbilities.MP_HASTEGA, "MP Hastega", "Highly Increases MP restoration speed after MP is fully consumed.");
        addAbilityWithDesc(ModAbilities.MP_RAGE,  "MP Rage", "Restores MP relative to the amount of damage taken.");
        addAbilityWithDesc(ModAbilities.DAMAGE_CONTROL, "Damage Control", "Halve the damage you take when your HP is at 25% or below. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.DAMAGE_DRIVE, "Damage Drive", "Restores the Drive Gauge every time damage is taken. The amount restored to the Drive Gauge is relative to the damage received.");
        addAbilityWithDesc(ModAbilities.DRIVE_BOOST, "Drive Boost", "Allows greater restoration of the Drive Gauge during MP Charge.");
        addAbilityWithDesc(ModAbilities.FORM_BOOST, "Form Boost", "Increases the duration of each Drive Form.");
        addAbilityWithDesc(ModAbilities.FIRE_BOOST, "Fire Boost", "Increases damage done with fire-based attacks.");
        addAbilityWithDesc(ModAbilities.BLIZZARD_BOOST, "Blizzard Boost", "Increases damage done with blizzard-based attacks.");
        addAbilityWithDesc(ModAbilities.WATER_BOOST, "Water Boost", "Increases damage done with water-based attacks.");
        addAbilityWithDesc(ModAbilities.THUNDER_BOOST, "Thunder Boost", "Increases damage done with thunder-based attacks.");
        addAbilityWithDesc(ModAbilities.TREASURE_MAGNET, "Treasure Magnet", "Automatically draw in and collect nearby prizes. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.EXPERIENCE_BOOST, "Experience Boost", "Increases experience gained by 100% when you are at half health or less.");
        addAbilityWithDesc(ModAbilities.ENCOUNTER_PLUS, "Encounter Plus", "Increase the amount of enemies that spawn around you. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.SECOND_CHANCE, "Second Chance", "Ensures 1 HP remains after taking massive damage.");
        addAbilityWithDesc(ModAbilities.ONCE_MORE, "Once More", "Ensures 1 HP remains after taking damage from a combo.");
        addAbilityWithDesc(ModAbilities.LIGHT_AND_DARKNESS, "Light & Darkness", "Has a secret effect");
        addAbilityWithDesc(ModAbilities.SYNCH_BLADE, "Synch Blade", "Equips a weapon in each hand. The ability of the left hand weapon becomes available as well.");
        addAbilityWithDesc(ModAbilities.MP_SAFETY, "MP Safety", "Disable recharging when MP runs out using shortcuts. Except if it's Cure");
        addAbilityWithDesc(ModAbilities.DRIVE_CONVERTER, "Drive Converter", "Increment all Drive Point prizes value");
        addAbilityWithDesc(ModAbilities.FOCUS_CONVERTER, "Focus Converter", "Increment all Focus prizes value.");
        addAbilityWithDesc(ModAbilities.FULL_MP_BLAST, "Full MP Blast", "When your MP is full, increase the power of your first magical ability by 50%. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.WIZARDS_RUSE, "Wizard's Ruse", "Potentially recover HP proportionate to the MP you should expend. Stack the ability to increase the odds.");
        addAbilityWithDesc(ModAbilities.EXTRA_CAST, "Extra Cast", "Allows the use of one last spell before running out of MP.");
        addAbilityWithDesc(ModAbilities.MP_THRIFT, "MP Thrift", "Decrease MP cost by 20%. Stack the ability to increaase the effect.");
        addAbilityWithDesc(ModAbilities.CRITICAL_BOOST, "Critical Boost", "Increases damage dealt by critical hits by 10%. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.JACKPOT, "Jackpot", "Increment the values for HP, MP and Munny prizes. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.LUCKY_STRIKE, "Lucky Strike", "Brings luck, fortune and looting to the wearer, increasing the drop rate of items. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.ITEM_BOOST, "Item Boost", "Increases effect done with healing items on the field by 50%. Equip more to increase the effect.");
        addAbilityWithDesc(ModAbilities.FIRAZA, "Firaza", "Allows the user to get the Firaza reaction command.");
        addAbilityWithDesc(ModAbilities.BLIZZAZA, "Blizzaza", "Allows the user to get the Blizzaza reaction command.");
        addAbilityWithDesc(ModAbilities.WATERZA, "Waterza", "Allows the user to get the Waterza reaction command.");
        addAbilityWithDesc(ModAbilities.THUNDAZA, "Thundaza", "Allows the user to get the Thundaza reaction command.");
        addAbilityWithDesc(ModAbilities.CURAZA, "Curaza", "Allows the user to get the Curaza reaction command.");
        addAbilityWithDesc(ModAbilities.GRAND_MAGIC_HASTE, "Grand Magic Haste", "Gives the user a higher chance to cast an upgraded magic. Stack the ability to increase the chance.");
        addAbilityWithDesc(ModAbilities.GRAND_MAGIC_EXTENDER, "Grand Magic Extender", "Extend the availability period of grand magic commands. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.BERSERK_CHARGE, "Berserk Charge", "Gives the user +2 Strength when in MP recharge. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.LEAF_BRACER, "Leaf Bracer", "Casting Cure on yourself will continue even when attacked.");
        addAbilityWithDesc(ModAbilities.HP_GAIN, "HP Gain", "Restores a bit of HP when a shotlock impacts. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.ENDLESS_MAGIC, "Endless Magic", "Allows the user to reduce the cooldown between magic casts. Stack the ability to increase the effect.");
        addAbilityWithDesc(ModAbilities.DARK_DOMINATION, "Dark Domination", "Allows the user to control Antiform at will.");
        addAbilityWithDesc(ModAbilities.MAGIC_LOCK_ON, "Magic Lock-On", "Allows the user to use some magic at the locked entity's position.");
        addAbilityWithDesc(ModAbilities.COMBO_PLUS, "Combo Plus", "Increases maximum combo by 1 when on the ground. Equip more to enable more combos");
        addAbilityWithDesc(ModAbilities.NEGATIVE_COMBO, "Negative Combo", "Decreases maximum combo on the ground and in midair by 1. Equip more to increase the effect.");
        addAbilityWithDesc(ModAbilities.FINISHING_PLUS, "Finishing Plus", "Unleash successive finishing moves after combos.");
        addAbilityWithDesc(ModAbilities.PROTECT, "Protect", "Absorbs 10% of the damage taken.");
        addAbilityWithDesc(ModAbilities.PROTECTRA, "Protectra", "Absorbs 20% of the damage taken.");
        addAbilityWithDesc(ModAbilities.PROTECTGA, "Protectga", "Absorbs 40% of the damage taken.");


        //Limits
        addLimit(ModLimits.LASER_CIRCLE, "Laser Circle");
        addLimit(ModLimits.LASER_DOME, "Laser Dome");
        addLimit(ModLimits.ARROW_RAIN, "Arrow Rain");
        addLimit(ModLimits.SLOW_THUNDER_TRAIL, "Slow Thunder Trail");
        addLimit(ModLimits.FAST_THUNDER_TRAIL, "Fast Thunder Trail");
        addLimit(ModLimits.FLAME_WHEEL, "Ring of Flames");
        addLimit(ModLimits.FIRE_WALL, "Fire wall");
        addLimit(ModLimits.LANCE_STORM, "Lance Storm");
        addLimit(ModLimits.FALLING_SPEAR, "Fallen Spear");
        addLimit(ModLimits.BERSERK_CLAYMORE, "Berserk Claymore");
        addLimit(ModLimits.POWERUP, "Powerup");
        addLimit(ModLimits.ROCKY_PILLARS, "Rocky Pillars");
        addLimit(ModLimits.ICE_PILLARS, "Icy Pillars");
        addLimit(ModLimits.WATER_TRAIL, "Water Trail");
        addLimit(ModLimits.WATER_WALL, "Water Wall");
        addLimit(ModLimits.CARD_RING, "Card Wall");
        addLimit(ModLimits.SCYTHE_DASH, "Scythe Dash");
        addLimit(ModLimits.PETAL_VOID, "Petal Void");
        addLimit(ModLimits.LIGHT_BARRAGE, "Light Barrage");
        addLimit(ModLimits.ILLUSORY_METEOR, "Illusory Meteor");

        //Shotlocks
        addShotlock(ModShotlocks.RAGNAROK, "Ragnarok");
        addShotlock(ModShotlocks.DARK_VOLLEY, "Dark Volley");
        addShotlock(ModShotlocks.PRISM_RAIN, "Prism Rain");
        addShotlock(ModShotlocks.SONIC_SHADOW, "Sonic Shadow");
        addShotlock(ModShotlocks.ULTIMA_CANNON, "Ultima Cannon");
        addShotlock(ModShotlocks.METEOR_SHOWER, "Meteor Shower");
        addShotlock(ModShotlocks.MULTIVORTEX, "Multivortex");
        addShotlock(ModShotlocks.LIGHTBLOOM, "Lightbloom");
        addShotlock(ModShotlocks.FLAME_SALVO, "Flame Salvo");
        addShotlock(ModShotlocks.ABSOLUTE_ZERO, "Absolute Zero");
        addShotlock(ModShotlocks.THUNDERSTORM, "Thunderstorm");
        addShotlock(ModShotlocks.CHAOS_SNAKE, "Chaos Snake");
        addShotlock(ModShotlocks.BUBBLE_BLASTER, "Bubble Blaster");
        addShotlock(ModShotlocks.BIO_BARRAGE, "Bio Barrage");
        addShotlock(ModShotlocks.PULSE_BOMB, "Pulse Bomb");
        addShotlock(ModShotlocks.PHOTON_CHARGE, "Photon Charge");
        addShotlock(ModShotlocks.LIGHTNING_RAY, "Lightning Ray");

        //Magic
        add(ModMagic.FIRE.get(), "Fire");
        add(ModMagic.FIRA.get(), "Fira");
        add(ModMagic.FIRAGA.get(), "Firaga");
        add(ModMagic.FIRAZA.get(), "Firaza");

        add(ModMagic.BLIZZARD.get(), "Blizzard");
        add(ModMagic.BLIZZARA.get(), "Blizzara");
        add(ModMagic.BLIZZAGA.get(), "Blizzaga");
        add(ModMagic.BLIZZAZA.get(), "Blizzaza");

        add(ModMagic.WATER.get(), "Water");
        add(ModMagic.WATERA.get(), "Watera");
        add(ModMagic.WATERGA.get(), "Waterga");
        add(ModMagic.WATERZA.get(), "Waterza");

        add(ModMagic.THUNDER.get(), "Thunder");
        add(ModMagic.THUNDARA.get(), "Thundara");
        add(ModMagic.THUNDAGA.get(), "Thundaga");
        add(ModMagic.THUNDAZA.get(), "Thundaza");

        add(ModMagic.CURE.get(), "Cure");
        add(ModMagic.CURA.get(), "Cura");
        add(ModMagic.CURAGA.get(), "Curaga");
        add(ModMagic.CURAZA.get(), "Curaza");

        add(ModMagic.AERO_SHIELD.get(), "Aero Shield");
        add(ModMagic.AERORA_SHIELD.get(), "Aerora Shield");
        add(ModMagic.AEROGA_SHIELD.get(), "Aeroga Shield");
        add(ModMagic.AERO.get(), "Aero");
        add(ModMagic.AERORA.get(), "Aerora");
        add(ModMagic.AEROGA.get(), "Aeroga");

        add(ModMagic.MAGNET.get(), "Magnet");
        add(ModMagic.MAGNERA.get(), "Magnera");
        add(ModMagic.MAGNEGA.get(), "Magnega");

        add(ModMagic.REFLECT.get(), "Reflect");
        add(ModMagic.REFLERA.get(), "Reflera");
        add(ModMagic.REFLEGA.get(), "Reflega");

        add(ModMagic.GRAVITY.get(), "Gravity");
        add(ModMagic.GRAVIRA.get(), "Gravira");
        add(ModMagic.GRAVIGA.get(), "Graviga");

        add(ModMagic.STOP.get(), "Stop");
        add(ModMagic.STOPRA.get(), "Stopra");
        add(ModMagic.STOPGA.get(), "Stopga");

        add(ModMagic.ZERO_GRAVITY.get(), "Zero Gravity");
        add(ModMagic.ZERO_GRAVIRA.get(), "Zero Gravira");
        add(ModMagic.ZERO_GRAVIGA.get(), "Zero Graviga");

        add(ModMagic.DARK_FIRAGA.get(),"Dark Firaga");
        add(ModMagic.TRIPLE_FIRAGA.get(),"Triple Firaga");
        add(ModMagic.CRAWLING_FIRAGA.get(),"Crawling Firaga");
        add(ModMagic.FISSION_FIRAGA.get(),"Fission Firaga");
        add(ModMagic.FIRAGA_BURST.get(),"Firaga Burst");
        add(ModMagic.FIRE_BARRIER.get(),"Fire Barrier");
        add(ModMagic.FIRA_BARRIER.get(),"Fira Barrier");
        add(ModMagic.FIRAGA_BARRIER.get(),"Firaga Barrier");
        add(ModMagic.RAGING_STORM.get(),"Raging Storm");
        add(ModMagic.STRIKE_RAID.get(),"Strike Raid");
        add(ModMagic.IGNITE.get(),"Ignite");

        add(ModMagic.TRIPLE_BLIZZAGA.get(),"Triple Blizzaga");
        add(ModMagic.DEEP_FREEZE.get(),"Deep Freeze");
        add(ModMagic.GLACIER.get(),"Glacier");
        add(ModMagic.ICE_BARRAGE.get(),"Ice Barrage");

        add(ModMagic.THUNDAGA_SHOT.get(),"Thundaga Shot");
        add(ModMagic.TRIPLE_PLASMA.get(),"Triple Plasma");

        add(ModMagic.BLACKOUT.get(),"Blackout");
        add(ModMagic.POISON.get(),"Poison");

        add(ModMagic.BALLOON.get(), "Balloon");
        add(ModMagic.BALLOONRA.get(), "Balloonra");
        add(ModMagic.BALLOONGA.get(), "Balloonga");

        add(ModMagic.SPARK.get(), "Spark");
        add(ModMagic.SPARKRA.get(), "Sparkra");
        add(ModMagic.SPARKGA.get(), "Sparkga");

        add(ModMagic.MINE_SHIELD.get(), "Mine Shield");
        add(ModMagic.MINE_SQUARE.get(), "Mine Square");
        add(ModMagic.SEEKER_MINE.get(), "Seeker Mine");

        add(ModMagic.WARP.get(),"Warp");
        add(ModMagic.FAITH.get(),"Faith");
        add(ModMagic.ESUNA.get(),"Esuna");
        add(ModMagic.CONFUSE.get(),"Confuse");
        add(ModMagic.BIND.get(),"Bind");
        add(ModMagic.MINI.get(),"Mini");
        add(ModMagic.SLOW.get(),"Slow");

        //Drive Forms
        addDriveForm(ModDriveForms.VALOR, "Valor");
        addDriveForm(ModDriveForms.WISDOM, "Wisdom");
        addDriveForm(ModDriveForms.LIMIT, "Limit");
        addDriveForm(ModDriveForms.MASTER, "Master");
        addDriveForm(ModDriveForms.FINAL, "Final");
        addDriveForm(ModDriveForms.ANTI, "Antiform");

        //Reaction Commands
        addReactionCommand(ModReactionCommands.AUTO_VALOR, "Auto Valor");
        addReactionCommand(ModReactionCommands.AUTO_WISDOM, "Auto Wisdom");
        addReactionCommand(ModReactionCommands.AUTO_LIMIT, "Auto Limit");
        addReactionCommand(ModReactionCommands.AUTO_MASTER, "Auto Master");
        addReactionCommand(ModReactionCommands.AUTO_FINAL, "Auto Final");
        addReactionCommand(ModReactionCommands.RAID, "Raid");
        addReactionCommand(ModReactionCommands.JUDGMENT, "Judgment");
        addReactionCommand(ModReactionCommands.SAVE, "Save");
        addReactionCommand(ModReactionCommands.LAUNCH, "Take Off");
        addReactionCommand(ModReactionCommands.LAND, "Land");
        addReactionCommand(ModReactionCommands.REVERSAL, "Reversal");

        /**Items**/
        //Cards
        add("item.mapcard.prefix", "(%s) %s");
        addItem(ModItems.tranquilDarkness, "Tranquil Darkness", "A room where only a few Heartless appear.");
        addItem(ModItems.teemingDarkness, "Teeming Darkness", "A room where many Heartless appear. Enemies often drop enemy cards in this room.");
        addItem(ModItems.feebleDarkness, "Feeble Darkness", "A room where Heartless with weak cards appear.");
        addItem(ModItems.almightyDarkness, "Almighty Darkness", "A room where Heartless with strong cards appear. Enemies often drop enemy cards in this room.");
        addItem(ModItems.sleepingDarkness, "Sleeping Darkness", "A room where Heartless are drowsy and easy to ambush.");
        addItem(ModItems.loomingDarkness, "Looming Darkness", "A room where Heartless attack relentlessly. Enemies often drop enemy cards in this room.");
        addItem(ModItems.whiteRoom, "White Room", "A room where only White Mushrooms appear. What happens when you defeat White Mushrooms?");
        addItem(ModItems.blackRoom, "Black Room", "A room where only Black Fungi appear. What happens when you defeat Black Fungi? ");
        addItem(ModItems.bottomlessDarkness, "Bottomless Darkness", "A pitch-dark room where many Heartless appear.");
        addItem(ModItems.rouletteRoom, "Roulette Room", "A room where victory often leads to Roulette Bonuses.");
        addItem(ModItems.martialWaking, "Martial Waking", "A room where attacks are more effective.");
        addItem(ModItems.sorcerousWaking, "Sorcerous Waking", "A room where spells are more effective.");
        addItem(ModItems.alchemicWaking, "Alchemic Waking", "A room where items are more effective.");
        addItem(ModItems.stagnantSpace, "Stagnant Space", "A room where the Heartless move slowly.");
        addItem(ModItems.weightlessSpace, "Weightless Space", "A room where gravity feels weaker.");
        addItem(ModItems.calmBounty, "Calm Bounty", "A room containing treasure.");
        addItem(ModItems.guardedTrove, "Guarded Trove", "A room where treasure is guarded by Heartless.");
        addItem(ModItems.falseBounty, "False Bounty", "A room where only one treasure chest is real. Opening a fake chest leads to battle with Heartless.");
        addItem(ModItems.momentsReprieve, "Moment's Reprieve", "A room where you can save your progress. No Heartless.");
        addItem(ModItems.minglingWorlds, "Mingling Worlds", "A room where anything could happen.");
        addItem(ModItems.moogleRoom, "Moogle Room", "A room where you can trade cards at the Moogle Shop.");
        addItem(ModItems.prosperousRepository, "Prosperous Repository", "A room containing ores.");
        addItem(ModItems.treacherousRepository, "Treacherous Repository", "A room where ores are guarded by Heartless.");
        addItem(ModItems.reposefulGrove, "Reposeful Grove", "A room where peaceful mobs appear.");

        addItem(ModItems.keyOfBeginnings, "Key of Beginnings", "A room where untold stories unfold.");
        addItem(ModItems.keyOfGuidance, "Key of Guidance", "A room where untold stories unfold.");
        addItem(ModItems.keyToTruth, "Key to Truth", "A room where untold stories unfold.");
        addItem(ModItems.keyToRewards, "Key to Rewards", "Allows access to a secret room with rare cards and sleights.");

        addItem(ModItems.redCardPack, "Red card pack", "A pack of 5 red Map Cards, open to reveal them.");
        addItem(ModItems.greenCardPack, "Green card pack", "A pack of 5 green Map Cards, open to reveal them.");
        addItem(ModItems.blueCardPack, "Blue card pack", "A pack of 5 blue Map Cards, open to reveal them.");
        addItem(ModItems.randomCardPack, "Random card pack", "A pack of 5 Map Cards of any color, open to reveal them.");
        addItem(ModItems.rouletteBonus, "Roulette Bonus", "Grants a random Map Card through a roulette.");

        addItem(ModItems.emptyCard,"Empty Card");
        addItem(ModItems.plainsCard,"Plains Card");
        addItem(ModItems.theNetherCard,"The Nether Card");
        addItem(ModItems.theEndCard,"The End Card");
        addItem(ModItems.castleOblivionCard,"Castle Oblivion Card");
        addItem(ModItems.oceanCard,"Ocean Card");
        addItem(ModItems.desertCard,"Desert Card");
        addItem(ModItems.snowyCard,"Snowy Card");
        addItem(ModItems.badlandsCard,"Badlands Card");
        addItem(ModItems.swampCard,"Swamp Card");
        addItem(ModItems.caveCard,"Cave Card");
        addItem(ModItems.mushroomFieldsCard,"Mushroom Fields Card");
        addItem(ModItems.forestCard,"Forest Card");
        addItem(ModItems.jungleCard,"Jungle Card");

        addItem(ModItems.plainsMemory,"Plains Memory");
        addItem(ModItems.desertMemory,"Desert Memory");

        //Materials
        addItem(ModItems.blazing_shard, "Blazing Shard");
        addItem(ModItems.blazing_stone, "Blazing Stone");
        addItem(ModItems.blazing_gem, "Blazing Gem");
        addItem(ModItems.blazing_crystal, "Blazing Crystal");

        addItem(ModItems.soothing_shard, "Soothing Shard");
        addItem(ModItems.soothing_stone, "Soothing Stone");
        addItem(ModItems.soothing_gem, "Soothing Gem");
        addItem(ModItems.soothing_crystal, "Soothing Crystal");

        addItem(ModItems.writhing_shard, "Writhing Shard");
        addItem(ModItems.writhing_stone, "Writhing Stone");
        addItem(ModItems.writhing_gem, "Writhing Gem");
        addItem(ModItems.writhing_crystal, "Writhing Crystal");

        addItem(ModItems.betwixt_shard, "Betwixt Shard");
        addItem(ModItems.betwixt_stone, "Betwixt Stone");
        addItem(ModItems.betwixt_gem, "Betwixt Gem");
        addItem(ModItems.betwixt_crystal, "Betwixt Crystal");

        addItem(ModItems.wellspring_shard, "Wellspring Shard");
        addItem(ModItems.wellspring_stone, "Wellspring Stone");
        addItem(ModItems.wellspring_gem, "Wellspring Gem");
        addItem(ModItems.wellspring_crystal, "Wellspring Crystal");

        addItem(ModItems.frost_shard, "Frost Shard");
        addItem(ModItems.frost_stone, "Frost Stone");
        addItem(ModItems.frost_gem, "Frost Gem");
        addItem(ModItems.frost_crystal, "Frost Crystal");

        addItem(ModItems.lightning_shard, "Lightning Shard");
        addItem(ModItems.lightning_stone, "Lightning Stone");
        addItem(ModItems.lightning_gem, "Lightning Gem");
        addItem(ModItems.lightning_crystal, "Lightning Crystal");

        addItem(ModItems.lucid_shard, "Lucid Shard");
        addItem(ModItems.lucid_stone, "Lucid Stone");
        addItem(ModItems.lucid_gem, "Lucid Gem");
        addItem(ModItems.lucid_crystal, "Lucid Crystal");

        addItem(ModItems.hungry_shard, "Hungry Shard");
        addItem(ModItems.hungry_stone, "Hungry Stone");
        addItem(ModItems.hungry_gem, "Hungry Gem");
        addItem(ModItems.hungry_crystal, "Hungry Crystal");

        addItem(ModItems.twilight_shard, "Twilight Shard");
        addItem(ModItems.twilight_stone, "Twilight Stone");
        addItem(ModItems.twilight_gem, "Twilight Gem");
        addItem(ModItems.twilight_crystal, "Twilight Crystal");

        addItem(ModItems.mythril_shard, "Mythril Shard");
        addItem(ModItems.mythril_stone, "Mythril Stone");
        addItem(ModItems.mythril_gem, "Mythril Gem");
        addItem(ModItems.mythril_crystal, "Mythril Crystal");

        addItem(ModItems.tranquility_shard, "Tranquility Shard");
        addItem(ModItems.tranquility_stone, "Tranquility Stone");
        addItem(ModItems.tranquility_gem, "Tranquility Gem");
        addItem(ModItems.tranquility_crystal, "Tranquility Crystal");

        addItem(ModItems.sinister_shard, "Sinister Shard");
        addItem(ModItems.sinister_stone, "Sinister Stone");
        addItem(ModItems.sinister_gem, "Sinister Gem");
        addItem(ModItems.sinister_crystal, "Sinister Crystal");

        addItem(ModItems.stormy_shard, "Stormy Shard");
        addItem(ModItems.stormy_stone, "Stormy Stone");
        addItem(ModItems.stormy_gem, "Stormy Gem");
        addItem(ModItems.stormy_crystal, "Stormy Crystal");

        addItem(ModItems.remembrance_shard, "Remembrance Shard");
        addItem(ModItems.remembrance_stone, "Remembrance Stone");
        addItem(ModItems.remembrance_gem, "Remembrance Gem");
        addItem(ModItems.remembrance_crystal, "Remembrance Crystal");

        addItem(ModItems.pulsing_shard, "Pulsing Shard");
        addItem(ModItems.pulsing_stone, "Pulsing Stone");
        addItem(ModItems.pulsing_gem, "Pulsing Gem");
        addItem(ModItems.pulsing_crystal, "Pulsing Crystal");

        addItem(ModItems.orichalcum, "Orichalcum");
        addItem(ModItems.orichalcumplus, "Orichalcum+");
        addItem(ModItems.lost_illusion, "Lost Illusion");
        addItem(ModItems.manifest_illusion, "Manifest Illusion");

        addItem(ModItems.fluorite, "Fluorite");
        addItem(ModItems.damascus, "Damascus");
        addItem(ModItems.adamantite, "Adamantite");
        addItem(ModItems.electrum, "Electrum");
        addItem(ModItems.evanescent_crystal, "Evanescent Crystal");
        addItem(ModItems.illusory_crystal, "Illusory Crystal");

        addItem(ModItems.gummiMeteorFragment, "Gummi Fragment");
        addItem(ModItems.memoryFromAnotherSelf, "Memory from Another Self");
        addItem(ModItems.gummiShipBlueprint, "Gummi Blueprint");
        addItem(ModItems.gummiShipBlueprintCreative, "Gummi Blueprint (Creative)");
        addItem(ModItems.gummiPhone, "Gummiphone");
        addItem(ModItems.gummiCostLimitChip, "Cost limit upgrade chip");
        add("kingdomkeys.gummi.com_chip.desc","Put in a Gummi Hangar to raise its Cost Upgrade Limit. Each hangar size can hold one more");

        //Keyblades
        addItem(ModItems.abaddonPlasma, "Abaddon Plasma");
        addItem(ModItems.abyssalTide, "Abyssal Tide");
        addItem(ModItems.acedsKeyblade, "Aced's Keyblade");
        addItem(ModItems.adventRed, "Advent Red");
        addItem(ModItems.allForOne, "All For One");
        addItem(ModItems.astralBlast, "Astral Blast");
        addItem(ModItems.aubade, "Aubade");
        addItem(ModItems.avasKeyblade, "Ava's Keyblade");
        addItem(ModItems.bondOfFlame, "Bond Of Flame");
        addItem(ModItems.bondOfTheBlaze, "Bond of the Blaze");
        addItem(ModItems.braveheart, "Braveheart");
        addItem(ModItems.brightcrest, "Brightcrest");
        addItem(ModItems.chaosRipper, "Chaos Ripper");
        addItem(ModItems.circleOfLife, "Circle Of Life");
        addItem(ModItems.classicTone, "Classic Tone");
        addItem(ModItems.counterpoint, "Counterpoint");
        addItem(ModItems.crabclaw, "Crabclaw");
        addItem(ModItems.crownOfGuilt, "Crown Of Guilt");
        addItem(ModItems.crystalSnow, "Crystal Snow");
        addItem(ModItems.darkerThanDark, "Darker Than Dark");
        addItem(ModItems.darkgnaw, "Darkgnaw");
        addItem(ModItems.dawnTillDusk, "Dawn Till Dusk");
        addItem(ModItems.deadOfNight, "Dead of Night");
        addItem(ModItems.decisivePumpkin, "Decisive Pumpkin");
        addItem(ModItems.destinysEmbrace, "Destiny's Embrace");
        addItem(ModItems.diamondDust, "Diamond Dust");
        addItem(ModItems.divewing, "Divewing");
        addItem(ModItems.divineRose, "Divine Rose");
        addItem(ModItems.dualDisc, "Dual Disc");
        addItem(ModItems.earthshaker, "Earthshaker");
        addItem(ModItems.elementalEncoder, "Elemental Encoder");
        addItem(ModItems.endOfPain, "End Of Pain");
        addItem(ModItems.endsOfTheEarth, "Ends Of The Earth");
        addItem(ModItems.everAfter, "Ever After");
        addItem(ModItems.fairyHarp, "Fairy Harp");
        addItem(ModItems.fairyStars, "Fairy Stars");
        addItem(ModItems.fatalCrest, "Fatal Crest");
        addItem(ModItems.favoriteDeputy, "Favorite Deputy");
        addItem(ModItems.fenrir, "Fenrir");
        addItem(ModItems.ferrisGear, "Ferris Gear");
        addItem(ModItems.followTheWind, "Follow the Wind");
        addItem(ModItems.frolicFlame, "Frolic Flame");
        addItem(ModItems.glimpseOfDarkness, "Glimpse Of Darkness");
        addItem(ModItems.grandChef, "Grand Chef");
        addItem(ModItems.guardianBell, "Guardian Bell");
        addItem(ModItems.guardianSoul, "Guardian Soul");
        addItem(ModItems.gulasKeyblade, "Gula's Keyblade");
        addItem(ModItems.gullWing, "Gull Wing");
        addItem(ModItems.happyGear, "Happy Gear");
        addItem(ModItems.herosCrest, "Hero's Crest");
        addItem(ModItems.herosOrigin, "Hero's Origin");
        addItem(ModItems.hiddenDragon, "Hidden Dragon");
        addItem(ModItems.hunnySpout, "Hunny Spout");
        addItem(ModItems.hyperdrive, "Hyperdrive");
        addItem(ModItems.incompleteKiblade, "Incomplete \u03c7-Blade");
        addItem(ModItems.invisKeyblade, "Invi's Keyblade");
        addItem(ModItems.irasKeyblade, "Ira's Keyblade");
        addItem(ModItems.jungleKing, "Jungle King");
        addItem(ModItems.keybladeOfPeoplesHearts, "Keyblade Of People's Hearts");
        addItem(ModItems.kiblade, "\u03c7-Blade");
        addItem(ModItems.kingdomKey, "Kingdom Key");
        addItem(ModItems.kingdomKeyD, "Kingdom Key D");
        addItem(ModItems.kingdomKeyN, "Kingdom Key Nightmare");
        addItem(ModItems.knockoutPunch, "Knockout Punch");
        addItem(ModItems.ladyLuck, "Lady Luck");
        addItem(ModItems.leviathan, "Leviathan");
        addItem(ModItems.lionheart, "Lionheart");
        addItem(ModItems.longNight, "Long Night");
        addItem(ModItems.lostMemory, "Lost Memory");
        addItem(ModItems.lunarEclipse, "Lunar Eclipse");
        addItem(ModItems.markOfAHero, "Mark Of A Hero");
        addItem(ModItems.mastersDefender, "Master's Defender");
        addItem(ModItems.maverickFlare, "Maverick Flare");
        addItem(ModItems.metalChocobo, "Metal Chocobo");
        addItem(ModItems.midnightBlue, "Midnight Blue");
        addItem(ModItems.midnightRoar, "Midnight Roar");
        addItem(ModItems.mirageSplit, "Mirage Split");
        addItem(ModItems.missingAche, "Missing Ache");
        addItem(ModItems.monochrome, "Monochrome");
        addItem(ModItems.moogleOGlory, "Moogle O' Glory");
        addItem(ModItems.mysteriousAbyss, "Mysterious Abyss");
        addItem(ModItems.nanoGear, "Nano Gear");
        addItem(ModItems.nightmaresEnd, "Nightmare's End");
        addItem(ModItems.nightmaresEndAndMirageSplit, "Combined Keyblade");
        addItem(ModItems.noName, "The Gazing Eye");
        addItem(ModItems.noNameBBS, "No Name");
        addItem(ModItems.oathkeeper, "Oathkeeper");
        addItem(ModItems.oblivion, "Oblivion");
        addItem(ModItems.oceansRage, "Ocean's Rage");
        addItem(ModItems.olympia, "Olympia");
        addItem(ModItems.omegaWeapon, "Omega Weapon");
        addItem(ModItems.ominousBlight, "Ominous Blight");
        addItem(ModItems.oneWingedAngel, "One Winged Angel");
        addItem(ModItems.painOfSolitude, "Pain Of Solitude");
        addItem(ModItems.phantomGreen, "Phantom Green");
        addItem(ModItems.photonDebugger, "Photon Debugger");
        addItem(ModItems.pixiePetal, "Pixie Petal");
        addItem(ModItems.pumpkinhead, "Pumpkinhead");
        addItem(ModItems.rainfell, "Rainfell");
        addItem(ModItems.rejectionOfFate, "Rejection Of Fate");
        addItem(ModItems.royalRadiance, "Royal Radiance");
        addItem(ModItems.rumblingRose, "Rumbling Rose");
        addItem(ModItems.shootingStar, "Shooting Star");
        addItem(ModItems.signOfInnocence, "Sign Of Innocence");
        addItem(ModItems.silentDirge, "Silent Dirge");
        addItem(ModItems.skullNoise, "Skull Noise");
        addItem(ModItems.sleepingLion, "Sleeping Lion");
        addItem(ModItems.soulEater, "Soul Eater");
        addItem(ModItems.spellbinder, "Spellbinder");
        addItem(ModItems.starCluster, "Star Cluster");
        addItem(ModItems.starSeeker, "Star Seeker");
        addItem(ModItems.starlight, "Starlight");
        addItem(ModItems.stormfall, "Stormfall");
        addItem(ModItems.strokeOfMidnight, "Stroke Of Midnight");
        addItem(ModItems.sweetDreams, "Sweet Dreams");
        addItem(ModItems.sweetMemories, "Sweet Memories");
        addItem(ModItems.sweetstack, "Sweetstack");
        addItem(ModItems.threeWishes, "Three Wishes");
        addItem(ModItems.totalEclipse, "Total Eclipse");
        addItem(ModItems.treasureTrove, "Treasure Trove");
        addItem(ModItems.trueLightsFlight, "True Light's Flight");
        addItem(ModItems.twilightBlaze, "Twilight Blaze");
        addItem(ModItems.twoBecomeOne, "Two Become One");
        addItem(ModItems.ultimaWeaponBBS, "Ultima Weapon (BBS)");
        addItem(ModItems.ultimaWeaponDDD, "Ultima Weapon (DDD)");
        addItem(ModItems.ultimaWeaponKH1, "Ultima Weapon (KH1)");
        addItem(ModItems.ultimaWeaponKH2, "Ultima Weapon (KH2)");
        addItem(ModItems.ultimaWeaponKH3, "Ultima Weapon (KH3)");
        addItem(ModItems.umbrella, "Umbrella");
        addItem(ModItems.unbound, "Unbound");
        addItem(ModItems.victoryLine, "Victory Line");
        addItem(ModItems.voidGear, "Void Gear");
        addItem(ModItems.voidGearRemnant, "Void Gear Remnant");
        addItem(ModItems.waytotheDawn, "Way to the Dawn");
        addItem(ModItems.waywardWind, "Wayward Wind");
        addItem(ModItems.wheelOfFate, "Wheel of Fate");
        addItem(ModItems.winnersProof, "Winner's Proof");
        addItem(ModItems.wishingLamp, "Wishing Lamp");
        addItem(ModItems.wishingStar, "Wishing Star");
        addItem(ModItems.woodenKeyblade, "Wooden Keyblade");
        addItem(ModItems.woodenStick, "Wooden Stick");
        addItem(ModItems.youngXehanortsKeyblade, "Young Xehanort's Keyblade");
        addItem(ModItems.zeroOne, "Zero/One");
        addItem(ModItems.dreamSword, "Dream Sword");
        addItem(ModItems.dreamStaff, "Dream Staff");
        addItem(ModItems.dreamShield, "Dream Shield");
        addItem(ModItems.struggleSword, "Struggle Sword");
        addItem(ModItems.struggleWand, "Struggle Wand");
        addItem(ModItems.struggleHammer, "Struggle Hammer");
        addItem(ModItems.k111, "K111");
        addItem(ModItems.retribution, "Retribution");

        //Keychains
        addItem(ModItems.abaddonPlasmaChain, "Abaddon Plasma Chain");
        addItem(ModItems.abyssalTideChain, "Abyssal Tide Chain");
        addItem(ModItems.acedsKeybladeChain, "Aced's Keyblade Chain");
        addItem(ModItems.adventRedChain, "Advent Red Chain");
        addItem(ModItems.allForOneChain, "All For One Chain");
        addItem(ModItems.astralBlastChain, "Astral Blast Chain");
        addItem(ModItems.aubadeChain, "Aubade Chain");
        addItem(ModItems.avasKeybladeChain, "Ava's Keyblade Chain");
        addItem(ModItems.bondOfFlameChain, "Bond Of Flame Chain");
        addItem(ModItems.bondOfTheBlazeChain, "Bond of the Blaze Chain");
        addItem(ModItems.braveheartChain, "Braveheart Chain");
        addItem(ModItems.brightcrestChain, "Brightcrest Chain");
        addItem(ModItems.chaosRipperChain, "Chaos Ripper Chain");
        addItem(ModItems.circleOfLifeChain, "Circle Of Life Chain");
        addItem(ModItems.classicToneChain, "Classic Tone Chain");
        addItem(ModItems.counterpointChain, "Counterpoint Chain");
        addItem(ModItems.crabclawChain, "Crabclaw Chain");
        addItem(ModItems.crownOfGuiltChain, "Crown Of Guilt Chain");
        addItem(ModItems.crystalSnowChain, "Crystal Snow Chain");
        addItem(ModItems.darkerThanDarkChain, "Darker Than Dark Chain");
        addItem(ModItems.darkgnawChain, "Darkgnaw Chain");
        addItem(ModItems.dawnTillDuskChain, "Dawn Till Dusk Chain");
        addItem(ModItems.deadOfNightChain, "Dead of Night Chain");
        addItem(ModItems.decisivePumpkinChain, "Decisive Pumpkin Chain");
        addItem(ModItems.destinysEmbraceChain, "Destiny's Embrace Chain");
        addItem(ModItems.diamondDustChain, "Diamond Dust Chain");
        addItem(ModItems.divewingChain, "Divewing Chain");
        addItem(ModItems.divineRoseChain, "Divine Rose Chain");
        addItem(ModItems.dualDiscChain, "Dual Disc Chain");
        addItem(ModItems.earthshakerChain, "Earthshaker Chain");
        addItem(ModItems.elementalEncoderChain, "Elemental Encoder Chain");
        addItem(ModItems.endOfPainChain, "End Of Pain Chain");
        addItem(ModItems.endsOfTheEarthChain, "Ends Of The Earth Chain");
        addItem(ModItems.everAfterChain, "Ever After Chain");
        addItem(ModItems.fairyHarpChain, "Fairy Harp Chain");
        addItem(ModItems.fairyStarsChain, "Fairy Stars Chain");
        addItem(ModItems.fatalCrestChain, "Fatal Crest Chain");
        addItem(ModItems.favoriteDeputyChain, "Favorite Deputy Chain");
        addItem(ModItems.fenrirChain, "Fenrir Chain");
        addItem(ModItems.ferrisGearChain, "Ferris Gear Chain");
        addItem(ModItems.followTheWindChain, "Follow The Wind Chain");
        addItem(ModItems.frolicFlameChain, "Frolic Flame Chain");
        addItem(ModItems.glimpseOfDarknessChain, "Glimpse Of Darkness Chain");
        addItem(ModItems.grandChefChain, "Grand Chef Chain");
        addItem(ModItems.guardianBellChain, "Guardian Bell Chain");
        addItem(ModItems.guardianSoulChain, "Guardian Soul Chain");
        addItem(ModItems.gulasKeybladeChain, "Gula's Keyblade Chain");
        addItem(ModItems.gullWingChain, "Gull Wing Chain");
        addItem(ModItems.happyGearChain, "Happy Gear Chain");
        addItem(ModItems.herosCrestChain, "Hero's Crest Chain");
        addItem(ModItems.herosOriginChain, "Hero's Origin Chain");
        addItem(ModItems.hiddenDragonChain, "Hidden Dragon Chain");
        addItem(ModItems.hunnySpoutChain, "Hunny Spout Chain");
        addItem(ModItems.hyperdriveChain, "Hyperdrive Chain");
        addItem(ModItems.incompleteKibladeChain, "Incomplete \u03c7-Blade Chain");
        addItem(ModItems.invisKeybladeChain, "Invi's Keyblade Chain");
        addItem(ModItems.irasKeybladeChain, "Ira's Keyblade Chain");
        addItem(ModItems.jungleKingChain, "Jungle King Chain");
        addItem(ModItems.keybladeOfPeoplesHeartsChain, "Keyblade Of People's Hearts Chain");
        addItem(ModItems.kibladeChain, "\u03c7-Blade Chain");
        addItem(ModItems.kingdomKeyChain, "Kingdom Key Chain");
        addItem(ModItems.kingdomKeyDChain, "Kingdom Key D Chain");
        addItem(ModItems.kingdomKeyNChain, "Kingdom Key N Chain");
        addItem(ModItems.knockoutPunchChain, "Knockout Punch Chain");
        addItem(ModItems.ladyLuckChain, "Lady Luck Chain");
        addItem(ModItems.leviathanChain, "Leviathan Chain");
        addItem(ModItems.lionheartChain, "Lionheart Chain");
        addItem(ModItems.longNightChain, "Long Night Chain");
        addItem(ModItems.lostMemoryChain, "Lost Memory Chain");
        addItem(ModItems.lunarEclipseChain, "Lunar Eclipse Chain");
        addItem(ModItems.markOfAHeroChain, "Mark Of A Hero Chain");
        addItem(ModItems.mastersDefenderChain, "Master's Defender Chain");
        addItem(ModItems.maverickFlareChain, "Maverick Flare Chain");
        addItem(ModItems.metalChocoboChain, "Metal Chocobo Chain");
        addItem(ModItems.midnightBlueChain, "Midnight Blue Chain");
        addItem(ModItems.midnightRoarChain, "Midnight Roar Chain");
        addItem(ModItems.mirageSplitChain, "Mirage Split Chain");
        addItem(ModItems.missingAcheChain, "Missing Ache Chain");
        addItem(ModItems.monochromeChain, "Monochrome Chain");
        addItem(ModItems.moogleOGloryChain, "Moogle O' Glory Chain");
        addItem(ModItems.mysteriousAbyssChain, "Mysterious Abyss Chain");
        addItem(ModItems.nanoGearChain, "Nano Gear Chain");
        addItem(ModItems.nightmaresEndChain, "Nightmare's End Chain");
        addItem(ModItems.nightmaresEndAndMirageSplitChain, "Combined Keyblade Chain");
        addItem(ModItems.noNameChain, "The Gazing Eye Chain");
        addItem(ModItems.noNameBBSChain, "No Name Chain");
        addItem(ModItems.oathkeeperChain, "Oathkeeper Chain");
        addItem(ModItems.oblivionChain, "Oblivion Chain");
        addItem(ModItems.oceansRageChain, "Ocean's Rage Chain");
        addItem(ModItems.olympiaChain, "Olympia Chain");
        addItem(ModItems.omegaWeaponChain, "Omega Weapon Chain");
        addItem(ModItems.ominousBlightChain, "Ominous Blight Chain");
        addItem(ModItems.oneWingedAngelChain, "One Winged Angel Chain");
        addItem(ModItems.painOfSolitudeChain, "Pain Of Solitude Chain");
        addItem(ModItems.phantomGreenChain, "Phantom Green Chain");
        addItem(ModItems.photonDebuggerChain, "Photon Debugger Chain");
        addItem(ModItems.pixiePetalChain, "Pixie Petal Chain");
        addItem(ModItems.pumpkinheadChain, "Pumpkinhead Chain");
        addItem(ModItems.rainfellChain, "Rainfell Chain");
        addItem(ModItems.rejectionOfFateChain, "Rejection Of Fate Chain");
        addItem(ModItems.royalRadianceChain, "Royal Radiance Chain");
        addItem(ModItems.rumblingRoseChain, "Rumbling Rose Chain");
        addItem(ModItems.shootingStarChain, "Shooting Star Chain");
        addItem(ModItems.signOfInnocenceChain, "Sign Of Innocence Chain");
        addItem(ModItems.silentDirgeChain, "Silent Dirge Chain");
        addItem(ModItems.skullNoiseChain, "Skull Noise Chain");
        addItem(ModItems.sleepingLionChain, "Sleeping Lion Chain");
        addItem(ModItems.soulEaterChain, "Soul Eater Chain");
        addItem(ModItems.spellbinderChain, "Spellbinder Chain");
        addItem(ModItems.starClusterChain, "Star Cluster Chain");
        addItem(ModItems.starSeekerChain, "Star Seeker Chain");
        addItem(ModItems.starlightChain, "Starlight Chain");
        addItem(ModItems.stormfallChain, "Stormfall Chain");
        addItem(ModItems.strokeOfMidnightChain, "Stroke Of Midnight Chain");
        addItem(ModItems.sweetDreamsChain, "Sweet Dreams Chain");
        addItem(ModItems.sweetMemoriesChain, "Sweet Memories Chain");
        addItem(ModItems.sweetstackChain, "Sweetstack Chain");
        addItem(ModItems.threeWishesChain, "Three Wishes Chain");
        addItem(ModItems.totalEclipseChain, "Total Eclipse Chain");
        addItem(ModItems.treasureTroveChain, "Treasure Trove Chain");
        addItem(ModItems.trueLightsFlightChain, "True Light's Flight Chain");
        addItem(ModItems.twilightBlazeChain, "Twilight Blaze Chain");
        addItem(ModItems.twoBecomeOneChain, "Two Become One Chain");
        addItem(ModItems.ultimaWeaponBBSChain, "Ultima Weapon (BBS) Chain");
        addItem(ModItems.ultimaWeaponDDDChain, "Ultima Weapon (DDD) Chain");
        addItem(ModItems.ultimaWeaponKH1Chain, "Ultima Weapon (KH1) Chain");
        addItem(ModItems.ultimaWeaponKH2Chain, "Ultima Weapon (KH2) Chain");
        addItem(ModItems.ultimaWeaponKH3Chain, "Ultima Weapon (KH3) Chain");
        addItem(ModItems.umbrellaChain, "Umbrella Chain");
        addItem(ModItems.unboundChain, "Unbound Chain");
        addItem(ModItems.victoryLineChain, "Victory Line Chain");
        addItem(ModItems.voidGearChain, "Void Gear Chain");
        addItem(ModItems.voidGearRemnantChain, "Void Gear Remnant Chain");
        addItem(ModItems.waytotheDawnChain, "Way to the Dawn Chain");
        addItem(ModItems.waywardWindChain, "Wayward Wind Chain");
        addItem(ModItems.wheelOfFateChain, "Wheel of Fate Chain");
        addItem(ModItems.winnersProofChain, "Winner's Proof Chain");
        addItem(ModItems.wishingLampChain, "Wishing Lamp Chain");
        addItem(ModItems.wishingStarChain, "Wishing Star Chain");
        addItem(ModItems.youngXehanortsKeybladeChain, "Young Xehanort's Keyblade Chain");
        addItem(ModItems.zeroOneChain, "Zero/One Chain");
        addItem(ModItems.k111c, "K111c");
        addItem(ModItems.retributionChain, "Retribution Chain");


        //Keyblade Descriptions
        add("item." + MODID + "." + Strings.abaddonPlasma + ".desc", "A weapon that lets you string together faster, incredibly long ground combos.");
        add("item." + MODID + "." + Strings.abyssalTide + ".desc", "A weapon that performs very well in midair. Excellent for taking on fliers.");
        add("item." + MODID + "." + Strings.acedsKeyblade + ".desc", "The Keyblade owned by Ursus' Foreteller.");
        add("item." + MODID + "." + Strings.adventRed + ".desc", "A Keyblade that courses with mystic power.");
        add("item." + MODID + "." + Strings.allForOne + ".desc", "A Keyblade that triggers fewer Reality Shifts, but compensates with a boost in Magic and more frequent critical hits.");
        add("item." + MODID + "." + Strings.astralBlast + ".desc", "A weapon that lets you string together longer ground and aerial combos.");
        add("item." + MODID + "." + Strings.aubade + ".desc", "A weapon that draws forth its wielder's personality.");
        add("item." + MODID + "." + Strings.avasKeyblade + ".desc", "The Keyblade owned by Vulpeus' Foreteller.");
        add("item." + MODID + "." + Strings.bondOfFlame + ".desc", "Enhances magic to increase damage dealt by fire-based attacks.");
        add("item." + MODID + "." + Strings.bondOfTheBlaze + ".desc", "The Keyblade wielded by Lea.");
        add("item." + MODID + "." + Strings.braveheart + ".desc", "Riku's Keyblade after the Way to the Dawn was broken.");
        add("item." + MODID + "." + Strings.brightcrest + ".desc", "A Keyblade with long reach that provides an outstanding boost in Magic. It also makes it easier to land critical hits, and deals higher damage when you do.");
        add("item." + MODID + "." + Strings.chaosRipper + ".desc", "A Keyblade with long reach that does little for your Magic, but provides an outstanding boost in Strength.");
        add("item." + MODID + "." + Strings.circleOfLife + ".desc", "Has great strength, increasing MP restoration speed after MP is consumed.");
        add("item." + MODID + "." + Strings.classicTone + ".desc", "A Keyblade with an emphasis on Magic.");
        add("item." + MODID + "." + Strings.counterpoint + ".desc", "A Keyblade with long reach that provides an extra boost in Magic and makes it easier to trigger Reality Shifts.");
        add("item." + MODID + "." + Strings.crabclaw + ".desc", "Raises max MP by 1, and enhances magic and summon power. Also deals good physical damage.");
        add("item." + MODID + "." + Strings.crownOfGuilt + ".desc", "A weapon that boosts your Magic to give it incredible power.");
        add("item." + MODID + "." + Strings.crystalSnow + ".desc", "A Keyblade with an emphasis on Magic.");
        add("item." + MODID + "." + Strings.darkerThanDark + ".desc", "A weapon that offers high Magic and combo reach.");
        add("item." + MODID + "." + Strings.darkgnaw + ".desc", "A Keyblade that makes up for its poor reach and low critical hit ratio by providing an extra boost in Strength.");
        add("item." + MODID + "." + Strings.dawnTillDusk + ".desc", "A Keyblade that courses with mystic power.");
        add("item." + MODID + "." + Strings.deadOfNight + ".desc", "A Keyblade that courses with mystic power.");
        add("item." + MODID + "." + Strings.decisivePumpkin + ".desc", "The greater number of combos landed, the more damage is dealt, leading to a strong finishing move!");
        add("item." + MODID + "." + Strings.destinysEmbrace + ".desc", "A Keyblade that makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.diamondDust + ".desc", "Greatly enhances magic and summon power. Raises max MP by 3.");
        add("item." + MODID + "." + Strings.divewing + ".desc", "A Keyblade with long reach that provides an extra boost in Magic and makes it easier to trigger Reality Shifts.");
        add("item." + MODID + "." + Strings.divineRose + ".desc", "A powerful weapon that is difficult to deflect. Capable of dealing a string of critical blows.");
        add("item." + MODID + "." + Strings.dualDisc + ".desc", "A Keyblade that provides an extra boost in Strength and makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.earthshaker + ".desc", "The Keyblade Terra started out with. What it lacks in reach it makes up for with a slight boost in Strength.");
        add("item." + MODID + "." + Strings.elementalEncoder + ".desc", "A Keyblade that courses with mystic power.");
        add("item." + MODID + "." + Strings.endOfPain + ".desc", "A Keyblade with high magical power and critical hit rate, but reduces the occurrence of Reality Shift.");
        add("item." + MODID + "." + Strings.endsOfTheEarth + ".desc", "A well-balanced Keyblade that provides an extra boost to all your stats.");
        add("item." + MODID + "." + Strings.everAfter + ".desc", "A Keyblade with an emphasis on Magic.");
        add("item." + MODID + "." + Strings.fairyHarp + ".desc", "Raises max MP by 1, and enhances magic and summon power. Sometimes deals powerful critical blows.");
        add("item." + MODID + "." + Strings.fairyStars + ".desc", "A Keyblade that provides a balanced boost in Strength and Magic.");
        add("item." + MODID + "." + Strings.fatalCrest + ".desc", "Increases strength during MP Charge and allows unlimited chaining of combos.");
        add("item." + MODID + "." + Strings.favoriteDeputy + ".desc", "A Keyblade with an emphasis on Strength.");
        add("item." + MODID + "." + Strings.fenrir + ".desc", "Has great range and strength, but maximum ground and midair combos are decreased by 1.");
        add("item." + MODID + "." + Strings.ferrisGear + ".desc", "A Keyblade that provides an extra boost in Strength and makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.followTheWind + ".desc", "Draws in nearby orbs.");
        add("item." + MODID + "." + Strings.frolicFlame + ".desc", "A well-balanced Keyblade that provides an extra boost to all of your stats.");
        add("item." + MODID + "." + Strings.glimpseOfDarkness + ".desc", "A weapon that possesses very high Strength. Effective against tough enemies.");
        add("item." + MODID + "." + Strings.grandChef + ".desc", "A Keyblade with an emphasis on Magic.");
        add("item." + MODID + "." + Strings.guardianBell + ".desc", "A Keyblade with long reach that provides an extra boost in Magic.");
        add("item." + MODID + "." + Strings.guardianSoul + ".desc", "Has great strength, increasing the amount of damage dealt from Reaction Commands.");
        add("item." + MODID + "." + Strings.gulasKeyblade + ".desc", "The Keyblade owned by Leopardos' Foreteller.");
        add("item." + MODID + "." + Strings.gullWing + ".desc", "Greatly increases the amount of experience gained when defeating an enemy at a critical moment.");
        add("item." + MODID + "." + Strings.happyGear + ".desc", "A Keyblade with an emphasis on Strength.");
        add("item." + MODID + "." + Strings.herosCrest + ".desc", "Increases the damage of the finishing move in the air relative to the number of hits in the combo.");
        add("item." + MODID + "." + Strings.herosOrigin + ".desc", "A Keyblade with an emphasis on Strength.");
        add("item." + MODID + "." + Strings.hiddenDragon + ".desc", "Restores MP relative to the amount of damage taken.");
        add("item." + MODID + "." + Strings.hunnySpout + ".desc", "A well-balanced Keyblade.");
        add("item." + MODID + "." + Strings.hyperdrive + ".desc", "A Keyblade with above-average reach that provides a balanced boost in Strength and Magic.");
        add("item." + MODID + "." + Strings.incompleteKiblade + ".desc", "An incomplete form of the legendary Keyblade, the \u03c7-blade.");
        add("item." + MODID + "." + Strings.invisKeyblade + ".desc", "The Keyblade owned by Anguis' Foreteller.");
        add("item." + MODID + "." + Strings.irasKeyblade + ".desc", "The Keyblade owned by Unicornis' Foreteller.");
        add("item." + MODID + "." + Strings.jungleKing + ".desc", "Has a long reach, but seldom deals critical blows.");
        add("item." + MODID + "." + Strings.keybladeOfPeoplesHearts + ".desc", "A keyblade with the ability to unlock a person's heart, releasing the darkness within.");
        add("item." + MODID + "." + Strings.kiblade + ".desc", "A legendary weapon, the original Keyblade which all other are imperfectly modeled after.");
        add("item." + MODID + "." + Strings.kingdomKey + ".desc", "The key chain attached draws out the Keyblade's true form and power.");
        add("item." + MODID + "." + Strings.kingdomKeyD + ".desc", "A Keyblade which mirrors the Kingdom Key from the Realm of Darkness.");
        add("item." + MODID + "." + Strings.kingdomKeyN + ".desc", "A Keyblade which stems from the negativity of the heart.");
        add("item." + MODID + "." + Strings.knockoutPunch + ".desc", "A Keyblade that lands fewer critical hits, but compensates with a Strength boost and more frequent Reality Shifts.");
        add("item." + MODID + "." + Strings.ladyLuck + ".desc", "Raises max MP by 2, and significantly enhances magic and summon power. Also inflicts good physical damage.");
        add("item." + MODID + "." + Strings.leviathan + ".desc", "A weapon that performs extremely well in midair. Outstanding for taking on fliers.");
        add("item." + MODID + "." + Strings.lionheart + ".desc", "Raises max MP by 1, and enhances magic and summon power. Also deals great physical damage.");
        add("item." + MODID + "." + Strings.longNight + ".desc", "Increases maximum combo by 1 when in midair.");
        add("item." + MODID + "." + Strings.lostMemory + ".desc", "A Keyblade with long reach that makes it easier to land critical hits, and deals higher damage when you do.");
        add("item." + MODID + "." + Strings.lunarEclipse + ".desc", "A weapon that boosts versatility by greatly boosting both Strength and Magic.");
        add("item." + MODID + "." + Strings.markOfAHero + ".desc", "A Keyblade that provides an extra boost in Strength and deals higher damage when you land a critical hit.");
        add("item." + MODID + "." + Strings.mastersDefender + ".desc", "Master Eraqus's Keyblade. All of its stats are high.");
        add("item." + MODID + "." + Strings.maverickFlare + ".desc", "A weapon that offers high Strength and ground combo speed.");
        add("item." + MODID + "." + Strings.metalChocobo + ".desc", "Possesses incredible power and reach, but reduces max MP by 1. Rarely deals critical blows.");
        add("item." + MODID + "." + Strings.midnightBlue + ".desc", "A Keyblade imbued with wondrous power.");
        add("item." + MODID + "." + Strings.midnightRoar + ".desc", "A weapon that possesses high Strength. Useful against tough enemies.");
        add("item." + MODID + "." + Strings.mirageSplit + ".desc", "A Keyblade formed from a Reality Shift in The World That Never Was.");
        add("item." + MODID + "." + Strings.missingAche + ".desc", "A weapon that lets you string together faster, longer ground combos.");
        add("item." + MODID + "." + Strings.monochrome + ".desc", "Increases the effect of restoration items used on the field.");
        add("item." + MODID + "." + Strings.moogleOGlory + ".desc", "Kupo.");
        add("item." + MODID + "." + Strings.mysteriousAbyss + ".desc", "Enhances magic to increase damage dealt by blizzard-based attacks.");
        add("item." + MODID + "." + Strings.nanoGear + ".desc", "A well-balanced Keyblade.");
        add("item." + MODID + "." + Strings.nightmaresEnd + ".desc", "A Keyblade formed from a Reality Shift in The World That Never Was.");
        add("item." + MODID + "." + Strings.nightmaresEndAndMirageSplit + ".desc", "A Keyblade formed by combining both the Mirage Split and Nightmare's End.");
        add("item." + MODID + "." + Strings.noName + ".desc", "The Keyblade that Luxu received from the Master of Masters, containing his very own eye.");
        add("item." + MODID + "." + Strings.noNameBBS + ".desc", "A Keyblade with long reach that provides an outstanding boost in Magic and makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.oathkeeper + ".desc", "Enhances magic and increases the duration of a Drive Form.");
        add("item." + MODID + "." + Strings.oblivion + ".desc", "Has great strength, and allows the Drive Gauge to restore quickly during MP Charge.");
        add("item." + MODID + "." + Strings.oceansRage + ".desc", "A Keyblade that lands fewer critical hits, but compensates with a boost in Magic and more frequent Reality Shifts.");
        add("item." + MODID + "." + Strings.olympia + ".desc", "A powerful weapon that is difficult to deflect. Capable of inflicting mighty critical blows.");
        add("item." + MODID + "." + Strings.omegaWeapon + ".desc", "A formidable weapon with exceptional capabilities.");
        add("item." + MODID + "." + Strings.ominousBlight + ".desc", "A weapon that lets you string together faster, much longer ground combos.");
        add("item." + MODID + "." + Strings.oneWingedAngel + ".desc", "Raises max MP by 1, and enhances magic and summon power. Also deals great physical damage.");
        add("item." + MODID + "." + Strings.painOfSolitude + ".desc", "A weapon that boosts your Magic to give it more power.");
        add("item." + MODID + "." + Strings.phantomGreen + ".desc", "A Keyblade imbued with wondrous power.");
        add("item." + MODID + "." + Strings.photonDebugger + ".desc", "Increases damage done by thunder-based attacks.");
        add("item." + MODID + "." + Strings.pixiePetal + ".desc", "A Keyblade that makes up for its poor reach with an extra boost in Magic. It also makes it easier to land critical hits, and deals higher damage when you do.");
        add("item." + MODID + "." + Strings.pumpkinhead + ".desc", "Has a long reach and the ability to deal a string of critical blows.");
        add("item." + MODID + "." + Strings.rainfell + ".desc", "The Keyblade Aqua started out with. What it lacks in reach it makes up for with a balanced boost to Strength and Magic.");
        add("item." + MODID + "." + Strings.rejectionOfFate + ".desc", "A weapon that enables your attacks to reach a wide area and deal immense damage.");
        add("item." + MODID + "." + Strings.royalRadiance + ".desc", "A Keyblade with long reach that makes it easier to land critical hits, and deals higher damage when you do.");
        add("item." + MODID + "." + Strings.rumblingRose + ".desc", "Has great strength, allowing finishing combo moves to be unleashed successively.");
        add("item." + MODID + "." + Strings.shootingStar + ".desc", "A Keyblade with an emphasis on Magic.");
        add("item." + MODID + "." + Strings.signOfInnocence + ".desc", "A weapon that boosts your Magic to give it a lot more power.");
        add("item." + MODID + "." + Strings.silentDirge + ".desc", "A weapon that provides versatility by boosting both Strength and Magic.");
        add("item." + MODID + "." + Strings.skullNoise + ".desc", "A Keyblade that provides a balanced boost in Strength and Magic.");
        add("item." + MODID + "." + Strings.sleepingLion + ".desc", "Well-balanced with strength and magic, increasing maximum ground-based combos by 1.");
        add("item." + MODID + "." + Strings.soulEater + ".desc", "A sword that swims with darkness. Possesses high Strength.");
        add("item." + MODID + "." + Strings.spellbinder + ".desc", "Raises max MP by 2, and significantly enhances magic and summon power.");
        add("item." + MODID + "." + Strings.starCluster + ".desc", "Mickey's Keyblade, also known as Kingdom Key W.");
        add("item." + MODID + "." + Strings.starSeeker + ".desc", "Increases maximum combo by 1 when in midair.");
        add("item." + MODID + "." + Strings.starlight + ".desc", "A basic Keyblade which is associated with the force of Light.");
        add("item." + MODID + "." + Strings.stormfall + ".desc", "A well-balanced Keyblade that provides an extra boost to all your stats.");
        add("item." + MODID + "." + Strings.strokeOfMidnight + ".desc", "A Keyblade that makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.sweetDreams + ".desc", "A Keyblade with long reach that provides an extra boost in Strength and makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.sweetMemories + ".desc", "Although it does not enhance attack strength, it increases the drop rate of items.");
        add("item." + MODID + "." + Strings.sweetstack + ".desc", "A Keyblade that provides an extra boost in Strength and ensures every strike is a critical hit.");
        add("item." + MODID + "." + Strings.threeWishes + ".desc", "A powerful weapon that is difficult to deflect.");
        add("item." + MODID + "." + Strings.totalEclipse + ".desc", "A weapon that possesses extreme Strength. Devastates tough enemies.");
        add("item." + MODID + "." + Strings.treasureTrove + ".desc", "A Keyblade that makes up for its poor reach with a balanced boost in Strength and Magic.");
        add("item." + MODID + "." + Strings.trueLightsFlight + ".desc", "A weapon that enables your attacks to reach a wide area and deal heavy damage.");
        add("item." + MODID + "." + Strings.twilightBlaze + ".desc", "A weapon that boasts superior Strength and ground combo speed.");
        add("item." + MODID + "." + Strings.twoBecomeOne + ".desc", "A weapon of great strength and magic that has a special effect.");
        add("item." + MODID + "." + Strings.ultimaWeaponBBS + ".desc", "The most powerful of Keyblades.");
        add("item." + MODID + "." + Strings.ultimaWeaponDDD + ".desc", "An outstanding Keyblade that boosts all stats, and makes it easy to both land critical hits and trigger Reality Shifts.");
        add("item." + MODID + "." + Strings.ultimaWeaponKH1 + ".desc", "The ultimate Keyblade. Raises max MP by 2, and possesses maximum power and attributes.");
        add("item." + MODID + "." + Strings.ultimaWeaponKH2 + ".desc", "The Keyblade above all others, holding all power and will increase MP restoration rate, once all MP has been consumed.");
        add("item." + MODID + "." + Strings.ultimaWeaponKH3 + ".desc", "The supreme Keyblade.");
        add("item." + MODID + "." + Strings.umbrella + ".desc", "This looks awfully familiar...");
        add("item." + MODID + "." + Strings.unbound + ".desc", "Keyblade perfection. It boosts all stats, while making it easy to land critical hits and even easier to trigger Reality Shifts.");
        add("item." + MODID + "." + Strings.victoryLine + ".desc", "A Keyblade with above-average reach that makes it easier to land critical hits.");
        add("item." + MODID + "." + Strings.voidGear + ".desc", "A Keyblade with long reach that provides an outstanding boost in Strength and deals higher damage when you land a critical hit.");
        add("item." + MODID + "." + Strings.voidGearRemnant + ".desc", "A Keyblade with long reach that provides an outstanding boost in Strength and deals higher damage when you land a critical hit.");
        add("item." + MODID + "." + Strings.wayToTheDawn + ".desc", "Deals various attacks.");
        add("item." + MODID + "." + Strings.waywardWind + ".desc", "The Keyblade Ventus started out with. What it lacks in reach it makes up for with a slight boost in Strength.");
        add("item." + MODID + "." + Strings.wheelOfFate + ".desc", "A Keyblade with an emphasis on Strength.");
        add("item." + MODID + "." + Strings.winnersProof + ".desc", "Has high strength and hold's an excellent magic power. When the enemies are defeated, experience points are not gained.");
        add("item." + MODID + "." + Strings.wishingLamp + ".desc", "Wishes come true by increasing the drop rate of munny, HP and MP orbs.");
        add("item." + MODID + "." + Strings.wishingStar + ".desc", "Has a short reach, but always finishes up a combo attack with a powerful critical blow.");
        add("item." + MODID + "." + Strings.youngXehanortsKeyblade + ".desc", "The Keyblade weilded by Young Xehanort.");
        add("item." + MODID + "." + Strings.zeroOne + ".desc", "A Keyblade newly wrought within the datascape. Its powers render all opponents helpless.");
        add("item." + MODID + "." + Strings.k111 + ".desc", "A keyblade from a long forgotten age, it seems to resemble something familiar...");

        //Organization Weapons
        addItem(ModItems.malice, "Malice");
        addItem(ModItems.sanction, "Sanction");
        addItem(ModItems.overlord, "Overlord");
        addItem(ModItems.veneration, "Veneration");
        addItem(ModItems.autocracy, "Autocracy");
        addItem(ModItems.conquest, "Conquest");
        addItem(ModItems.terminus, "Terminus");
        addItem(ModItems.judgement, "Judgement");
        addItem(ModItems.discipline, "Discipline");
        addItem(ModItems.aristocracy, "Aristocracy");
        addItem(ModItems.superiority, "Superiority");
        addItem(ModItems.aggression, "Aggression");
        addItem(ModItems.fury, "Fury");
        addItem(ModItems.despair, "Despair");
        addItem(ModItems.triumph, "Triumph");
        addItem(ModItems.ruination, "Ruination");
        addItem(ModItems.domination, "Domination");
        addItem(ModItems.annihilation, "Annihilation");
        addItem(ModItems.tyrant, "Tyrant");
        addItem(ModItems.magnificence, "Magnificence");
        addItem(ModItems.infinity, "Infinity");
        addItem(ModItems.interdiction, "Interdiction");
        addItem(ModItems.roundFan, "Round Fan");
        addItem(ModItems.absolute, "Absolute");

        addItem(ModItems.standalone, "Standalone");
        addItem(ModItems.killerbee, "Killerbee");
        addItem(ModItems.stingray, "Stingray");
        addItem(ModItems.counterweight, "Counterweight");
        addItem(ModItems.precision, "Precision");
        addItem(ModItems.dualHead, "Dual Head");
        addItem(ModItems.bahamut, "Bahamut");
        addItem(ModItems.gullwing, "Gullwing");
        addItem(ModItems.blueFrame, "Blue Frame");
        addItem(ModItems.starShell, "Star Shell");
        addItem(ModItems.sunrise, "Sunrise");
        addItem(ModItems.ignition, "Ignition");
        addItem(ModItems.armstrong, "Armstrong");
        addItem(ModItems.hardBoiledHeat, "Hard Boiled Heat");
        addItem(ModItems.diabloEye, "Diablo Eye");
        addItem(ModItems.doubleTap, "Double Tap");
        addItem(ModItems.stardust, "Stardust");
        addItem(ModItems.energyMuzzle, "Energy Muzzle");
        addItem(ModItems.crimeAndPunishment, "Crime And Punishment");
        addItem(ModItems.cupidsArrow, "Cupids Arrow");
        addItem(ModItems.finalWeapon, "Final Weapon");
        addItem(ModItems.sharpshooter, "Sharpshooter");
        addItem(ModItems.dryer, "Dryer");
        addItem(ModItems.trumpet, "Trumpet");

        addItem(ModItems.zephyr, "Zephyr");
        addItem(ModItems.moonglade, "Moonglade");
        addItem(ModItems.aer, "Aer");
        addItem(ModItems.nescience, "Nescience");
        addItem(ModItems.brume, "Brume");
        addItem(ModItems.asura, "Asura");
        addItem(ModItems.crux, "Crux");
        addItem(ModItems.paladin, "Paladin");
        addItem(ModItems.fellking, "Fellking");
        addItem(ModItems.nightcloud, "Nightcloud");
        addItem(ModItems.shimmer, "Shimmer");
        addItem(ModItems.vortex, "Vortex");
        addItem(ModItems.scission, "Scission");
        addItem(ModItems.heavenfall, "Heavenfall");
        addItem(ModItems.aether, "Aether");
        addItem(ModItems.mazzaroth, "Mazzaroth");
        addItem(ModItems.hegemon, "Hegemon");
        addItem(ModItems.foxfire, "Foxfire");
        addItem(ModItems.yaksha, "Yaksha");
        addItem(ModItems.cynosura, "Cynosura");
        addItem(ModItems.dragonreign, "Dragonreign");
        addItem(ModItems.lindworm, "Lindworm");
        addItem(ModItems.broom, "Broom");
        addItem(ModItems.wyvern, "Wyvern");

        addItem(ModItems.testerZero, "Tester Zero");
        addItem(ModItems.productOne, "Product One");
        addItem(ModItems.deepFreeze, "Deep Freeze");
        addItem(ModItems.cryoliteShield, "Cryolite Shield");
        addItem(ModItems.falseTheory, "False Theory");
        addItem(ModItems.glacier, "Glacier");
        addItem(ModItems.absoluteZero, "Absolute Zero");
        addItem(ModItems.gunz, "Gunz");
        addItem(ModItems.mindel, "Mindel");
        addItem(ModItems.snowslide, "Snowslide");
        addItem(ModItems.iceberg, "Iceberg");
        addItem(ModItems.inquisition, "Inquisition");
        addItem(ModItems.scrutiny, "Scrutiny");
        addItem(ModItems.empiricism, "Empiricism");
        addItem(ModItems.edification, "Edification");
        addItem(ModItems.contrivance, "Contrivance");
        addItem(ModItems.wurm, "Wurm");
        addItem(ModItems.subzero, "Subzero");
        addItem(ModItems.coldBlood, "Cold Blood");
        addItem(ModItems.diamondShield, "Diamond Shield");
        addItem(ModItems.aegis, "Aegis");
        addItem(ModItems.frozenPride, "Frozen Pride");
        addItem(ModItems.potLid, "Pot Lid");
        addItem(ModItems.snowman, "Snowman");

        addItem(ModItems.reticence, "Reticence");
        addItem(ModItems.goliath, "Goliath");
        addItem(ModItems.copperRed, "Copper Red");
        addItem(ModItems.daybreak, "Daybreak");
        addItem(ModItems.colossus, "Colossus");
        addItem(ModItems.ursaMajor, "Ursa Major");
        addItem(ModItems.megacosm, "Megacosm");
        addItem(ModItems.terrene, "Terrene");
        addItem(ModItems.fuligin, "Fuligin");
        addItem(ModItems.hardWinter, "Hard Winter");
        addItem(ModItems.firefly, "Firefly");
        addItem(ModItems.harbinger, "Harbinger");
        addItem(ModItems.redwood, "Redwood");
        addItem(ModItems.sequoia, "Sequoia");
        addItem(ModItems.ironBlack, "Iron Black");
        addItem(ModItems.earthshine, "Earthshine");
        addItem(ModItems.octiron, "Octiron");
        addItem(ModItems.hyperion, "Hyperion");
        addItem(ModItems.clarity, "Clarity");
        addItem(ModItems.oneThousandAndOneNights, "One Thousand And One Nights");
        addItem(ModItems.cardinalVirtue, "Cardinal Virtue");
        addItem(ModItems.skysplitter, "Skysplitter");
        addItem(ModItems.bleepBloopBop, "Bleep Bloop Bop");
        addItem(ModItems.monolith, "Monolith");

        addItem(ModItems.blackPrimer, "Black Primer");
        addItem(ModItems.whiteTome, "White Tome");
        addItem(ModItems.illicitResearch, "Illicit Research");
        addItem(ModItems.buriedSecrets, "Buried Secrets");
        addItem(ModItems.arcaneCompendium, "Arcane Compendium");
        addItem(ModItems.dissentersNotes, "Dissenters Notes");
        addItem(ModItems.nefariousCodex, "Nefarious Codex");
        addItem(ModItems.mysticAlbum, "Mystic Album");
        addItem(ModItems.cursedManual, "Cursed Manual");
        addItem(ModItems.tabooText, "Taboo Text");
        addItem(ModItems.eldritchEsoterica, "Eldritch Esoterica");
        addItem(ModItems.freakishBestiary, "Freakish Bestiary");
        addItem(ModItems.madmansVita, "Madmans Vita");
        addItem(ModItems.untitledWritings, "Untitled Writings");
        addItem(ModItems.abandonedDogma, "Abandoned Dogma");
        addItem(ModItems.atlasOfOmens, "Atlas Of Omens");
        addItem(ModItems.revoltingScrapbook, "Revolting Scrapbook");
        addItem(ModItems.lostHeterodoxy, "Lost Heterodoxy");
        addItem(ModItems.otherworldlyTales, "Otherworldly Tales");
        addItem(ModItems.indescribableLore, "Indescribable Lore");
        addItem(ModItems.radicalTreatise, "Radical Treatise");
        addItem(ModItems.bookOfRetribution, "Book Of Retribution");
        addItem(ModItems.midnightSnack, "Midnight Snack");
        addItem(ModItems.dearDiary, "Dear Diary");

        addItem(ModItems.newMoon, "New Moon");
        addItem(ModItems.werewolf, "Werewolf");
        addItem(ModItems.artemis, "Artemis");
        addItem(ModItems.luminary, "Luminary");
        addItem(ModItems.selene, "Selene");
        addItem(ModItems.moonrise, "Moonrise");
        addItem(ModItems.astrologia, "Astrologia");
        addItem(ModItems.crater, "Crater");
        addItem(ModItems.lunarPhase, "Lunar Phase");
        addItem(ModItems.crescent, "Crescent");
        addItem(ModItems.gibbous, "Gibbous");
        addItem(ModItems.berserker, "Berserker");
        addItem(ModItems.twilight, "Twilight");
        addItem(ModItems.queenOfTheNight, "Queen Of The Night");
        addItem(ModItems.balsamicMoon, "Balsamic Moon");
        addItem(ModItems.orbit, "Orbit");
        addItem(ModItems.lightYear, "Light Year");
        addItem(ModItems.kingOfTheNight, "King Of The Night");
        addItem(ModItems.moonset, "Moonset");
        addItem(ModItems.horoscope, "Horoscope");
        addItem(ModItems.dichotomy, "Dichotomy");
        addItem(ModItems.lunatic, "Lunatic");
        addItem(ModItems.justDesserts, "Just Desserts");
        addItem(ModItems.bunnymoon, "Bunnymoon");

        addItem(ModItems.ashes, "Ashes");
        addItem(ModItems.doldrums, "Doldrums");
        addItem(ModItems.delayedAction, "Delayed Action");
        addItem(ModItems.diveBombers, "Dive Bombers");
        addItem(ModItems.combustion, "Combustion");
        addItem(ModItems.moulinRouge, "Moulin Rouge");
        addItem(ModItems.blazeOfGlory, "Blaze Of Glory");
        addItem(ModItems.prometheus, "Prometheus");
        addItem(ModItems.ifrit, "Ifrit");
        addItem(ModItems.magmaOcean, "Magma Ocean");
        addItem(ModItems.volcanics, "Volcanics");
        addItem(ModItems.inferno, "Inferno");
        addItem(ModItems.sizzlingEdge, "Sizzling Edge");
        addItem(ModItems.corona, "Corona");
        addItem(ModItems.ferrisWheel, "Ferris Wheel");
        addItem(ModItems.burnout, "Burnout");
        addItem(ModItems.omegaTrinity, "Omega Trinity");
        addItem(ModItems.outbreak, "Outbreak");
        addItem(ModItems.doubleEdge, "Double Edge");
        addItem(ModItems.wildfire, "Wildfire");
        addItem(ModItems.prominence, "Prominence");
        addItem(ModItems.eternalFlames, "Eternal Flames");
        addItem(ModItems.pizzaCut, "Pizza Cut");
        addItem(ModItems.conformers, "Conformers");

        addItem(ModItems.basicModel, "Basic Model");
        addItem(ModItems.tuneUp, "Tune Up");
        addItem(ModItems.quartet, "Quartet");
        addItem(ModItems.quintet, "Quintet");
        addItem(ModItems.overture, "Overture");
        addItem(ModItems.oldHand, "Old Hand");
        addItem(ModItems.daCapo, "Da Capo");
        addItem(ModItems.powerChord, "Power Chord");
        addItem(ModItems.fermata, "Fermata");
        addItem(ModItems.interlude, "Interlude");
        addItem(ModItems.serenade, "Serenade");
        addItem(ModItems.songbird, "Songbird");
        addItem(ModItems.riseToFame, "Rise To Fame");
        addItem(ModItems.rockStar, "Rock Star");
        addItem(ModItems.eightFinger, "Eight Finger");
        addItem(ModItems.concerto, "Concerto");
        addItem(ModItems.harmonics, "Harmonics");
        addItem(ModItems.millionBucks, "Million Bucks");
        addItem(ModItems.fortissimo, "Fortissimo");
        addItem(ModItems.upToEleven, "Up To Eleven");
        addItem(ModItems.sanctuary, "Sanctuary");
        addItem(ModItems.arpeggio, "Arpeggio");
        addItem(ModItems.princeOfAwesome, "Prince Of Awesome");
        addItem(ModItems.afterSchool, "After School");

        addItem(ModItems.theFool, "The Fool");
        addItem(ModItems.theMagician, "The Magician");
        addItem(ModItems.theStar, "The Star");
        addItem(ModItems.theMoon, "The Moon");
        addItem(ModItems.justice, "Justice");
        addItem(ModItems.theHierophant, "The Hierophant");
        addItem(ModItems.theWorld, "The World");
        addItem(ModItems.temperance, "Temperance");
        addItem(ModItems.theHighPriestess, "The High Priestess");
        addItem(ModItems.theTower, "The Tower");
        addItem(ModItems.theHangedMan, "The Hanged Man");
        addItem(ModItems.death, "Death");
        addItem(ModItems.theHermit, "The Hermit");
        addItem(ModItems.strength, "Strength");
        addItem(ModItems.theLovers, "The Lovers");
        addItem(ModItems.theChariot, "The Chariot");
        addItem(ModItems.theSun, "The Sun");
        addItem(ModItems.theDevil, "The Devil");
        addItem(ModItems.theEmpress, "The Empress");
        addItem(ModItems.theEmperor, "The Emperor");
        addItem(ModItems.theJoker, "The Joker");
        addItem(ModItems.fairGame, "Fair Game");
        addItem(ModItems.finestFantasy13, "Finest Fantasy 13");
        addItem(ModItems.highRollersSecret, "High Rollers Secret");

        addItem(ModItems.fickleErica, "Fickle Erica");
        addItem(ModItems.jiltedAnemone, "Jilted Anemone");
        addItem(ModItems.proudAmaryllis, "Proud Amaryllis");
        addItem(ModItems.madSafflower, "Mad Safflower");
        addItem(ModItems.poorMelissa, "Poor Melissa");
        addItem(ModItems.tragicAllium, "Tragic Allium");
        addItem(ModItems.mournfulCineria, "Mournful Cineria");
        addItem(ModItems.pseudoSilene, "Pseudo Silene");
        addItem(ModItems.faithlessDigitalis, "Faithless Digitalis");
        addItem(ModItems.grimMuscari, "Grim Muscari");
        addItem(ModItems.docileVallota, "Docile Vallota");
        addItem(ModItems.quietBelladonna, "Quiet Belladonna");
        addItem(ModItems.partingIpheion, "Parting Ipheion");
        addItem(ModItems.loftyGerbera, "Lofty Gerbera");
        addItem(ModItems.gallantAchillea, "Gallant Achillea");
        addItem(ModItems.noblePeony, "Noble Peony");
        addItem(ModItems.fearsomeAnise, "Fearsome Anise");
        addItem(ModItems.vindictiveThistle, "Vindictive Thistle");
        addItem(ModItems.fairHelianthus, "Fair Helianthus");
        addItem(ModItems.solemnMagnolia, "Solemn Magnolia");
        addItem(ModItems.hallowedLotus, "Hallowed Lotus");
        addItem(ModItems.gracefulDahlia, "Graceful Dahlia");
        addItem(ModItems.stirringLadle, "Stirring Ladle");
        addItem(ModItems.daintyBellflowers, "Dainty Bellflowers");

        addItem(ModItems.trancheuse, "Trancheuse");
        addItem(ModItems.orage, "Orage");
        addItem(ModItems.tourbillon, "Tourbillon");
        addItem(ModItems.tempete, "Tempete");
        addItem(ModItems.carmin, "Carmin");
        addItem(ModItems.meteore, "Meteore");
        addItem(ModItems.etoile, "Etoile");
        addItem(ModItems.irregulier, "Irregulier");
        addItem(ModItems.dissonance, "Dissonance");
        addItem(ModItems.eruption, "Eruption");
        addItem(ModItems.soleilCouchant, "Soleil Couchant");
        addItem(ModItems.indigo, "Indigo");
        addItem(ModItems.vague, "Vague");
        addItem(ModItems.deluge, "Deluge");
        addItem(ModItems.rafale, "Rafale");
        addItem(ModItems.typhon, "Typhon");
        addItem(ModItems.extirpeur, "Extirpeur");
        addItem(ModItems.croixDuSud, "Croix Du Sud");
        addItem(ModItems.lumineuse, "Lumineuse");
        addItem(ModItems.clairDeLune, "Clair De Lune");
        addItem(ModItems.volDeNuit, "Vol De Nuit");
        addItem(ModItems.foudre, "Foudre");
        addItem(ModItems.demoiselle, "Demoiselle");
        addItem(ModItems.ampoule, "Ampoule");

        //Rings
        addItem(ModItems.abilityRing, "Ability Ring");
        addItem(ModItems.aquamarineRing, "Aquamarine Ring");
        addItem(ModItems.cosmicArts, "Cosmic Arts");
        addItem(ModItems.fullBloom, "Full Bloom");
        addItem(ModItems.fullBloomPlus, "Full Bloom+");
        addItem(ModItems.shadowArchive, "Shadow Archive");
        addItem(ModItems.shadowArchivePlus, "Shadow Archive+");
        addItem(ModItems.drawRing, "Draw Ring");
        addItem(ModItems.executiveRing, "Executive Ring");
        addItem(ModItems.starCharm, "Star Charm");
        addItem(ModItems.luckyRing, "Lucky Ring");

        addItem(ModItems.fireBangle, "Fire Bangle");
        addItem(ModItems.blizzardArmlet, "Blizzard Armlet");
        addItem(ModItems.thunderTrinket, "Thunder Trinket");
        addItem(ModItems.petiteRibbon, "Petite Ribbon");
        addItem(ModItems.ribbon, "Ribbon");
        addItem(ModItems.grandRibbon, "Grand Ribbon");

        addItem(ModItems.abasChain, "Abas Chain");
        addItem(ModItems.acrisius, "Acrisius");
        addItem(ModItems.acrisiusPlus, "Acrisius+");
        addItem(ModItems.aegisChain, "Aegis Chain");
        addItem(ModItems.blizzaraArmlet, "Blizzara Armlet");
        addItem(ModItems.blizzagaArmlet, "Blizzaga Armlet");
        addItem(ModItems.blizzagunArmlet, "Blizzagun Armlet");
        addItem(ModItems.powerBand, "Power Band");
        addItem(ModItems.busterBand, "Buster Band");
        addItem(ModItems.championBelt, "Champion Belt");
        addItem(ModItems.chaosAnklet, "Chaos Anklet");
        addItem(ModItems.cosmicBelt, "Cosmic Belt");
        addItem(ModItems.cosmicChain, "Cosmic Chain");
        addItem(ModItems.darkAnklet, "Dark Anklet");
        addItem(ModItems.divineBandanna, "Divine Bandanna");
        addItem(ModItems.elvenBandanna, "Elven Bandanna");
        addItem(ModItems.firaBangle, "Fira Bangle");
        addItem(ModItems.firagaBangle, "Firaga Bangle");
        addItem(ModItems.firagunBangle, "Firagun Bangle");
        addItem(ModItems.protectBelt, "Protect Belt");
        addItem(ModItems.gaiaBelt, "Gaia Belt");
        addItem(ModItems.midnightAnklet, "Midnight Anklet");
        addItem(ModItems.shadowAnklet, "Shadow Anklet");
        addItem(ModItems.shockCharm, "Shock Charm");
        addItem(ModItems.shockCharmPlus, "Shock Charm+");
        addItem(ModItems.thundaraTrinket, "Thundara Trinket");
        addItem(ModItems.thundagaTrinket, "Thundaga Trinket");
        addItem(ModItems.thundagunTrinket, "Thundagun Trinket");

        addItem(ModItems.engineersRing, "Engineer's Ring");
        addItem(ModItems.techniciansRing , "Technician's Ring");
        addItem(ModItems.skillRing , "Skill Ring");
        addItem(ModItems.skillfulRing , "Skillful Ring");
        addItem(ModItems.expertsRing , "Expert's Ring");
        addItem(ModItems.mastersRing , "Master's Ring");
        addItem(ModItems.cosmicRing , "Cosmic Ring");
        addItem(ModItems.sardonyxRing , "Sardonyx Ring");
        addItem(ModItems.goldRing , "Gold Ring");
        addItem(ModItems.garnetRing , "Garnet Ring");
        addItem(ModItems.diamondRing , "Diamond Ring");
        addItem(ModItems.silverRing , "Silver Ring");
        addItem(ModItems.tourmalineRing , "Tourmaline Ring");
        addItem(ModItems.platinumRing , "Platinum Ring");
        addItem(ModItems.mythrilRing , "Mythril Ring");
        addItem(ModItems.orichalcumRing , "Orichalcum Ring");
        addItem(ModItems.medal , "Medal");
        addItem(ModItems.soldierEarring , "Soldier Earring");
        addItem(ModItems.mageEarring , "Mage Earring");
        addItem(ModItems.moonAmulet , "Moon Amulet");
        addItem(ModItems.slayerEarring , "Slayer Earring");
        addItem(ModItems.fencerEarring , "Fencer Earring");

        //Spawn Eggs
        addItem(ModEntities.MOOGLE_EGG, "Moogle Spawn Egg");
        addItem(ModEntities.SHADOW_EGG, "Shadow Spawn Egg");
        addItem(ModEntities.MEGA_SHADOW_EGG, "Mega-Shadow Spawn Egg");
        addItem(ModEntities.GIGA_SHADOW_EGG, "Gigas Shadow Spawn Egg");
        addItem(ModEntities.DARKBALL_EGG, "Darkball Spawn Egg");
        addItem(ModEntities.SHADOW_GLOB_EGG, "Shadow Glob Spawn Egg");

        addItem(ModEntities.LIGHT_TRAINING_ORB_EGG, "Orb of Light Spawn Egg");
        addItem(ModEntities.DARK_TRAINING_ORB_EGG, "Shaded Light Orb Spawn Egg");

        addItem(ModEntities.MINUTE_BOMB_EGG, "Minute Bomb Spawn Egg");
        addItem(ModEntities.SKATER_BOMB_EGG, "Skater Bomb Spawn Egg");
        addItem(ModEntities.STORM_BOMB_EGG, "Storm Bomb Spawn Egg");
        addItem(ModEntities.DETONATOR_EGG, "Detonator Spawn Egg");

        addItem(ModEntities.RED_NOCTURNE_EGG, "Red Nocturne Spawn Egg");
        addItem(ModEntities.BLUE_RHAPSODY_EGG, "Blue Rhapsody Spawn Egg");
        addItem(ModEntities.YELLOW_OPERA_EGG, "Yellow Opera Spawn Egg");
        addItem(ModEntities.GREEN_REQUIEM_EGG, "Green Requiem Spawn Egg");
        addItem(ModEntities.EMERALD_BLUES_EGG, "Emerald Blues Spawn Egg");
        addItem(ModEntities.LARGE_BODY_EGG, "Large Body Spawn Egg");
        addItem(ModEntities.DIRE_PLANT_EGG, "Dire Plant Spawn Egg");
        addItem(ModEntities.SOLDIER_EGG, "Soldier Spawn Egg");
        addItem(ModEntities.DESERTER_EGG, "Deserter Spawn Egg");
        addItem(ModEntities.COMMANDER_EGG, "Commander Spawn Egg");
        addItem(ModEntities.AIR_SOLDIER_EGG, "Air Soldier Spawn Egg");
        addItem(ModEntities.DEFENDER_EGG, "Defender Spawn Egg");
        addItem(ModEntities.NEOSHADOW_EGG, "Neoshadow Spawn Egg");
        addItem(ModEntities.NOVASHADOW_EGG, "Novashadow Spawn Egg");
        addItem(ModEntities.WHITE_MUSHROOM_EGG, "White Mushroom Spawn Egg");
        addItem(ModEntities.BLACK_FUNGUS_EGG, "Black Fungus Spawn Egg");
        addItem(ModEntities.BLOX_BUG_EGG, "Blox Bug Spawn Egg");

        addItem(ModEntities.NOBODY_CREEPER_EGG, "Creeper (Nobody) Spawn Egg");
        addItem(ModEntities.DUSK_EGG, "Dusk Spawn Egg");
        addItem(ModEntities.ASSASSIN_EGG, "Assassin Spawn Egg");
        addItem(ModEntities.DRAGOON_EGG, "Dragoon Spawn Egg");
        addItem(ModEntities.MARLUXIA_EGG, "Marluxia Spawn Egg");


        //Armour
        add("gui.summonarmor.notenoughspace", "You don't have enough room in your inventory");

        addItem(ModItems.apprentice_Chestplate, "Apprentice Tunic");
        addItem(ModItems.apprentice_Leggings, "Apprentice Leggings");
        addItem(ModItems.apprentice_Boots, "Apprentice Boots");
        add("block.kingdomkeys.apprentice_cloth_station", "Cloth Station");
        add("gui.kingdomkeys.apprentice.primary", "Primary");
        add("gui.kingdomkeys.apprentice.secondary", "Secondary");
        add("tooltip.kingdomkeys.apprentice.design", "Design %s");
        add("tooltip.kingdomkeys.apprentice.primary_color", "Primary");
        add("tooltip.kingdomkeys.apprentice.secondary_color", "Secondary");
        add("tooltip.kingdomkeys.apprentice.undyed", "Undyed - can be coloured at a %s");

        addItem(ModItems.organizationRobe_Helmet, "Organization Hood");
        addItem(ModItems.organizationRobe_Chestplate, "Organization Coat");
        addItem(ModItems.organizationRobe_Leggings, "Organization Leggings");
        addItem(ModItems.organizationRobe_Boots, "Organization Boots");

        addItem(ModItems.terra_Helmet, "Terra Helmet");
        addItem(ModItems.terra_Chestplate, "Terra Chestplate");
        addItem(ModItems.terra_Leggings, "Terra Leggings");
        addItem(ModItems.terra_Boots, "Terra Boots");
        addItem(ModItems.terra_Shoulder, "Terra's Pauldron");

        addItem(ModItems.aqua_Helmet, "Aqua Helmet");
        addItem(ModItems.aqua_Chestplate, "Aqua Chestplate");
        addItem(ModItems.aqua_Leggings, "Aqua Leggings");
        addItem(ModItems.aqua_Boots, "Aqua Boots");
        addItem(ModItems.aqua_Shoulder, "Aqua's Pauldron");

        addItem(ModItems.ventus_Helmet, "Ventus Helmet");
        addItem(ModItems.ventus_Chestplate, "Ventus Chestplate");
        addItem(ModItems.ventus_Leggings, "Ventus Leggings");
        addItem(ModItems.ventus_Boots, "Ventus Boots");
        addItem(ModItems.ventus_Shoulder, "Ventus' Pauldron");

        addItem(ModItems.nightmareVentus_Helmet, "Nightmare Ventus Helmet");
        addItem(ModItems.nightmareVentus_Chestplate, "Nightmare Ventus Chestplate");
        addItem(ModItems.nightmareVentus_Leggings, "Nightmare Ventus Leggings");
        addItem(ModItems.nightmareVentus_Boots, "Nightmare Ventus Boots");
        addItem(ModItems.nightmareVentus_Shoulder, "Nightmare Ventus' Pauldron");

        addItem(ModItems.eraqus_Helmet, "Eraqus Helmet");
        addItem(ModItems.eraqus_Chestplate, "Eraqus Chestplate");
        addItem(ModItems.eraqus_Leggings, "Eraqus Leggings");
        addItem(ModItems.eraqus_Boots, "Eraqus Boots");
        addItem(ModItems.eraqus_Shoulder, "Eraqus' Pauldron");

        addItem(ModItems.xehanort_Helmet, "Xehanort Helmet");
        addItem(ModItems.xehanort_Chestplate, "Xehanort Chestplate");
        addItem(ModItems.xehanort_Leggings, "Xehanort Leggings");
        addItem(ModItems.xehanort_Boots, "Xehanort Boots");
        addItem(ModItems.xehanort_Shoulder, "Xehanort' Pauldron");

        addItem(ModItems.ux_Helmet, "UX Armor Helmet");
        addItem(ModItems.ux_Chestplate, "UX Armor Chestplate");
        addItem(ModItems.ux_Leggings, "UX Armor Leggings");
        addItem(ModItems.ux_Boots, "UX Armor Boots");
        addItem(ModItems.ux_Shoulder, "UX Armor's Pauldron");

        addItem(ModItems.vanitas_Helmet, "Vanitas Helmet");
        addItem(ModItems.vanitas_Chestplate, "Vanitas Chestplate");
        addItem(ModItems.vanitas_Leggings, "Vanitas Leggings");
        addItem(ModItems.vanitas_Boots, "Vanitas Boots");

        addItem(ModItems.vanitas_Remnant_Helmet, "Vanitas Remnant Helmet");
        addItem(ModItems.vanitas_Remnant_Chestplate, "Vanitas Remnant Chestplate");
        addItem(ModItems.vanitas_Remnant_Leggings, "Vanitas Remnant Leggings");
        addItem(ModItems.vanitas_Remnant_Boots, "Vanitas Remnant Boots");

        addItem(ModItems.antiCoat_Helmet, "Anticoat Hood");
        addItem(ModItems.antiCoat_Chestplate, "Anticoat Coat");
        addItem(ModItems.antiCoat_Leggings, "Anticoat Leggings");
        addItem(ModItems.antiCoat_Boots, "Anticoat Boots");

        addItem(ModItems.xemnas_Helmet, "Xemnas Hood");
        addItem(ModItems.xemnas_Chestplate, "Xemnas Coat");
        addItem(ModItems.xemnas_Leggings, "Xemnas Leggings");
        addItem(ModItems.xemnas_Boots, "Xemnas Boots");

        addItem(ModItems.dark_Riku_Chestplate, "Dark Riku Chestplate");
        addItem(ModItems.dark_Riku_Leggings, "Dark Riku Leggings");
        addItem(ModItems.dark_Riku_Boots, "Dark Riku Boots");

        addItem(ModItems.aced_Helmet, "Aced Hood");
        addItem(ModItems.aced_Chestplate, "Aced Coat");
        addItem(ModItems.aced_Leggings, "Aced Leggings");
        addItem(ModItems.aced_Boots, "Aced Boots");

        addItem(ModItems.ava_Helmet, "Ava Hood");
        addItem(ModItems.ava_Chestplate, "Ava Coat");
        addItem(ModItems.ava_Leggings, "Ava Leggings");
        addItem(ModItems.ava_Boots, "Ava Boots");

        addItem(ModItems.gula_Helmet, "Gula Hood");
        addItem(ModItems.gula_Chestplate, "Gula Coat");
        addItem(ModItems.gula_Leggings, "Gula Leggings");
        addItem(ModItems.gula_Boots, "Gula Boots");

        addItem(ModItems.invi_Helmet, "Invi Hood");
        addItem(ModItems.invi_Chestplate, "Invi Coat");
        addItem(ModItems.invi_Leggings, "Invi Leggings");
        addItem(ModItems.invi_Boots, "Invi Boots");

        addItem(ModItems.ira_Helmet, "Ira Hood");
        addItem(ModItems.ira_Chestplate, "Ira Coat");
        addItem(ModItems.ira_Leggings, "Ira Leggings");
        addItem(ModItems.ira_Boots, "Ira Boots");

        //Discs
        add("disc.duration.desc", "Duration");
        add("disc.composedby", "Composed by");
        addMusicDisc(ModItems.disc_Birth_by_Sleep_A_Link_to_the_Future, "Birth by Sleep -A Link to the Future-", "Yoko Shimomura & Kaoru Wada");
        addMusicDisc(ModItems.disc_Dream_Drop_Distance_The_Next_Awakening, "Dream Drop Distance -The Next Awakening-", "Yoko Shimomura & Kaoru Wada");
        addMusicDisc(ModItems.disc_Hikari_KINGDOM_Instrumental_Version, "Hikari -KINGDOM Instrumental Version-", "Utada Hikaru & arranged by Kaoru Wada");
        addMusicDisc(ModItems.disc_L_Oscurita_Dell_Ignoto, "L'Oscurita Dell'Ignoto", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Musique_pour_la_tristesse_de_Xion, "Musique pour la tristesse de Xion", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_No_More_Bugs_Bug_Version, "No More Bugs!! -Bug Version-", "Yoko Shimomura & Hirosato Noda");
        addMusicDisc(ModItems.disc_Organization_XIII, "Organization XIII", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Dearly_Beloved_UX, "Dearly Beloved -Union \u03c7 Credits Version-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Passion_Instrumental, "Passion -Kingdom Orchestra Instrumental Version-", "Yoko Shimomura & arranged by Kaoru Wada");
        addMusicDisc(ModItems.disc_Rage_Awakened, "Rage Awakened", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_The_Other_Promise, "The Other Promise", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_13th_Struggle_Luxord, "13th Struggle -Luxord-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_13th_Dilemma_Saix, "13th Dilemma -Saix-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_13th_Reflection, "13th Reflection", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Another_Side_Battle_Ver, "Another Side -Battle Ver-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Cavern_Of_Remembrance_Days, "Cavern of Remembrance -Days Version-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Forgotten_Challenge_Recoded, "Forgotten Challenge -Re:Coded Version-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Anger_Unchained, "Anger Unchained", "Takeharu Ishimoto");
        addMusicDisc(ModItems.disc_Hunter_Of_The_Dark, "Hunter of the Dark", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Destati, "Destati", "Yoko Shimomura");

        //Command Menu Items
        addItem(ModItems.potion, "Potion");
        addItem(ModItems.hiPotion, "Hi-Potion");
        addItem(ModItems.megaPotion, "Mega-Potion");
        addItem(ModItems.ether, "Ether");
        addItem(ModItems.hiEther, "Hi-Ether");
        addItem(ModItems.megaEther, "Mega-Ether");
        addItem(ModItems.elixir, "Elixir");
        addItem(ModItems.megaLixir, "Megalixir");
        addItem(ModItems.driveRecovery, "Drive Recovery");
        addItem(ModItems.hiDriveRecovery, "High Drive Recovery");
        addItem(ModItems.refocuser, "Refocuser");
        addItem(ModItems.hiRefocuser, "Hi-Refocuser");
        addItem(ModItems.panacea, "Panacea");
        addItem(ModItems.apBoost, "AP Boost");
        addItem(ModItems.powerBoost, "Power Boost");
        addItem(ModItems.magicBoost, "Magic Boost");
        addItem(ModItems.defenseBoost, "Defense Boost");

        add("potion.desc.panacea", "Will remove all negative effects");
        add("potion.desc.hp", "\u00A7aHP\u00A7r");
        add("potion.desc.mp", "\u00A79MP\u00A7r");
        add("potion.desc.hpmp", "\u00A7aHP\u00A7r and \u00A79MP\u00A7r");
        add("potion.desc.drive", "\u00A7eDrive\u00A7r");
        add("potion.desc.focus", "\u00A76Focus\u00A7r");
        add("potion.desc.beginning", "Will restore %s%s %s ");
        add("potion.desc.toall", "to all your party members in range");
        add("potion.desc.toone", "to the chosen party member");
        add("potion.stat.line", "%s: +%s%s");
        add("potion.stat.panacea", "Cures all status effects");
        add("potion.stat.party", "Whole party in range");

        //Shotlocks
        addItem(ModItems.ragnarokShotlock, "Ragnarok");
        addItem(ModItems.darkVolleyShotlock, "Dark Volley");
        addItem(ModItems.prismRainShotlock, "Prism Rain");
        addItem(ModItems.sonicShadowShotlock, "Sonic Shadow");
        addItem(ModItems.ultimaCannonShotlock, "Ultima Cannon");
        addItem(ModItems.meteorShowerShotlock, "Meteor Shower");
        addItem(ModItems.multivortexShotlock, "Multivortex");
        addItem(ModItems.lightbloomShotlock, "Lightbloom");
        addItem(ModItems.flameSalvoShotlock, "Flame Salvo");
        addItem(ModItems.absoluteZeroShotlock, "Absolute Zero");
        addItem(ModItems.thunderstormShotlock, "Thunderstorm");
        addItem(ModItems.chaosSnakeShotlock, "Chaos Snake");
        addItem(ModItems.bubbleBlasterShotlock, "Bubble Blaster");
        addItem(ModItems.bioBarrageShotlock, "Bio Barrage");
        addItem(ModItems.pulseBombShotlock, "Pulse Bomb");
        addItem(ModItems.photonChargeShotlock, "Photon Charge");
        addItem(ModItems.lightningRayShotlock, "Lightning Ray");

        //Spell orbs
        addItem(ModItems.fireSpell, "Fire Spell");
        addItem(ModItems.blizzardSpell, "Blizzard Spell");
        addItem(ModItems.waterSpell, "Water Spell");
        addItem(ModItems.thunderSpell, "Thunder Spell");
        addItem(ModItems.cureSpell, "Cure Spell");
        addItem(ModItems.aeroSpell, "Aero Spell");
        addItem(ModItems.magnetSpell, "Magnet Spell");
        addItem(ModItems.reflectSpell, "Reflect Spell");
        addItem(ModItems.gravitySpell, "Gravity Spell");
        addItem(ModItems.stopSpell, "Stop Spell");

        addItem(ModItems.firaSpell, "Fira Spell");
        addItem(ModItems.blizzaraSpell, "Blizzara Spell");
        addItem(ModItems.wateraSpell, "Watera Spell");
        addItem(ModItems.thundaraSpell, "Thundara Spell");
        addItem(ModItems.curaSpell, "Cura Spell");
        addItem(ModItems.aeroraSpell, "Aerora Spell");
        addItem(ModItems.magneraSpell, "Magnera Spell");
        addItem(ModItems.refleraSpell, "Reflera Spell");
        addItem(ModItems.graviraSpell, "Gravira Spell");
        addItem(ModItems.stopraSpell, "Stopra Spell");

        addItem(ModItems.firagaSpell, "Firaga Spell");
        addItem(ModItems.blizzagaSpell, "Blizzaga Spell");
        addItem(ModItems.watergaSpell, "Waterga Spell");
        addItem(ModItems.thundagaSpell, "Thundaga Spell");
        addItem(ModItems.curagaSpell, "Curaga Spell");
        addItem(ModItems.aerogaSpell, "Aeroga Spell");
        addItem(ModItems.aeroShieldSpell, "Aero Shield Spell");
        addItem(ModItems.aeroraShieldSpell, "Aerora Shield Spell");
        addItem(ModItems.aerogaShieldSpell, "Aeroga Shield Spell");
        addItem(ModItems.magnegaSpell, "Magnega Spell");
        addItem(ModItems.reflegaSpell, "Reflega Spell");
        addItem(ModItems.gravigaSpell, "Graviga Spell");
        addItem(ModItems.stopgaSpell, "Stopga Spell");

        addItem(ModItems.darkFiragaSpell, "Dark Firaga Spell");
        addItem(ModItems.tripleFiragaSpell, "Triple Firaga Spell");
        addItem(ModItems.crawlingFiragaSpell, "Crawling Firaga Spell");
        addItem(ModItems.fissionFiragaSpell, "Fission Firaga Spell");
        addItem(ModItems.firagaBurstSpell, "Firaga Burst Spell");
        addItem(ModItems.fireBarrierSpell, "Fire Barrier Spell");
        addItem(ModItems.firaBarrierSpell, "Fira Barrier Spell");
        addItem(ModItems.firagaBarrierSpell, "Firaga Barrier Spell");
        addItem(ModItems.ragingStormSpell, "Raging Storm Spell");
        addItem(ModItems.strikeRaidSpell, "Strike Raid Spell");
        addItem(ModItems.igniteSpell, "Ignite Spell");

        addItem(ModItems.tripleBlizzagaSpell, "Triple Blizzaga Spell");
        addItem(ModItems.deepFreezeSpell, "Deep Freeze Spell");
        addItem(ModItems.glacierSpell, "Glacier Spell");
        addItem(ModItems.iceBarrageSpell, "Ice Barrage Spell");

        addItem(ModItems.thundagaShotSpell, "Thundaga Shot Spell");
        addItem(ModItems.triplePlasmaSpell, "Triple Plasma Spell");

        addItem(ModItems.blackoutSpell, "Blackout Spell");
        addItem(ModItems.poisonSpell, "Poison Spell");
        addItem(ModItems.zeroGravitySpell, "Zero Gravity Spell");
        addItem(ModItems.zeroGraviraSpell, "Zero Gravira Spell");
        addItem(ModItems.zeroGravigaSpell, "Zero Graviga Spell");

        addItem(ModItems.balloonSpell, "Balloon Spell");
        addItem(ModItems.balloonraSpell, "Balloonra Spell");
        addItem(ModItems.balloongaSpell, "Balloonga Spell");

        addItem(ModItems.sparkSpell, "Spark Spell");
        addItem(ModItems.sparkraSpell, "Sparkra Spell");
        addItem(ModItems.sparkgaSpell, "Sparkga Spell");

        addItem(ModItems.mineShieldSpell, "Mine Shield Spell");
        addItem(ModItems.mineSquareSpell, "Mine Square Spell");
        addItem(ModItems.mineSeekerSpell, "Seeker Mine Spell");

        addItem(ModItems.warpSpell, "Warp Spell");
        addItem(ModItems.faithSpell, "Faith Spell");
        addItem(ModItems.esunaSpell, "Esuna Spell");
        addItem(ModItems.confuseSpell, "Confuse Spell");
        addItem(ModItems.bindSpell, "Bind Spell");
        addItem(ModItems.miniSpell, "Mini Spell");
        addItem(ModItems.slowSpell, "Slow Spell");

        //Drive form orbs
        addItem(ModItems.valorOrb, "Valor Form Orb", "Orb containing Valor Form\nA Form specializing in physical attacks.");
        addItem(ModItems.wisdomOrb, "Wisdom Form Orb", "Orb containing Wisdom Form\nA Form specializing in magic attacks.");
        addItem(ModItems.limitOrb, "Limit Form Orb", "Orb containing Limit Form\nA Form specializing in Limit attacks.");
        addItem(ModItems.masterOrb, "Master Form Orb", "Orb containing Master Form\nA Form that handles both the Keyblade and magic.");
        addItem(ModItems.finalOrb, "Final Form Orb", "Orb containing Final Form\nA Form that unleashes the Keyblade's true power.");

        //Other
        addItem(ModItems.recipe, "Recipe");
        addItem(ModItems.recipeD, "Tier D Recipe");
        addItem(ModItems.recipeC, "Tier C Recipe");
        addItem(ModItems.recipeB, "Tier B Recipe");
        addItem(ModItems.recipeA, "Tier A Recipe");
        addItem(ModItems.recipeS, "Tier S Recipe");
        addItem(ModItems.recipeSS, "Tier SS Recipe");
        addItem(ModItems.recipeSSS, "Tier SSS Recipe");
        addItem(ModItems.iceCream, "Sea Salt Ice Cream");
        addItem(ModItems.winnerStick, "Winner Stick");
        addItem(ModItems.synthesisBag, "Synthesis Bag");
        addItem(ModItems.magicsBag, "Spells Bag");
        addItem(ModItems.shotlocksBag, "Shotlocks Bag");
        addItem(ModItems.cardsBag, "Cards Bag");
        addItem(ModItems.keychainsBag, "Keychains Bag");
        addItem(ModItems.consumablesBag, "Consumables Bag");
        addItem(ModItems.proofOfHeart, "Proof of Heart");

        //Crown proofs: one item, named after the crown it is about to grant
        addItem(ModItems.proofOfPeace, "Proof of Peace");
        addItem(ModItems.proofOfNonexistence, "Proof of Nonexistence");
        addItem(ModItems.proofOfConnection, "Proof of Connection");
        add("gui.crownproof.desc", "Use to unlock your next crown");
        add("gui.crownproof.desc2", "Choose which crown to wear in the menu configuration");
        add("gui.crownproof.unlocked", "You unlocked the %s crown");
        add("gui.crownproof.allunlocked", "You already own every crown");
        add("kingdomkeys.crown.none", "None");
        add("kingdomkeys.crown.bronze", "Bronze");
        add("kingdomkeys.crown.silver", "Silver");
        add("kingdomkeys.crown.gold", "Gold");
        add("kingdomkeys.crown.red", "Red");
        add("kingdomkeys.crown.contributor", "Contributor");
        add("kingdomkeys.crown.addon", "Addon");
        add("kingdomkeys.crown.green", "Green");
        add("kingdomkeys.crown.builder", "Builder");
        add("kingdomkeys.gui.config.crown_variant", "Crown: %s");
        addItem(ModItems.wayfinder, "Wayfinder");
        addItem(ModItems.trainingDummy, "Training Scarecrow");

        add("patchouli.kingdomkeys.journal.name", "Jiminy's Journal");
        add("patchouli.kingdomkeys.journal.desc", "Thank Naminé.");
        add("patchouli.kingdomkeys.journal.hello", "Welcome, Keyblade wielder to the $(thing)Kingdom Keys$() Mod.$(p)In this book, you'll find all info you need to get started, as well as helpful tips.");

        /**Entities**/
        addEntityType(ModEntities.TYPE_BLAST_BLOX,"Primed Blast Blox");
        addEntityType(ModEntities.TYPE_PAIR_BLOX, "Pair Blox");
        addEntityType(ModEntities.TYPE_GUMMI_PIECE, "Gummi Piece");
        addEntityType(ModEntities.TYPE_GUMMI_ENEMY, "Heartless Ship");

        addEntityType(ModEntities.TYPE_BLIZZARD, "Blizzard");
        addEntityType(ModEntities.TYPE_FIRE, "Fire");
        addEntityType(ModEntities.TYPE_THUNDER, "Thunder");
        addEntityType(ModEntities.TYPE_THUNDERBOLT, "Thunderbolt");
        addEntityType(ModEntities.TYPE_GRAVITY, "Gravity");
        addEntityType(ModEntities.TYPE_MAGNET, "Magnet");
        addEntityType(ModEntities.TYPE_WATER, "Water");
        addEntityType(ModEntities.TYPE_KK_THROWABLE, "Chakram");
        addEntityType(ModEntities.TYPE_ORG_PORTAL, "Organization Portal");
        addEntityType(ModEntities.TYPE_HPORB, "HP Orb");
        addEntityType(ModEntities.TYPE_MPORB, "MP Orb");
        addEntityType(ModEntities.TYPE_DRIVEORB, "DP Orb");
        addEntityType(ModEntities.TYPE_MUNNY, "Munny");

        addEntityType(ModEntities.TYPE_SPAWNING_ORB, "Spawning Orb");

        addEntityType(ModEntities.TYPE_MOOGLE, "Moogle");
        addEntityType(ModEntities.TYPE_SHADOW, "Shadow");
        addEntityType(ModEntities.TYPE_MEGA_SHADOW, "Mega-Shadow");
        addEntityType(ModEntities.TYPE_GIGA_SHADOW, "Gigas Shadow");
        addEntityType(ModEntities.TYPE_DARKBALL, "Darkball");
        addEntityType(ModEntities.TYPE_SHADOW_GLOB, "Shadow Glob");

        addEntityType(ModEntities.TYPE_MINUTE_BOMB, "Minute Bomb");
        addEntityType(ModEntities.TYPE_SKATER_BOMB, "Skater Bomb");
        addEntityType(ModEntities.TYPE_STORM_BOMB, "Storm Bomb");
        addEntityType(ModEntities.TYPE_DETONATOR, "Detonator");

        addEntityType(ModEntities.TYPE_RED_NOCTURNE, "Red Nocturne");
        addEntityType(ModEntities.TYPE_BLUE_RHAPSODY, "Blue Rhapsody");
        addEntityType(ModEntities.TYPE_YELLOW_OPERA, "Yellow Opera");
        addEntityType(ModEntities.TYPE_GREEN_REQUIEM, "Green Requiem");
        addEntityType(ModEntities.TYPE_EMERALD_BLUES, "Emerald Blues");
        addEntityType(ModEntities.TYPE_LARGE_BODY, "Large Body");
        addEntityType(ModEntities.TYPE_DIRE_PLANT, "Dire Plant");
        addEntityType(ModEntities.TYPE_SOLDIER, "Soldier");
        addEntityType(ModEntities.TYPE_DESERTER, "Deserter");
        addEntityType(ModEntities.TYPE_COMMANDER, "Commander");
        addEntityType(ModEntities.TYPE_AIR_SOLDIER, "Air Soldier");
        addEntityType(ModEntities.TYPE_DEFENDER, "Defender");
        addEntityType(ModEntities.TYPE_NEOSHADOW, "Neoshadow");
        addEntityType(ModEntities.TYPE_NOVASHADOW, "Novashadow");
        addEntityType(ModEntities.TYPE_WHITE_MUSHROOM, "White Mushroom");
        addEntityType(ModEntities.TYPE_BLACK_FUNGUS, "Black Fungus");
        addEntityType(ModEntities.TYPE_BLOX_BUG, "Blox Bug");

        addEntityType(ModEntities.TYPE_NOBODY_CREEPER, "Creeper (Nobody)");
        addEntityType(ModEntities.TYPE_DUSK, "Dusk");
        addEntityType(ModEntities.TYPE_ASSASSIN, "Assassin");
        addEntityType(ModEntities.TYPE_DRAGOON, "Dragoon");
        addEntityType(ModEntities.TYPE_MARLUXIA, "Marluxia");
        addEntityType(ModEntities.TYPE_WORLD_MARKER, "World");

        addEntityType(ModEntities.TYPE_TRAINING_DUMMY, "Training Scarecrow");
        addEntityType(ModEntities.TYPE_MAGIC_TARGET, "Magic Target");
        addEntityType(ModEntities.TYPE_APPRENTICE, "Apprentice");
        add("kingdomkeys.foreteller.ira", "Ira");
        add("kingdomkeys.foreteller.gula", "Gula");
        add("kingdomkeys.foreteller.ava", "Ava");
        add("kingdomkeys.foreteller.invi", "Invi");
        add("kingdomkeys.foreteller.aced", "Aced");
        addEntityType(ModEntities.TYPE_LIGHT_TRAINING_ORB, "Orb of Light");
        addEntityType(ModEntities.TYPE_DARK_TRAINING_ORB, "Shaded Light Orb");

        /**Biomes**/
        add("biome.kingdomkeys.dive_to_the_heart", "Dive to the Heart");
        add("biome.kingdomkeys.realm_of_darkness", "Realm of Darkness");
        add("biome.kingdomkeys.station_of_sorrow", "Station of Sorrow");
        add("biome.kingdomkeys.castle_oblivion", "Castle Oblivion");
        add("biome.kingdomkeys.castle_oblivion_interior", "Castle Oblivion Interior");

        /**JEI**/
        add("jei.category.kingdomkeys.synthesis", "Item Synthesis");
        add("jei.category.kingdomkeys.melding", "Item Melding");
        add("jei.category.kingdomkeys.savepoints", "Savepoint upgrades");
        add("jei.category.kingdomkeys.keyblade_summon", "Keyblade Summoning");
        add("jei.category.kingdomkeys.synthesis.locked", "Recipe not unlocked");
        add("jei.category.kingdomkeys.synthesis.unlocked", "Recipe unlocked");
        add("jei.category.kingdomkeys.keyblade_summon.info", "View info for how-to");
        add("jei.info.kingdomkeys.moogle_projector", "Obtained from Moogles when killed by an Anvil. Used for Item Synthesis and upgrading Keyblades via the Keyblade Forge and depositing materials used for Synthesis. Moogles also serve the same purpose as this.");
        add("jei.info.kingdomkeys.organization_weapons", "As an Organization member you can unlock weapons within the equipment menu by spending hearts gained from kills, you will earn 2x hearts from using a weapon from your chosen member. Summon the weapons using the summon key.");
        add("jei.info.kingdomkeys.organization_robes", "Wear the full Organization set to join and select a member to start with, no matter who you choose you can unlock every member's weapons however it requires unlocking the adjacent member's weapon first.");
        add("jei.info.kingdomkeys.proof_of_heart", "Obtained from defeating the Ender Dragon, use this to leave the Organization.");
        add("jei.info.kingdomkeys.keychains", "Keychains can be used to summon the associated Keyblade by equipping the keychain through the Kingdom Keys menu, use the summon key to summon the Keyblade.");
        add("jei.info.kingdomkeys.recipes", "Dropped from mobs and found in Moogle house chests in villages. Use these to unlock recipes for Item Synthesis.");
        add("jei.info.kingdomkeys.ghost_blox", "Apply a redstone signal to toggle the visibility of the Ghost Blox and all adjacent Ghost Blox, while in the invisible state they have no collision.");
        add("jei.info.kingdomkeys.danger_blox", "Similar to a Cactus but deals more damage, causes damage on contact and also when hit. Unlike a Cactus it has no placement limits or growth. Wear boots to avoid damage while walking on them.");
        add("jei.info.kingdomkeys.blast_blox", "TNT-like with more destructive power, triggers on contact with anything but a feather in your hand.");
        add("jei.info.kingdomkeys.bounce_blox", "Entities that step on this block will bounce, sneak to land on the block without bouncing.");
        add("jei.info.kingdomkeys.magnet_blox", "Pulls or pushes entities in the direction its facing. Apply a redstone signal to activate, right click to change the range and sneak-right click with your fist to toggle attract and repel mode.");
        add("jei.info.kingdomkeys.spell_orb", "Use to unlock the specified spell. Once unlocked magic can be used with the Command Menu as long as you have enough MP, until level 5 you will have 0 MP. Dropped from breaking Prize Blox.");
        add("jei.info.kingdomkeys.valor_orb", "Use to unlock Valor Form. Valor has a 2nd Keyblade slot. Activation requires 3 bars of the Drive Gauge. Dropped from breaking Rare Prize Blox.");
        add("jei.info.kingdomkeys.wisdom_orb", "Use to unlock Wisdom Form. Activation requires 3 bars of the Drive Gauge. Dropped from breaking Rare Prize Blox.");
        add("jei.info.kingdomkeys.limit_orb", "Use to unlock Limit Form. Activation requires 4 bars of the Drive Gauge. Dropped from breaking Rare Prize Blox.");
        add("jei.info.kingdomkeys.master_orb", "Use to unlock Master Form. Master has a 2nd Keyblade slot. Activation requires 4 bars of the Drive Gauge. Dropped from breaking Rare Prize Blox.");
        add("jei.info.kingdomkeys.final_orb", "Use to unlock Final Form. Final has a 2nd Keyblade slot. Activation requires 5 bars of the Drive Gauge. Dropped from breaking Rare Prize Blox.");

        // Epic Fight
        add("epicfight.style.sora", "Sora");
        add("epicfight.style.roxas", "Roxas");
        add("epicfight.style.riku", "Riku");
        add("epicfight.style.terra", "Terra");
        add("epicfight.style.aqua", "Aqua");
        add("epicfight.style.ventus", "Ventus");

        add("epicfight.style.kh2_roxas_dual", "Roxas (KH2)");
        add("epicfight.style.days_roxas_dual", "Roxas (358/2 Days)");

        /**Others**/
        //Messages
        add(Message_MagnetBlox + ".attract", "Attract Mode");
        add(Message_MagnetBlox + ".repel", "Repel Mode");
        add(Message_MagnetBlox + ".range", "Range is now: %s");
        add(Message + ".form_unlocked", "Unlocked %s form");
        add(Message_Chest + ".lock", "Use a keyblade to lock this chest");
        add(Message_Chest + ".can_be_locked", "Can be locked with a keyblade");
        add(Message_Chest + ".locked", "This chest is locked");
        add(Message_Chest + ".already_looted", "You have already taken what was inside");
        add(Message_Chest + ".reward_set", "%s set as this chest's reward");
        add("message.pedestal.placed", "%s placed on the pedestal");
        add(Message_Chest + ".keyblade_set", "Your keyblade has been set to unlock this chest");
        add(Message_Chest + ".unlocked", "Chest has been unlocked");
        add(Message_KK + ".gui_toggle", "GUI display set to: %s");
        add(Message_Wayfinder + ".player_not_found", "Player %s not found");
        add(Message_Wayfinder + ".your_wayfinder","This is your Wayfinder, hand it over to someone else");
        add(Message_Wayfinder + ".in_your_party","in your party");
        add(Message_Wayfinder + ".not_in_party","You are not in a party");
        add(Message_Wayfinder + ".player_not_in_party","Player %s is not in your party");
        add(Message_Wayfinder + ".owner","Owner: %s");
        add(Message_Wayfinder + ".cooldown","Cooldown: %s%%");
        add(Message_Wayfinder + ".calling_for_help","%s is calling you, use their wayfinder!");
        add(Message_Wayfinder + ".asking_other_for_help","Calling %s to come here");
        add(Message_Wayfinder + ".player_has_no_wayfinder","%s does not have your wayfinder on them right now");
        add(Message_Wayfinder + ".none", "<Empty>");
        add(Message_Wayfinder + ".tooltip1", "Right click to teleport");
        add(Message_Wayfinder + ".tooltip2", "Shift + right click to call");
        add(Message_Recipe + ".no_more_to_learn","No more recipes to learn");
        add(Message_Recipe + ".cant_learn_yet","You can't learn that recipe yet");
        add(Message_Recipe + ".already_learnt", "Recipe for %s already learnt");
        add(Message_Recipe + ".learnt", "Learnt recipe for %s");

        //Station of Awakening
        add("soa.menu.1", "Before you can open the menu.");
        add("soa.menu.2", "You must make a choice.");
        add("soa.menu.ok", "Ok.");
        add("soa.menu.cancel", "Cancel.");
        add("soa.warrior.1", "The power of the warrior.");
        add("soa.warrior.2", "Invincible courage.");
        add("soa.warrior.3", "A sword of terrible destruction.");
        add("soa.guardian.1", "The power of the guardian.");
        add("soa.guardian.2", "Kindness to aid friends.");
        add("soa.guardian.3", "A shield to repell all.");
        add("soa.mystic.1", "The power of the mystic.");
        add("soa.mystic.2", "Inner strength.");
        add("soa.mystic.3", "A staff of wonder and ruin.");
        add("soa.choice.confirm", "Is this the power you seek?");
        add("soa.sacrifice.confirm", "You give up this power?");
        add("soa.ok", "Yes.");
        add("soa.cancel", "No.");
        add("soa.confirm.cancel", "Maybe not.");
        add("soa.title",  "Station of Awakening");
        add("soa.subtitle", "Dive to the Heart");
        add("soa.choice.intro.1", "Power sleeps within you.");
        add("soa.choice.intro.2", "If you give it form...");
        add("soa.choice.intro.3", "It will give you strength.");
        add("soa.choice.intro.4", "Choose well.");
        add("soa.sacrifice.intro.1", "Your path is set.");
        add("soa.sacrifice.intro.2", "Now, what will you give up in exchange?");
        add("soa.reset.intro.1", "Choose carefully.");
        add("soa.reset.intro.2", "What form will your power take?");
        add("soa.confirm.1", "You've chosen the power");
        add("soa.confirm.warrior", "of the Warrior.");
        add("soa.confirm.guardian", "of the Guardian.");
        add("soa.confirm.mystic", "of the Mystic.");
        add("soa.confirm.3", "You've given the power");
        add("soa.confirm.5", "Is this the form you choose?");

        //Unions
        add("soa.union.intro.1", "Five bearers stand before you.");
        add("soa.union.intro.2", "One of them will instruct you.");
        add("soa.union.confirm", "Will you stand with them?");
        add("soa.union.chosen.1", "Your union is decided.");
        add("soa.union.chosen.2", "The road ahead is open now.");
        add("soa.union.switch", "Will you walk with them instead?");
        add("soa.union.switched", "Your union has changed.");
        add("soa.union.onward", "You have already chosen. Go on, your path lies ahead.");
        add("soa.confirm.union", "You walk alongside %s.");
        add("soa.reset.intro.3", "If your heart wavers, another master awaits.");
        add("kingdomkeys.union.none", "No Union");
        add("kingdomkeys.union.none.desc", "No bearer has claimed you.");
        add("kingdomkeys.union.unicornis", "Unicornis");
        add("kingdomkeys.union.unicornis.desc", "The leadership that guides with balance.");
        add("kingdomkeys.union.leopardos", "Leopardos");
        add("kingdomkeys.union.leopardos.desc", "The cunning that walks its own path.");
        add("kingdomkeys.union.vulpes", "Vulpes");
        add("kingdomkeys.union.vulpes.desc", "The empathy that protects what matters.");
        add("kingdomkeys.union.anguis", "Anguis");
        add("kingdomkeys.union.anguis.desc", "The wisdom that waits and watches.");
        add("kingdomkeys.union.ursus", "Ursus");
        add("kingdomkeys.union.ursus.desc", "The strength that stands for others.");
        add(UnionChoice, "The five unions were founded after you left the Station of Awakening, so you belong to none of them. Until you join one, no Foreteller will speak to you and no Lux will come to you.");
        add(UnionChoicePick, "Choose the one you will stand with: ");

        //Heartless intro
        add(HeartlessIntro1, "This world has been connected");
        add(HeartlessIntro2, "Tied to the darkness...");
        add(HeartlessIntro3, "Soon to be completely eclipsed");

        //CO intro
        add(COIntro1, "In this place, to find is to lose");
        add(COIntro2, "and to lose is to find.");
        add(COIntro3, "That is the way in Castle Oblivion.");
        add(COIntroTitle, "Castle Oblivion");

        add("co.criteria_greater", "Criteria: A card with the number %s or higher or 0.");
        add("co.criteria_lesser", "Criteria: A card with the number %s or lower.");
        add("co.criteria_equal", "Criteria: A card with the number 0.");
        add("co.criteria_total", "Criteria: Cards with numbers totalling %s or higher.");
        add("co.criteria_greater_no_zero", "Criteria: A card with the number %s or higher.");

        add("co.available_cards", "Available cards");

        add("co.category", "CATEGORY");
        add("co.room_size", "ROOM SIZE");
        add("co.enemies", "ENEMIES");

        add("co.category.enemy", "ENEMY");
        add("co.category.status", "STATUS");
        add("co.category.bounty", "BOUNTY");
        add("co.category.encounter", "ENCOUNTER");
        add("co.category.special", "SPECIAL");
        add("co.category.any", "ANY");

        add("gui.cardpacks.title", "Card Pack");
        add("co.card_pack.reveal_all", "Reveal all");

        add("co.door_succeed","Master the cards and make your way through the castle. From here on, you walk alone.");
        add("co.door_failed","Hold the card before you. The door will open, and beyond it a new world");

        add(COEncounter_Wave, "Wave");
        add(COEncounter_End, "Finished encounter");

        add("kingdomkeys.worldmap.no_building", "You cannot build in this world");
        add("kingdomkeys.worldmap.locked", "The way to this world has not opened to you yet");
        add("kingdomkeys.worldmap.confirm.land", "Land in %s");
        add("kingdomkeys.worldmap.confirm.launch", "Take off from %s");
        add("kingdomkeys.worldmap.confirm.later", "Maybe later...");

        add(Struggle + ".starting", "Struggle starting...");
        add(StruggleTournament + ".next_match", "Next tournament match starting...");
        add(Struggle + ".ffa.starting", "Free for all starting...");
        add(Struggle + ".go", "GO!");
        add(Struggle + ".win", "You win!");
        add(Struggle + ".lose", "You lose!");
        add(Struggle + ".chat.winner", "[Struggle] Winner of %1$s's %2$s is %3$s!");
        add(StruggleTournament + ".bye", "You got a bye this round!");
        add(StruggleTournament + ".champion", "Tournament Champion:");
        add(StruggleTournament + ".round_winner", "Round winner:");
        add(Struggle + ".no_weapon", "You need your Struggle weapon in your hotbar!");
        add(Struggle + ".tie.overtime", "Tied! Sudden death!");
        add(Struggle + ".draw", "Draw!");

        add(Strings.Gui_Menu_Struggle_Menu_Title, "Struggle");
        add(Strings.Gui_Menu_Struggle_Create_Title, "Start Struggle");
        add(Strings.Gui_Menu_Struggle_Join_Title, "Join Struggle");
        add(Strings.Gui_Menu_Struggle_Settings_Title, "Struggle Settings");
        add(Strings.Gui_Menu_Struggle_Create_Button, "Create match");
        add(Strings.Gui_Menu_Struggle_Create_Button + ".desc", "Set up a new Struggle match on this board.");
        add(Strings.Gui_Menu_Struggle_Join_Button, "Join match");
        add(Strings.Gui_Menu_Struggle_Join_Button + ".desc", "Join the Struggle match currently set up here.");
        add(Strings.Gui_Menu_Struggle_Settings_Button, "Struggle Settings");
        add(Strings.Gui_Menu_Struggle_Settings_Button + ".desc", "Configure the arena corners, mode, and other match settings [Owner only].");
        add(Strings.Gui_Menu_Struggle_Delete_Button, "Delete match");
        add(Strings.Gui_Menu_Struggle_Delete_Button + ".desc", "Cancel and remove this match entirely [Owner only].");
        add(Strings.Gui_Menu_Struggle_Leave_Button, "Leave match");
        add(Strings.Gui_Menu_Struggle_Leave_Button + ".desc", "Leave the match without ending it for everyone else.");
        add(Strings.Gui_Menu_Struggle_Ready, "Ready");
        add(Strings.Gui_Menu_Struggle_Ready + ".desc", "Mark yourself as ready - the match starts once everyone is.");
        add(Strings.Gui_Menu_Struggle_Reason_Not_Configured, "The owner has not set the arena corners in Settings yet.");
        add(Strings.Gui_Menu_Struggle_Reason_Waiting, "Waiting for at least one more player to join.");
        add(Strings.Gui_Menu_Struggle_Cancel_Ready, "Cancel Ready");
        add(Strings.Gui_Menu_Struggle_Name_And_Size, "Struggle name and size");
        add(Strings.Gui_Menu_Struggle_Name, "Struggle name");
        add(Strings.Gui_Menu_Struggle_Damage_Mult, "Orb multiplier (%)");
        add(Strings.Gui_Menu_Struggle_Round_Time, "Round time (seconds)");
        add(Strings.Gui_Menu_Struggle_Starting_Score, "Starting orbs");
        add(Strings.Gui_Menu_Struggle_Corners_Pos, "Corners (x,y,z)");
        add(Strings.Gui_Menu_Struggle_Spectator_Pos, "Spectators (x,y,z)");
        add(Strings.Gui_Menu_Struggle + ".duel", "Duel");
        add(Strings.Gui_Menu_Struggle + ".tournament", "Tournament");
        add(Strings.Gui_Menu_Struggle + ".ffa", "Free For All");

        //Controls
        add("soundCategory.kingdomkeys", "Kingdom Keys 2");
        add("key.categories.kingdomkeys", "§6§l§nKingdom§f §7§l§nKeys§f §7§l§n2");
        add(InputHandler.Keybinds.ACTION, "Action key");
        add(InputHandler.Keybinds.BACK, "Command menu back");
        add(InputHandler.Keybinds.ENTER, "Command menu enter");
        add(InputHandler.Keybinds.SCROLL_ACTIVATOR, "Command menu mouse controller key");
        add(InputHandler.Keybinds.SCROLL_UP, "Command menu up");
        add(InputHandler.Keybinds.SCROLL_DOWN, "Command menu down");
        add(InputHandler.Keybinds.SUMMON_KEYBLADE, "Summon weapon");
        add(InputHandler.Keybinds.SUMMON_ARMOR, "Summon armor");
        add(InputHandler.Keybinds.REACTION_COMMAND, "Reaction Command");
        add(InputHandler.Keybinds.SHOTLOCK, "Shotlock");
        add(InputHandler.Keybinds.LOCK_ON, "Lock-on");
        add(InputHandler.Keybinds.OPENMENU, "Open Menu");
        add(InputHandler.Keybinds.SHOW_GUI, "Toggle HUD");
        add(InputHandler.Keybinds.LOCK_ON_SWAP, "Lock-on target swap");

        //Groups
        add("itemGroup.kingdomkeys", "Kingdom Keys");
        add("itemGroup.kingdomkeys_keyblades", "Kingdom Keys: Keyblades");
        add("itemGroup.kingdomkeys_keychains", "Kingdom Keys: Keychains");
        add("itemGroup.kingdomkeys_organization", "Kingdom Keys: Organization");
        add("itemGroup.kingdomkeys_armors", "Kingdom Keys: Armor");
        add("itemGroup.kingdomkeys_equipables", "Kingdom Keys: Equipables");
        add("itemGroup.kingdomkeys_gummi", "Kingdom Keys: Gummi Blocks");
        add("itemGroup.kingdomkeys_mats", "Kingdom Keys: Synthesis Materials");
        add("itemGroup.kingdomkeys_cards", "Kingdom Keys: Cards");
        add("itemGroup.kingdomkeys_misc", "Kingdom Keys: Misc");

        //Death Messages
        add("keybladedamage.death", "%s was slain by %s");
        add("death.attack.stop", "%2$s stopped the life of %1$s");
        add("death.attack.stop.item", "%2$s stopped the life of %1$s using %3$s");
        add("death.attack.offhand", "%1$s was slain by %2$s");
        add("death.attack.offhand.item", "%1$s was slain by %2$s using %3$s");
        add("death.attack.air", "%1$s was blown away by %2$s");
        add("death.attack.air.item", "%1$s was blown away by %2$s using %3$s");
        add("death.attack.darkness", "%2$s lead %1$s into everlasting darkness");
        add("death.attack.darkness.item", "%2$s lead %1$s into everlasting darkness using %3$s");
        add("death.attack.lightning", "%2$s struck down %1$s, shocking!");
        add("death.attack.lightning.item", "%2$s struck down %1$s using %3$s, shocking!");
        add("death.attack.light", "%2$s taught %1$s that Kingdom Hearts is light");
        add("death.attack.light.item", "%2$s taught %1$s that Kingdom Hearts is light using %3$s");
        add("death.attack.ice", "%1$s was frozen by %2$s");
        add("death.attack.ice.item", "%1$s was frozen by %2$s using %3$s");
        add("death.attack.fire", "%1$s felt the heat from %2$s");
        add("death.attack.fire.item", "%1$s felt the heat from %2$s using %3$s");
        add("death.attack.water", "%1$s tried to dance with water from %2$s");
        add("death.attack.water.item", "%1$s tried to dance with water from %2$s using %3$s");

        //Effects
        addKKEffect(ModMobEffects.FREEZE, "Freeze", "Slows your movement down and eventually deals frostburn.");
        addKKEffect(ModMobEffects.AERO, "Aero", "Casts a wind shield around you, higher versions also deal damage on contact.");
        addKKEffect(ModMobEffects.STOP, "Stop", "Prevents you to move, all the damage taken will be dealt at the same time once it runs out.");
        addKKEffect(ModMobEffects.GRAVITY, "Gravity", "Limits your movement while being flattened.");
        addKKEffect(ModMobEffects.KO, "KO", "Allows a player in your party to save you by casting Cure or using a Potion on you.");
        addKKEffect(ModMobEffects.UNDERWORLD_CURSE, "Underworld's Curse", "Prevents the use of drive forms and limits.");
        addKKEffect(ModMobEffects.ZERO_GRAVITY, "Zero Gravity", "Locks you in the air for a few seconds.");
        addKKEffect(ModMobEffects.CONFUSE, "Confuse", "Inverts your movement.");
        addKKEffect(ModMobEffects.MINI,"Mini","Shrinks you down, watch out for others jumping on you!");

        //CO Rooms
        addRoom("almighty_darkness", "Almighty Darkness");
        addRoom("black_room", "Black Room");
        addRoom("bottomless_darkness", "Bottomless Darkness");
        addRoom("feeble_darkness", "Feeble Darkness");
        addRoom("looming_darkness", "Looming Darkness");
        addRoom("roulette_room", "Roulette Room");
        addRoom("sleeping_darkness", "Sleeping Darkness");
        addRoom("teeming_darkness", "Teeming Darkness");
        addRoom("tranquil_darkness", "Tranquil Darkness");
        addRoom("white_room", "White Room");

        addRoom("alchemic_waking", "Alchemic Waking");
        addRoom("martial_waking", "Martial Waking");
        addRoom("sorcerous_waking", "Sorcerous Waking");
        addRoom("stagnant_space", "Stagnant Space");
        addRoom("weightless_space", "Weightless Space");

        addRoom("calm_bounty", "Calm Bounty");
        addRoom("false_bounty", "False Bounty");
        addRoom("guarded_trove", "Guarded Trove");
        addRoom("moments_reprieve", "Moment's Reprieve");
        addRoom("moogle_room", "Moogle Room");
        addRoom("prosperous_repository", "Prosperous Repository");
        addRoom("reposeful_grove", "Reposeful Grove");
        addRoom("treacherous_repository", "Treacherous Repository");

        addRoom("unknown_room", "Unknown Room");
        addRoom("conquerors_respite", "Conqueror's Respite");
        addRoom("entrance_hall", "Entrance Hall %sF");

        addRoom("room_of_beginnings", "Room of Beginnings");
        addRoom("room_of_guidance", "Room of Guidance");
        addRoom("room_of_rewards", "Room of Rewards");
        addRoom("room_of_truth", "Room of Truth");
        // Commands
        // general
        add(Command + ".no_choice", "%s has to make a choice first");
        add(Command + ".player_only", "Command must be run by a player");

        // ability
        add(Command_Ability + ".given", "Added '%s' ability to %s");
        add(Command_Ability + ".given_permanent_self", "You have been given the ability '%s' permanently");
        add(Command_Ability + ".given_self", "You have been given the ability '%s'");
        add(Command_Ability + ".removed", "Removed ability '%s' from %s");
        add(Command_Ability + ".removed_self", "Your ability '%s' has been taken away");
        add(Command_Ability + ".taken_all", "Removed all abilities from %s");
        add(Command_Ability + ".taken_all_self", "Your abilities have been taken away");
        add(Command_Ability + ".unknown", "Ability '%s' does not exist");

        // check
        add(Command_Check + ".checking", "Checking data from player %s");
        add(Command_Check + ".data_null", "PlayerData seems null for player %s");
        add(Command_Check + ".player_not_found", "Player not found %s");

        // choice
        add(Command_Choice + ".invalid", "CHOSEN or SACRIFICED value is invalid");
        add(Command_Choice + ".reset_self", "Your Station of Awakening choice has been reset");
        add(Command_Choice + ".same", "CHOSEN and SACRIFICED must not be the same");

        // convert
        add(Command_Convert + ".no_data", "No old data was found to convert");
        add(Command_Convert + ".success", "Successfully converted data");
        add(Command_Convert + ".warning", "WARNING This command overwrites the KK world and player data with any existing KK world and player data from Forge, run this command again to confirm you want to overwrite it");

        // dimension
        add(Command_Dimension + ".teleported", "Teleported %s to dimension %s");
        add(Command_Dimension + ".unknown", "Dimension '%s' does not exist");

        // dp
        add(Command_Dp + ".add", "Added %s dp to %s");
        add(Command_Dp + ".add_self", "Your dp has been increased by %s");
        add(Command_Dp + ".remove", "Taken %s dp from %s");
        add(Command_Dp + ".remove_self", "Your dp has been decreased by %s");
        add(Command_Dp + ".set", "Set %s dp to %s");
        add(Command_Dp + ".set_self", "Your dp has been set to %s");

        // drive
        add(Command_Drive + ".set", "Set %s for %s to level %s");
        add(Command_Drive + ".set_self", "Your %s level is now %s");
        add(Command_Drive + ".unknown", "Form '%s' does not exist");

        // synth level
        add(Command_Synthlevel + ".set", "Set %s's synthesis level to %s");
        add(Command_Synthlevel + ".set_self", "Your synthesis level is now %s");

        // union
        add(Command_Union + ".set", "You have joined %s");
        add(Command_Union + ".already", "You already belong to %s");
        add(Command_Union + ".org", "Those who serve the Organization belong to no union");
        add(Command_Union + ".set_other", "%s now belongs to %s");
        add(Command_Union + ".org_other", "%s serves the Organization and can belong to no union");

        // exp
        add(Command_Exp + ".add", "Given %s experience to %s");
        add(Command_Exp + ".add_self", "Your experience has been increased by %s");
        add(Command_Exp + ".set", "Set %s experience to %s");
        add(Command_Exp + ".set_self", "Your experience is now %s");
        add(Command_Exp + ".set_self_abilities", "Your experience is now %s, all your missing abilities have been added to you");

        // focus
        add(Command_Focus + ".add", "Added %s focus to %s");
        add(Command_Focus + ".add_self", "Your focus has been increased by %s");
        add(Command_Focus + ".remove", "Taken %s focus from %s");
        add(Command_Focus + ".remove_self", "Your focus has been decreased by %s");
        add(Command_Focus + ".set", "Set %s focus to %s");
        add(Command_Focus + ".set_self", "Your focus has been set to %s");

        // hearts
        add(Command_Hearts + ".add", "Added %s hearts to %s");
        add(Command_Hearts + ".add_self", "Your hearts have been increased by %s");
        add(Command_Hearts + ".remove", "Taken %s hearts from %s");
        add(Command_Hearts + ".remove_self", "Your hearts have been decreased by %s");
        add(Command_Hearts + ".set", "Set %s hearts to %s");
        add(Command_Hearts + ".set_self", "Your hearts have been set to %s");

        // level
        add(Command_Level + ".set", "Set %s level to %s");
        add(Command_Level + ".set_self", "Your level is now %s");

        // material
        add(Command_Material + ".given", "Given x%s '%s' to %s");
        add(Command_Material + ".given_all", "Given all materials to %s");
        add(Command_Material + ".given_all_self", "You have been given all the materials");
        add(Command_Material + ".given_self", "You have been given x%s '%s'");
        add(Command_Material + ".removed", "Removed material '%s' from %s");
        add(Command_Material + ".removed_self", "x%s '%s' have been taken away from you");
        add(Command_Material + ".set", "Set x%s '%s' to %s");
        add(Command_Material + ".set_all", "Set all materials for %s to %s");
        add(Command_Material + ".set_all_self", "You have been set all the materials to %s");
        add(Command_Material + ".set_self", "Your '%s' have been set to x%s");
        add(Command_Material + ".taken_all", "Taken all materials from %s");
        add(Command_Material + ".taken_all_self", "Your materials have been taken away");
        add(Command_Material + ".unknown", "Material '%s' does not exist");

        // lux
        add(Command_Lux + ".add", "Added %s Lux to %s");
        add(Command_Lux + ".add_self", "Your Lux has been increased by %s");
        add(Command_Lux + ".remove", "Taken %s Lux from %s");
        add(Command_Lux + ".remove_self", "Your Lux has been decreased by %s");
        add(Command_Lux + ".set", "Set %s Lux to %s");
        add(Command_Lux + ".set_self", "Your Lux has been set to %s");

        // story
        add(Command_Story + ".visit", "The master has come for %s");
        add(Command_Story + ".reset", "Forgot the master's visit to %s");
        add(Command_Story + ".no_union", "%s has no union for a master to come from");
        add(Command_Story + ".no_room", "Nowhere around %s for the master to stand");

        // munny
        add(Command_Munny + ".add", "Added %s munny to %s");
        add(Command_Munny + ".add_self", "Your munny has been increased by %s");
        add(Command_Munny + ".remove", "Taken %s munny from %s");
        add(Command_Munny + ".remove_self", "Your munny has been decreased by %s");
        add(Command_Munny + ".set", "Set %s munny to %s");
        add(Command_Munny + ".set_self", "Your munny has been set to %s");

        // pay
        add(Command_Pay + ".not_enough", "You don't have enough munny (%s) to pay %s");
        add(Command_Pay + ".paid", "You paid %s munny to %s");
        add(Command_Pay + ".received", "You got %s munny from %s");

        // recipe
        add(Command_Recipe + ".given", "Added '%s' recipe to %s");
        add(Command_Recipe + ".given_all", "Added all recipes to %s");
        add(Command_Recipe + ".given_all_item", "Added all item recipes to %s");
        add(Command_Recipe + ".given_all_item_self", "You have been given all the item recipes");
        add(Command_Recipe + ".given_all_keyblade", "Added all keyblade recipes to %s");
        add(Command_Recipe + ".given_all_keyblade_self", "You have been given all the keyblade recipes");
        add(Command_Recipe + ".given_all_self", "You have been given all the recipes");
        add(Command_Recipe + ".given_self", "You have been given '%s' recipe");
        add(Command_Recipe + ".removed", "Removed recipe '%s' from %s");
        add(Command_Recipe + ".removed_self", "Your recipe '%s' has been taken away");
        add(Command_Recipe + ".taken_all", "Removed all recipes from %s");
        add(Command_Recipe + ".taken_all_item", "Removed all item recipes from %s");
        add(Command_Recipe + ".taken_all_item_self", "Your item recipes have been taken away");
        add(Command_Recipe + ".taken_all_keyblade", "Removed all keyblade recipes from %s");
        add(Command_Recipe + ".taken_all_keyblade_self", "Your keyblade recipes have been taken away");
        add(Command_Recipe + ".taken_all_self", "Your recipes have been taken away");
        add(Command_Recipe + ".unknown", "Recipe '%s' does not exist");

        // Teleporting
        add("kingdomkeys.teleport.returned_to", "You have been returned back to %s");
        add("kingdomkeys.teleport.teleported_to", "You have been teleported to %s");

        // Parties
        add("kingdomkeys.party.invitation", "You got an invitation to the party '%s'");

        // Gummi - ships, phone, hangar and blueprints
        add(Gummi_Hangar + ".area_width", "Width: %s");
        add(Gummi_Hangar + ".area_depth", "Depth: %s");
        add(Gummi_Hangar + ".stopped_redstone", "Charging stopped by a redstone signal");
        add(Gummi_Hangar + ".stopped_cores", "Charging stopped: more than one core on the plate");
        add(Gummi_Hangar + ".several_ships", "%s ships on the plate, leave only one to see it's data");
        add(Gummi_Hangar + ".cost_value", "Cost: %s");
        add(Gummi_Hangar + ".area.off", "Off");
        add(Gummi_Hangar + ".area.odd", "Odd");
        add(Gummi_Hangar + ".area.even", "Even");
        add(Gummi_Hangar + ".area.both", "Both");

        // Keyblades
        add("kingdomkeys.keyblade.data_missing.desc1", "If you see this then either the keyblade json is missing or failed to load");
        add("kingdomkeys.keyblade.data_missing.desc2", "If the file exists check the syntax, see builtin keyblades for examples");
        add("kingdomkeys.keyblade.data_missing.path", "It should be located in data/%s/keyblades/%s.json");
        add("kingdomkeys.keyblade.data_missing.path_generic", "It should be located in data/%s/keyblades/YOURKEYBLADEITEMNAMEHERE.json");
        add("kingdomkeys.keyblade.data_missing.title", "KEYBLADE DATA MISSING");
        add("kingdomkeys.keyblade.reach", "Reach +%s");

        // Castle Oblivion and cards
        add("kingdomkeys.card.door.warned_you", "I did warn you, saved you from crashing/breaking your world");
        add("kingdomkeys.card.map.enemies", "Enemies: %s");
        add("kingdomkeys.card.map.enemies_unknown", "Enemies: ?");
        add("kingdomkeys.card.map.not_working", "DOES NOT WORK YET");
        add("kingdomkeys.card.map.size", "Size: %s");
        add("kingdomkeys.card.map.size_unknown", "Size: ?");
        add("kingdomkeys.card.not_functional", "DO NOT USE, NOT FUNCTIONAL YET");
        add("kingdomkeys.castle_oblivion.name", "Castle Oblivion");
        add("kingdomkeys.castle_oblivion.peaceful", "Castle Oblivion does not work on peaceful difficulty");

        // Organization portals
        add("kingdomkeys.org_portal.belongs_to", "This portal belongs to %s");
        add("kingdomkeys.org_portal.yours_named", "This is your portal %s: %s");

        // Entities
        add("kingdomkeys.entity.nobody_of", "%s's Nobody");
        add("kingdomkeys.command.heartless.turned", "%s has fallen to darkness");
        add("kingdomkeys.command.heartless.restored", "%s has found their light again");
        add("kingdomkeys.command.heartless.already", "%s is already a Heartless");
        add("kingdomkeys.command.heartless.not", "%s is not a Heartless");
        add("kingdomkeys.heartless_form.fell.intro", "Your heart has fallen to darkness");
        add("kingdomkeys.heartless_form.fell.sub", "Find its light...");
        add("kingdomkeys.heartless_form.fell.sub_keyblade", "A Keyblade can set it free...");
        add("kingdomkeys.heartless_form.freed.intro", "Your heart has been set free");
        add("kingdomkeys.heartless_form.restored.intro", "You found your light");
        add("kingdomkeys.heartless_form.restored.sub", "But your Nobody still walks somewhere...");
        add("kingdomkeys.heartless_form.merged.intro", "You became one with your Nobody");
        add("kingdomkeys.heartless_form.merged.sub", "You are now part of the Organization XIII");
        add("kingdomkeys.memory_from_another_self.not_yours", "This memory belongs to someone else");
        add("kingdomkeys.memory_from_another_self.nothing_lost", "You have nothing left to recover");
        add("kingdomkeys.memory_from_another_self.recovered", "You take back what your Nobody carried");
        add("kingdomkeys.memory_from_another_self.use", "Right click to take back what you lost");
        add("kingdomkeys.memory_from_another_self.join", "Wearing the Organization robes, you will become one of its members instead");
        add("kingdomkeys.entity.training_dummy.iframes", "Invincibility frames %s");

        // Generic GUI
        add("kingdomkeys.gui.hud_editor.title", "HUD Editor");
        add("kingdomkeys.gui.config.color_picker", "Colour picker");
        add("kingdomkeys.gui.config.crown_height", "Crown height");
        add("kingdomkeys.gui.config.crown_position", "Crown position");
        add("kingdomkeys.gui.no_options", "No options");
        add("kingdomkeys.gui.pedestal.reset", "Reset");
        add("kingdomkeys.gui.weapon_unlock.equip", "Equip");
        add("kingdomkeys.gui.weapon_unlock.equipped", "Equipped");
        add("kingdomkeys.gui.weapon_unlock.unlock", "Unlock");
        add("kingdomkeys.gui.weapon_unlock.unlock_next", "Unlock & Next");
        add("kingdomkeys.gui.weapon_unlock.cost", "Hearts Cost: %s");
        add("kingdomkeys.gui.weapon_unlock.hearts", "Current Hearts: %s");

        // Datapack, loading and data errors
        add("kingdomkeys.data.version_adjusted", "Adjusted your data value from %s to version %s, all your abilities have been corrected");
        add("kingdomkeys.error.keyblade_missing_material", "Keyblade level data[%s] contains material(s) that are not present in the \"synthesis/materials\" tag you will be unable to upgrade this keyblade");
        add("kingdomkeys.error.recipe_missing_material", "Recipe[%s] contains material(s) that are not present in the \"synthesis/materials\" tag you will be unable to create this recipe");
        add("kingdomkeys.error.synthesis_tag_failed", "The synthesis/materials tag failed to load due to a broken datapack please fix any issues otherwise synthesis will not function, check the log for what is wrong");

        // Update notice on the title screen
        add("kingdomkeys.update.available", "Kingdom Keys %s is available (you have %s)");
        add("kingdomkeys.update.development", "Kingdom Keys %s - development build");
        add("kingdomkeys.update.links.title", "Kingdom Keys");
        add("kingdomkeys.update.links.body", "Version %s is available. Where do you want to download it from?");
        add("kingdomkeys.update.links.curseforge", "CurseForge");
        add("kingdomkeys.update.links.modrinth", "Modrinth");

        add(WarningInformation, "INFORMATION");
        add(WarningAP, "That change would leave you %s AP short for the abilities you have equipped. Turn some of them off first.");
        add(WarningSell, "You're about to sell x%s %s. Are you sure?");
        add(WarningPartyDisband, "'%s' will be disbanded for everyone in it. This can't be undone.");
        add(WarningPartyLeave, "You will leave '%s'.");
        add(WarningPartyKick, "%s will be removed from the party.");
        add(WarningShipOverwrite, "'%s' already exists and will be replaced, are you sure?");
        add(WarningBlueprintOverwrite, "The blueprint already has '%s', which will be replaced, are you sure?");
        add(WarningPlateOccupied, "There is already a gummi ship on the build plate, move it out of the way first.");
        add(WarningPlateNotClear, "The build area has to be clear to build a creative blueprint.");
        add(WarningBannedBlocks, "Structure contains banned blocks: ");
        add(WarningNoCore, "Structure doesn't contain a core");
        add(WarningSingleCore, "Structure must contain a single core, currently has ");
        add(WarningTooManyHastes, "Haste/G limit exceeded: %1$s out of %2$s");
        add(WarningMultiblockOutside, "A multiblock structure must fit completely inside the build area");
        add(WarningShipTooBig, "This Gummi Ship is too big");
        add(WarningFileUnreadable, "That file couldn't be read as a Gummi Ship");
        add(WarningFileTooBig, "That Gummi Ship is too big to send to the server");
        add(WarningBlueprintTooBig, "The blueprint is too big for this hangar");
        add(WarningStockFull, "Your inventory is full");
        add(WarningStruggleRange, "The arena has to stay within %s blocks of its board");
    }
}
