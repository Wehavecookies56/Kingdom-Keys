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

public record CSDetectHangarLinesPacket(int containerID) implements Packet {

	public static final Type<CSDetectHangarLinesPacket> TYPE = new Type<>(KingdomKeys.rl("cs_detect_hangar_lines"));

	public static final StreamCodec<FriendlyByteBuf, CSDetectHangarLinesPacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.INT,
			CSDetectHangarLinesPacket::containerID,
			CSDetectHangarLinesPacket::new
	);

	@Override
	public void handle(IPayloadContext context) {
		Player player = context.player();
		if (player.containerMenu.containerId != containerID)
			return;

		GummiHangarMenu container = (GummiHangarMenu) player.containerMenu;
		container.TE.detectArea();
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
