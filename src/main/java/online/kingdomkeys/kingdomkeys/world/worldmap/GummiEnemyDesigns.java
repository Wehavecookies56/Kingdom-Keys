package online.kingdomkeys.kingdomkeys.world.worldmap;

import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiCockpitBlock;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiCoreBlock;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;

import java.io.InputStream;
import java.util.*;
import java.util.stream.Stream;

/**
 * Enemy ships, in the same format the gummi hangar saves, from every data/&lt;namespace&gt;/gummi_enemies.
 * Each needs a core and a cockpit.
 */
public final class GummiEnemyDesigns {

	private static final String FOLDER = "gummi_enemies";
	private static final long SIZE_LIMIT = 2 * 1024 * 1024;
	// Every enemy sends its whole design to the client and draws it block by block
	private static final int MAX_BLOCKS = 512;

	private GummiEnemyDesigns() {}

	/** Null when there is no design to pick from */
	public static CompoundTag random(ServerLevel level) {
		return Util.getRandomSafe(load(level), level.random).orElse(null);
	}

	public static List<CompoundTag> load(ServerLevel level) {
		List<CompoundTag> found = new ArrayList<>();
		level.getServer().getResourceManager().listResources(FOLDER, path -> path.getPath().endsWith(".nbt")).forEach((path, resource) -> {
			try (InputStream in = resource.open()) {
				add(found, NbtIo.readCompressed(in, NbtAccounter.create(SIZE_LIMIT)), level, path.toString());
			} catch (Exception failed) {
				KingdomKeys.LOGGER.error("Could not read the enemy ship at {}", path, failed);
			}
		});
		return found;
	}

	private static void add(List<CompoundTag> found, CompoundTag tag, ServerLevel level, String name) {
		GummiStructure structure = new GummiStructure(level.registryAccess(), tag);
		int blocks = countBlocks(structure);
		if (blocks > MAX_BLOCKS || !has(structure, GummiCoreBlock.class) || !has(structure, GummiCockpitBlock.class)) {
			KingdomKeys.LOGGER.warn("Skipping enemy ship {}: it needs a core, a cockpit and at most {} blocks", name, MAX_BLOCKS);
			return;
		}
		found.add(tag);
	}

	private static boolean has(GummiStructure structure, Class<?> type) {
		return blocks(structure).anyMatch(state -> type.isInstance(state.getBlock()));
	}

	public static int countBlocks(GummiStructure structure) {
		return (int) blocks(structure).count();
	}

	private static Stream<BlockState> blocks(GummiStructure structure) {
		return Arrays.stream(structure.getBlocks()).flatMap(Arrays::stream).flatMap(Arrays::stream).filter(state -> state != null && !state.isAir());
	}
}
