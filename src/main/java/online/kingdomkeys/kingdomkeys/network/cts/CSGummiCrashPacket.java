package online.kingdomkeys.kingdomkeys.network.cts;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.network.Packet;

public record CSGummiCrashPacket(int entityID, float speed) implements Packet {

	public static final Type<CSGummiCrashPacket> TYPE = new Type<>(KingdomKeys.rl("cs_gummi_crash"));

	public static final StreamCodec<FriendlyByteBuf, CSGummiCrashPacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.INT, CSGummiCrashPacket::entityID,
			ByteBufCodecs.FLOAT, CSGummiCrashPacket::speed,
			CSGummiCrashPacket::new
	);

	@Override
	public void handle(IPayloadContext context) {
		// Not a number would go through the clamp and leave the ship's damage broken
		if (Float.isFinite(speed) && context.player().level().getEntity(entityID) instanceof GummiShipEntity ship && ship.getControllingPassenger() == context.player()) {
			ship.crash(speed);
		}
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
