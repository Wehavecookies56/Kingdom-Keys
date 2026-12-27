package online.kingdomkeys.kingdomkeys.network.cts;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.data.GummiShipData;
import online.kingdomkeys.kingdomkeys.item.ModItems;
import online.kingdomkeys.kingdomkeys.network.Packet;

import java.util.Optional;
import java.util.UUID;

public record CSCallGummiShip(UUID id, Optional<BlockPos> clicked) implements Packet {

	public static final Type<CSCallGummiShip> TYPE = new Type<>(KingdomKeys.rl("cs_call_gummi_ship"));

	private static final int COOLDOWN = 100;

	public static final StreamCodec<ByteBuf, CSCallGummiShip> STREAM_CODEC = StreamCodec.composite(
			UUIDUtil.STREAM_CODEC, CSCallGummiShip::id,
			ByteBufCodecs.optional(BlockPos.STREAM_CODEC), CSCallGummiShip::clicked,
			CSCallGummiShip::new
	);

	@Override
	public void handle(IPayloadContext context) {
		ServerPlayer player = (ServerPlayer) context.player();
		if (!player.isHolding(ModItems.gummiPhone.get()) || player.getCooldowns().isOnCooldown(ModItems.gummiPhone.get())) {
			return;
		}
		// Only remembers the damage of the last 2 seconds
		if (player.getLastDamageSource() != null) {
			player.displayClientMessage(Component.translatable("kingdomkeys.gummi.phone.in_combat"), true);
			return;
		}

		Optional<BlockPos> reachable = clicked.filter(pos -> player.canInteractWithBlock(pos, 4));
		player.displayClientMessage(GummiShipData.get(player.server).call(player, id, reachable), true);
		player.getCooldowns().addCooldown(ModItems.gummiPhone.get(), COOLDOWN);
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
