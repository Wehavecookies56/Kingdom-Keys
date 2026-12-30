## Added:
* Custom sky for the Ocean Between, with nebulae, twinkling stars and shooting stars.
* Routes of speed rings between worlds: flying through a ring propels the ship along the route. A route shows up once you know both worlds.
* Heartless gummi ships in the Ocean Between: every few seconds a wave may attack ships flying far from any world.
  * They drop gummi meteor fragments and sometimes electrum or mythril shards, straight into the pilot's inventory.
  * Their health is the armor of their ship and their damage the offense of its weapons.
  * They may also drop the blueprint of their ship, a 2% chance by default. CommonConfig gummiBlueprintDropChance changes it.
  * Can be turned off with ServerConfig gummiEnemies.
* Six enemy ship designs. Datapacks can add more by saving a ship in the Gummi Hangar and placing its file in data/<namespace>/gummi_enemies.
  * They need a core, a cockpit and 512 blocks at most.
* Crashing into meteorites in the Ocean Between makes the ship bounce and take damage, more the faster it was going.
  * The damage can be turned off with ServerConfig gummiCrashDamage.
* Damage taken from enemy ships and crashes repairs itself after 10 seconds without taking more.
  * Any other damage still has to be repaired at a hangar.
* Aiming sight when flying in third person, showing where the shots will go. It locks onto enemy ships close to it and the shots follow them.
  * The third person camera flies higher and further back, so the ship does not cover the sight.
* Gummi Ship engine sound that changes pitch with speed, and a boost sound for the boost key and speed rings.
* Wider FOV (follows the FOV Effects option) and speed lines while boosting.
* ServerConfig gummiDirectionalEngines (off by default) makes Gummi Ships move only the ways their engines push them.
  * Flying forward needs an engine at the back, climbing needs one underneath, and the same for the other directions. Turning needs none.
  * The boost needs an engine pushing forward, and the roll only moves the ship sideways with an engine pushing that way.
  * Only the flames of the engines pushing the way the ship moves grow, instead of all of them. The rest stay low.
* ServerConfig gummiWeaponsFireTogether (off by default) makes all the weapons of a Gummi Ship fire at once, each one again after its own cooldown, instead of taking turns.
  * Datapacks can change the cooldown of each weapon with "cooldown", in ticks, in its gummi_stats file. Fire weapons are the fastest and gravity ones the slowest.
* Destroyed Gummi Ships are no longer lost: their owner can call them back with the Gummiphone, almost broken and without fuel.
  * It also works for ships that fall into the void.
  * ServerConfig gummiShipLoss changes it: WRECK (default), DROP (breaks into its blocks, as before) or KEEP (comes back repaired and with its fuel).
* The Gummiphone opens a menu with all your Gummi Ships, showing whether they are stored, away or wrecked, their health, fuel and last position.
  * Choosing one brings it to you, even from another dimension. It does not work right after taking damage or while someone is on board.
* ServerConfig gummiHangarUpgradePrices sets the munny price of each Gummi Hangar level and, with the amount of prices, the highest level they can be upgraded to.
  * Fewer prices limit the size of the ships, and more prices allow bigger ones, up to 25x25x25. By default it is the same as before.
  * Hangars that are already over the limit keep their level.
* Two buttons to rotate the ship being built 90º clockwise or counterclockwise in the hangar.
* Button to center the ship being built in the hangar.
* Button to set the width and depth lines of the hangar to odd or even automatically, matching the ship being built.
* Eight new gummi block shapes, in every color and with Shell and Dispel versions: Square Pyramid, Square Pyramid Base, Square Pyramid Tip, Steep Wedge Base, Steep Wedge Tip, Triangular Pyramid, Triangular Pyramid Base and Triangular Pyramid Tip.
  * Each base and tip are the two halves of a shape two blocks tall, so placing the tip on the base completes it.
  * Sneak while placing a steep wedge to lay it on its back.
  * Like the other shapes, they are made in the stonecutter and can be dyed.
* Firaga/G, Blizzaga/G, Graviga/G and Waterga/G: 2x2 weapons stronger than Fira/G, Blizzara/G, Gravira/G and Watera/G.
  * Each one has a G-02 version with the cannon pointing forward, like Fira/G. They are crafted by placing their G1 variant in a crafting table.
* Haste/G: 1x1x2 gummi block that lets the ship use the boost, dyeable, limit of 3.
  * Each one on board stores a boost, up to three, which come back one at a time.
  * On a wall it is placed towards the side of the block aimed at, so it can also be upright.
* Hologram of the gummi block in hand, showing where and which way it will be placed. It also works with cockpits, engines and weapons.
  * There is no hologram when the block does not fit, like big engines without enough room.
  * Can be turned off with ClientConfig gummiPlacementPreview.
* Rising Water: works like water but its waterfalls flow upwards.
  * Its bucket is crafted with a water bucket and a Gravity or Zero Gravity spell.
  * It lifts players and mobs at the same speed they would sink in normal water, and its current pulls towards the waterfall.
  * Sneak to go down.
* The labels of the equipment menu with several slots (Weapon, Magic, Accessories, Armor and Items) can be clicked to collapse them into their first slot.
* 3D model for Aced's Keyblade, made by Jun (makaihana975).
* [EFM] Terra, Aqua, Ventus, Roxas (one handed) and Roxas (two handed, KH2) combat styles, each with its own idle, walk, run and combo animations.

## Changed:
* [EFM] The old KH2 Roxas dual combat style is now the KH Days dual style.
* The Ocean Between is now brighter.
* The boost of the Gummi Ships needs a Haste/G on board. Without it, the HUD does not show the boost.
  * Water weapons only work while boosting, so they need it too.
* Gummi Ship engines have a glowing flame instead of flame particles. It grows with the engine power in use, and gets much longer while boosting.
  * Small engines (Vernier and Thruster) burn reddish orange and the bigger ones violet.
* Gummi Ships refuel much faster compared to the fuel they use.
  * Gummi Hangars burn furnace fuel 5 times faster and pass it to the ship 4 times faster.
* Stored Gummi Ships are saved per player instead of in the Gummiphone, so there is no limit of one and losing the phone does not lose them.
  * A ship already stored in a Gummiphone moves to its owner when they use it.
* Gummi Ships can be taken out without clicking on a block, like in the Ocean Between.
* The area button of the Gummi Hangar has now been splitted into two, one for the width and one for the depth, each with a Both option.
* New interface for the Gummi Hangar, with a page for the ship, one for blueprints and ship files, and one for the settings of the build area.
  * Shows a spinning 3D preview of the ship or blueprint.
  * The panel with the stats can be collapsed, and also shows blueprints and finished ships.
  * The build area can be set smaller than the level of the hangar.
  * The hangar remembers the name typed for the ship.
  * Saving over a blueprint that already has a ship asks for confirmation.
  * Loading a blueprint or a ship file also gives its name to the ship.
  * The build area has to be clear to build a creative blueprint.
* The Load File screen of the Gummi Hangar uses the same scrollbar as the menus.
* Gummi blocks have a single stonecutter recipe each, which takes any other shape, instead of one per shape. Recipe ids now end in _from_stonecutting, for datapacks that change them. Down from 4064 recipes to 848, new shapes included (they would have been 14176).
* Dyeing Gummi Boosters, Holys and Flares has a single recipe per color, which takes any other color, instead of one per pair of colors. Recipe ids now end in _from_dye. Down from 720 recipes to 48.
* Remade the visual effects of several magics: Fire, Blizzard, Water, Cure, Aero, Gravity, Warp, Reflect, Esuna, Fire Barrier, Raging Storm, Thundaga Shot, Deep Freeze, Zero Gravity, Blackout, Poison, Bind, Confuse, Mini and Slow spells, which used particles before.
  * Stop and Ignite now have one too.
* Wisdom Form leaves a trail of blue sparks rising from the ground, instead of dust particles.
* Obtained item notifications add up when they are the same item (x3 and x2 show as a single x5), so the queue is shorter.

## Fixed:
* Gummi Ships Could get fully repaired when their chunk was reloaded or when travelling to another dimension.
* Crash or failed import when loading a ship file that is not a cube (different width, height and depth).
* Gummi Hangars from older versions lost their blueprint and fuel when loading the world.
* The hologram of a blueprint no longer moves when the Gummi Hangar is upgraded or its area resized.
* [EFM] Antiform no longer floats above the ground when standing, walking and running.
* [EFM] Combo Plus, Negative Combo and Finishing Plus did not work properly.
* Zero Gravity did not hold targets properly when several were affected at once.
* In multiplayer, on rare occasions a player's Grand Magic could turn into another player's.
* Luxord's cards always dealt the minimum damage without Lucky Strike. Now it adds 20% per ability on top of the magic damage.
* Shotlock cooldown went down faster in singleplayer and with other players nearby.
* While in a party with another member online, players took full damage as if they had no defense, resistances or protection abilities, so they were knocked out by hits they should have survived.
* Accessories over the maximum allowed still gave their AP, strength and magic.
* Air Step position was one block off in negative coordinates.
* Glowing from any source was removed when touching the ground. Now only the one from the wall grab is.
* Experience Boost was applied twice to the experience from kills.
* Mobs of the highest levels could drop Tier D recipes instead of SSS ones.
* Drops set to 0% in the config still had a 1% chance, and the drops from Castle Oblivion rooms had 1% less than configured.
* Enchanted items could be lost, or fail to save, inside treasure chests and in the items waiting for inventory space.
* Taking more materials than fit in the inventory deleted the rest. Now they stay in storage.
* Using a map card from the cards bag consumed the whole stack instead of one card.
* Party invitations did not reach players in other dimensions.
* Using a potion on a player who is no longer online failed without any message.
* Opening and closing doors with a keyblade had the sounds swapped.
* Coming back from the End healed the player completely.
