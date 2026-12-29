package online.kingdomkeys.kingdomkeys.network.cts;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.entity.block.GummiHangarTileEntity;
import online.kingdomkeys.kingdomkeys.menu.GummiHangarMenu;
import online.kingdomkeys.kingdomkeys.network.Packet;

public record CSResizeHangarAreaPacket(boolean bigger, int containerID) implements Packet {

	public static final Type<CSResizeHangarAreaPacket> TYPE = new Type<>(KingdomKeys.rl("cs_resize_hangar_area"));

	public static final StreamCodec<FriendlyByteBuf, CSResizeHangarAreaPacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.BOOL, CSResizeHangarAreaPacket::bigger,
			ByteBufCodecs.INT, CSResizeHangarAreaPacket::containerID,
			CSResizeHangarAreaPacket::new
	);

	@Override
	public void handle(IPayloadContext context) {
		Player player = context.player();
		if (player.containerMenu.containerId != containerID)
			return;

		GummiHangarTileEntity hangar = ((GummiHangarMenu) player.containerMenu).TE;
		if (bigger || hangar.canShrinkArea(hangar.plateBounds())) {
			hangar.resizeArea(bigger);
		}
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
