package online.kingdomkeys.kingdomkeys.data;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;

import javax.annotation.Nullable;
import java.util.*;

/** Every ship of each player. Apart from WorldData because that one is sent whole to the clients */
public class GummiShipData extends SavedData {

	public enum State {
		AWAY, STORED, WRECKED
	}

	public static class Ship {
		private UUID id;
		private State state = State.AWAY;
		private CompoundTag tag = new CompoundTag();
		private GlobalPos lastPos;
		private GummiShipEntity entity; // Only while it is loaded

		private Ship(UUID id) {
			this.id = id;
		}

		private void update(GummiShipEntity ship) {
			tag = new CompoundTag();
			ship.addAdditionalSaveData(tag);
			lastPos = GlobalPos.of(ship.level().dimension(), ship.blockPosition());
		}

		public UUID getID() {
			return id;
		}

		public State getState() {
			return state;
		}

		public CompoundTag getTag() {
			return tag;
		}

		public GlobalPos getLastPos() {
			return lastPos;
		}
	}

	private final Map<UUID, List<Ship>> ships = new HashMap<>();
	// Ships called while they were unloaded: the original must not come back when its chunk loads
	private final Set<UUID> replaced = new HashSet<>();

	public static GummiShipData get(MinecraftServer server) {
		return server.overworld().getDataStorage().computeIfAbsent(new Factory<>(GummiShipData::new, GummiShipData::load), "kingdomkeys_gummi_ships");
	}

	/** The ships of a player, up to date */
	public List<Ship> getShips(UUID owner) {
		List<Ship> list = ships.getOrDefault(owner, List.of());
		list.stream().filter(ship -> ship.entity != null).forEach(ship -> ship.update(ship.entity));
		return list;
	}

	@Nullable
	private Ship find(UUID owner, UUID id) {
		return ships.getOrDefault(owner, List.of()).stream().filter(ship -> ship.id.equals(id)).findFirst().orElse(null);
	}

	private Ship link(UUID owner, UUID id) {
		Ship ship = find(owner, id);
		if (ship == null) {
			ship = new Ship(id);
			ships.computeIfAbsent(owner, key -> new ArrayList<>()).add(ship);
		}
		setDirty();
		return ship;
	}

	public void onLoaded(GummiShipEntity entity) {
		if (entity.getOwnerID() != null && !isReplaced(entity)) {
			link(entity.getOwnerID(), entity.getUUID()).entity = entity;
		}
	}

	public void onUnloaded(GummiShipEntity entity) {
		Ship ship = find(entity.getOwnerID(), entity.getUUID());
		if (ship == null || ship.entity != entity) {
			return;
		}
		if (entity.getRemovalReason() != null && entity.getRemovalReason().shouldDestroy()) {
			ships.get(entity.getOwnerID()).remove(ship);
		} else {
			ship.update(entity);
			ship.entity = null;
		}
		setDirty();
	}

	public boolean isReplaced(GummiShipEntity ship) {
		return replaced.contains(ship.getUUID());
	}

	/** Takes the ship out of the world, keeping it for its owner */
	public void keep(GummiShipEntity entity, State state) {
		Ship ship = link(entity.getOwnerID(), entity.getUUID());
		ship.update(entity);
		ship.state = state;
		ship.entity = null;
		entity.kill();
	}

	/** Moves a ship that was saved in a Gummiphone, from when they were kept in the item */
	public void importStored(ServerPlayer player, CompoundTag tag) {
		Ship ship = link(player.getUUID(), UUID.randomUUID());
		ship.state = State.STORED;
		ship.tag = tag;
		ship.lastPos = GlobalPos.of(player.level().dimension(), player.blockPosition());
	}

	/** Brings a ship to the clicked block, or in front of the player if it does not fit. Returns what to tell the player */
	public Component call(ServerPlayer player, UUID id, Optional<BlockPos> clicked) {
		Ship ship = find(player.getUUID(), id);
		if (ship == null) {
			return Component.translatable("kingdomkeys.gummi.phone.nothing_to_call");
		}

		GummiShipEntity entity = ship.entity;
		if (entity != null && entity.getPassengers().stream().anyMatch(Player.class::isInstance)) {
			return Component.translatable("kingdomkeys.gummi.phone.occupied");
		}
		if (entity == null) {
			entity = new GummiShipEntity(ModEntities.TYPE_GUMMI_SHIP.get(), player.serverLevel());
			entity.readAdditionalSaveData(ship.tag);
			entity.refreshDimensions();
		}

		Vec3 spot = findSpot(player, entity, clicked);
		if (spot == null) {
			return Component.translatable("kingdomkeys.gummi.phone.no_room");
		}

		if (ship.entity != null) {
			entity.ejectPassengers();
			entity.changeDimension(new DimensionTransition(player.serverLevel(), spot, Vec3.ZERO, player.getYRot(), 0, moved -> ((GummiShipEntity) moved).sparkle()));
			return Component.translatable("kingdomkeys.gummi.phone.called");
		}

		State state = ship.state;
		ship.id = entity.getUUID();
		ship.state = State.AWAY;
		entity.moveTo(spot.x, spot.y, spot.z, player.getYRot(), 0);
		if (!player.serverLevel().addFreshEntity(entity)) {
			ship.id = id;
			ship.state = state;
			return Component.translatable("kingdomkeys.gummi.phone.no_room");
		}
		entity.sparkle();
		if (state == State.AWAY) {
			replaced.add(id);
		}
		setDirty();
		return Component.translatable(state == State.WRECKED ? "kingdomkeys.gummi.phone.wreck_recovered" : "kingdomkeys.gummi.phone.called");
	}

	@Nullable
	private static Vec3 findSpot(ServerPlayer player, GummiShipEntity ship, Optional<BlockPos> clicked) {
		if (clicked.isPresent()) {
			Vec3 spot = Vec3.atBottomCenterOf(clicked.get().above());
			if (fits(player.serverLevel(), ship, spot)) {
				return spot;
			}
		}

		// Far enough for the corner of the ship not to reach the player
		double distance = ship.getDimensions(Pose.STANDING).width() * 0.71 + 2;
		Vec3 front = player.position().add(Vec3.directionFromRotation(0, player.getYRot()).scale(distance));
		for (int up = 0; up <= 16; up++) {
			if (fits(player.serverLevel(), ship, front.add(0, up, 0))) {
				return front.add(0, up, 0);
			}
		}
		return null;
	}

	private static boolean fits(ServerLevel level, GummiShipEntity ship, Vec3 spot) {
		return level.noCollision(ship, ship.getDimensions(Pose.STANDING).makeBoundingBox(spot));
	}

	// A loaded ship changes all the time, so its data is taken again on every save
	@Override
	public boolean isDirty() {
		return super.isDirty() || ships.values().stream().flatMap(List::stream).anyMatch(ship -> ship.entity != null);
	}

	@Override
	public CompoundTag save(CompoundTag storage, HolderLookup.Provider provider) {
		ListTag shipList = new ListTag();
		for (UUID owner : ships.keySet()) {
			for (Ship ship : getShips(owner)) {
				CompoundTag entry = new CompoundTag();
				entry.putUUID("owner", owner);
				entry.putUUID("id", ship.id);
				entry.putString("state", ship.state.name());
				entry.put("ship", ship.tag);
				entry.put("pos", GlobalPos.CODEC.encodeStart(NbtOps.INSTANCE, ship.lastPos).getOrThrow());
				shipList.add(entry);
			}
		}
		storage.put("linked_ships", shipList);

		ListTag replacedList = new ListTag();
		replaced.forEach(id -> replacedList.add(NbtUtils.createUUID(id)));
		storage.put("replaced", replacedList);
		return storage;
	}

	private static GummiShipData load(CompoundTag storage, HolderLookup.Provider provider) {
		GummiShipData data = new GummiShipData();
		for (Tag tag : storage.getList("linked_ships", Tag.TAG_COMPOUND)) {
			CompoundTag entry = (CompoundTag) tag;
			Ship ship = new Ship(entry.getUUID("id"));
			ship.state = State.valueOf(entry.getString("state"));
			ship.tag = entry.getCompound("ship");
			ship.lastPos = GlobalPos.CODEC.parse(NbtOps.INSTANCE, entry.get("pos")).getOrThrow();
			data.ships.computeIfAbsent(entry.getUUID("owner"), key -> new ArrayList<>()).add(ship);
		}
		for (Tag tag : storage.getList("replaced", Tag.TAG_INT_ARRAY)) {
			data.replaced.add(NbtUtils.loadUUID(tag));
		}
		return data;
	}
}
