## Added:
* Heartless gummi ships in the Ocean Between: every few seconds a small wave may attack ships flying far from any world.
  * They drop gummi meteor fragments and sometimes electrum or mythril shards, straight into the pilot's inventory.
  * Can be turned off with ServerConfig gummiEnemies.
* Five enemy ship designs. Datapacks can add more by saving a ship in the Gummi Hangar and placing its file in data/<namespace>/gummi_enemies.
  * They need a core, a cockpit and 512 blocks at most.
* Routes of speed rings between worlds: flying through a ring propels the ship along the route. A route shows up once you know both worlds.
* Crashing into meteorites in the Ocean Between makes the ship bounce and take damage, more the faster it was going.
  * The damage can be turned off with ServerConfig gummiCrashDamage.
* Damage taken from enemy ships and crashes repairs itself after 10 seconds without taking more.
  * Any other damage still has to be repaired at a hangar.
* Aiming sight when flying in third person, showing where the shots will go. It locks onto enemy ships close to it and the shots follow them.
* Custom sky for the Ocean Between, with nebulae, twinkling stars and shooting stars.
* Gummi Ship engine sound that changes pitch with speed, and a boost sound for the boost key and speed rings.
* Wider FOV (follows the FOV Effects option) and speed lines while boosting.

## Changed:
* Gummi Ship engines have a glowing flame instead of flame particles. It grows with the engine power in use, and gets much longer while boosting.
  * Small engines (Vernier and Thruster) burn reddish orange and the bigger ones violet.
* The Ocean Between is now brighter.
* Obtained item notifications add up when they are the same item (x3 and x2 show as a single x5), so the queue is shorter.
* The Load File screen of the Gummi Hangar uses the same scrollbar as the menus.

## Fixed:
* Crash or failed import when loading a ship file that is not a cube (different width, height and depth).
