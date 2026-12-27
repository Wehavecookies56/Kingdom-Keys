package online.kingdomkeys.kingdomkeys.network.stc;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.NbtIo;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.client.ClientPacketHandler;
import online.kingdomkeys.kingdomkeys.data.GummiShipData;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.network.Packet;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Opens the list of ships of the player, with the block they clicked if any */
public record SCOpenGummiPhone(List<LinkedShip> ships, Optional<BlockPos> clicked) implements Packet {

	/** The structure goes compressed, like in the ship files */
	public record LinkedShip(UUID id, GummiShipData.State state, byte[] structure, float damage, int fuel, GlobalPos lastPos) {
		public static final StreamCodec<ByteBuf, LinkedShip> STREAM_CODEC = StreamCodec.composite(
				UUIDUtil.STREAM_CODEC, LinkedShip::id,
				ByteBufCodecs.VAR_INT.map(i -> GummiShipData.State.values()[i], GummiShipData.State::ordinal), LinkedShip::state,
				ByteBufCodecs.BYTE_ARRAY, LinkedShip::structure,
				ByteBufCodecs.FLOAT, LinkedShip::damage,
				ByteBufCodecs.VAR_INT, LinkedShip::fuel,
				GlobalPos.STREAM_CODEC, LinkedShip::lastPos,
				LinkedShip::new
		);
	}

	public static final Type<SCOpenGummiPhone> TYPE = new Type<>(KingdomKeys.rl("sc_open_gummi_phone"));

	public static final StreamCodec<ByteBuf, SCOpenGummiPhone> STREAM_CODEC = StreamCodec.composite(
			LinkedShip.STREAM_CODEC.apply(ByteBufCodecs.list()), SCOpenGummiPhone::ships,
			ByteBufCodecs.optional(BlockPos.STREAM_CODEC), SCOpenGummiPhone::clicked,
			SCOpenGummiPhone::new
	);

	public static void send(ServerPlayer player, Optional<BlockPos> clicked) {
		List<LinkedShip> linked = new ArrayList<>();
		for (GummiShipData.Ship ship : GummiShipData.get(player.server).getShips(player.getUUID())) {
			GummiStructure structure = new GummiStructure(player.registryAccess(), ship.getTag().getCompound("data"));
			ByteArrayOutputStream bytes = new ByteArrayOutputStream();
			try {
				NbtIo.writeCompressed(structure.withoutBlockEntities().serializeNBT(player.registryAccess()), bytes);
			} catch (IOException e) {
				KingdomKeys.LOGGER.error("Could not send gummi ship {}", structure.getName(), e);
				continue;
			}
			linked.add(new LinkedShip(ship.getID(), ship.getState(), bytes.toByteArray(), ship.getTag().getFloat("damage"), ship.getTag().getInt("fuel"), ship.getLastPos()));
		}
		PacketHandler.sendTo(new SCOpenGummiPhone(linked, clicked), player);
	}

	@Override
	public void handle(IPayloadContext context) {
		if (FMLEnvironment.dist.isClient()) {
			ClientPacketHandler.openGummiPhone(this);
		}
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
