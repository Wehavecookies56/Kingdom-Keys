package online.kingdomkeys.kingdomkeys.datagen.provider;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiStats;
import online.kingdomkeys.kingdomkeys.datagen.builder.GummiStatsBuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class GummiStatsProvider implements DataProvider {

	private final PackOutput.PathProvider pathProvider;

	public GummiStatsProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "gummi_stats");
	}

	public static Map<String, GummiStats> stats() {
		Map<String, GummiStats> stats = new LinkedHashMap<>();

		String[] shapes = {"cube", "wedge", "pyramid", "inner_corner", "cylinder", "pie", "round_corner", "cone", "dome", "square_pyramid", "square_pyramid_base", "square_pyramid_tip", "steep_wedge_base", "steep_wedge_tip", "triangular_pyramid", "triangular_pyramid_base", "triangular_pyramid_tip"};
		String[] tiers = {"gummi_", "shell_gummi_", "dispel_gummi_"};
		int[][] armour = {{5, 3, 3, 4, 4, 4, 3, 3, 3, 3, 4, 3, 4, 3, 3, 3, 3}, {10, 5, 5, 7, 7, 7, 5, 5, 5, 5, 7, 5, 7, 5, 5, 5, 5}, {15, 7, 7, 12, 12, 12, 7, 7, 7, 7, 12, 7, 12, 7, 7, 7, 7}};

		for (int tier = 0; tier < tiers.length; tier++) {
			for (int shape = 0; shape < shapes.length; shape++) {
				stats.put(tiers[tier] + shapes[shape], new GummiStatsBuilder().weight(1).armour(armour[tier][shape]).cost(tier + 1).build());
			}
		}

		stats.put("gummi_fire", weapon(40).firepower(36).fuelPerShot(35).cooldown(4).build());
		stats.put("gummi_fira", weapon(50).firepower(47).fuelPerShot(41).cooldown(5).build());
		stats.put("gummi_firaga", weapon(60).firepower(60).fuelPerShot(47).cooldown(6).build());
		stats.put("gummi_firaga2", weapon(60).firepower(60).fuelPerShot(47).cooldown(6).build());
		stats.put("gummi_blizzard", weapon(70).firepower(54).fuelPerShot(71).cooldown(6).build());
		stats.put("gummi_blizzara", weapon(110).firepower(90).fuelPerShot(108).cooldown(8).build());
		stats.put("gummi_blizzaga", weapon(150).firepower(136).fuelPerShot(145).cooldown(10).build());
		stats.put("gummi_blizzaga2", weapon(150).firepower(136).fuelPerShot(145).cooldown(10).build());
		stats.put("gummi_gravity", weapon(70).firepower(80).fuelPerShot(145).cooldown(9).build());
		stats.put("gummi_gravira", weapon(110).firepower(130).fuelPerShot(155).cooldown(12).build());
		stats.put("gummi_graviga", weapon(150).firepower(180).fuelPerShot(165).cooldown(15).build());
		stats.put("gummi_graviga2", weapon(150).firepower(180).fuelPerShot(165).cooldown(15).build());
		stats.put("gummi_water", weapon(50).firepower(36).build());
		stats.put("gummi_watera", weapon(70).firepower(45).build());
		stats.put("gummi_waterga", weapon(90).firepower(54).build());
		stats.put("gummi_waterga2", weapon(90).firepower(54).build());

		stats.put("gummi_vernier", engine(24).topSpeed(80).lowSpeed(60).horsepower(10).build());
		stats.put("gummi_thruster", engine(32).topSpeed(90).lowSpeed(70).horsepower(20).build());
		stats.put("gummi_booster", engine(32).topSpeed(100).lowSpeed(80).horsepower(30).build());
		stats.put("gummi_flare", engine(40).topSpeed(110).lowSpeed(90).horsepower(30).build());
		stats.put("gummi_holy", engine(45).topSpeed(120).lowSpeed(100).horsepower(80).build());

		stats.put("gummi_haste", new GummiStatsBuilder().weight(1).armour(1).cost(20).build());

		stats.put("gummi_aero_square", new GummiStatsBuilder().weight(1).armour(1).cost(2).mobility(10).build());
		stats.put("gummi_aero_triangle", new GummiStatsBuilder().weight(1).armour(1).cost(2).mobility(5).build());

		stats.put("gummi_bubble_helm", new GummiStatsBuilder().weight(2).armour(40).build());
		stats.put("gummi_mini_helm", new GummiStatsBuilder().weight(2).armour(20).build());

		return stats;
	}

	private static GummiStatsBuilder weapon(int cost) {
		return new GummiStatsBuilder().weight(1).armour(1).cost(cost);
	}

	private static GummiStatsBuilder engine(int cost) {
		return new GummiStatsBuilder().weight(1).armour(1).cost(cost);
	}

	@Override
	public CompletableFuture<?> run(CachedOutput cache) {
		CompletableFuture<?>[] futures = stats().entrySet().stream().map(entry -> {
			JsonElement json = GummiStats.CODEC.encodeStart(JsonOps.INSTANCE, entry.getValue()).getOrThrow();
			return DataProvider.saveStable(cache, json, pathProvider.json(KingdomKeys.rl(entry.getKey())));
		}).toArray(CompletableFuture[]::new);

		return CompletableFuture.allOf(futures);
	}

	@Override
	public String getName() {
		return "Kingdom Keys Gummi Stats";
	}
}
