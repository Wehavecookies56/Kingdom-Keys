package online.kingdomkeys.kingdomkeys.network.cts;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.menu.GummiHangarMenu;
import online.kingdomkeys.kingdomkeys.network.Packet;

public record CSSetHangarShipNamePacket(String name, int containerID) implements Packet {

	public static final Type<CSSetHangarShipNamePacket> TYPE = new Type<>(KingdomKeys.rl("cs_set_hangar_ship_name"));

	public static final StreamCodec<FriendlyByteBuf, CSSetHangarShipNamePacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.STRING_UTF8, CSSetHangarShipNamePacket::name,
			ByteBufCodecs.INT, CSSetHangarShipNamePacket::containerID,
			CSSetHangarShipNamePacket::new
	);

	@Override
	public void handle(IPayloadContext context) {
		Player player = context.player();
		if (player.containerMenu.containerId != containerID)
			return;

		((GummiHangarMenu) player.containerMenu).TE.setLastShipName(name);
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
