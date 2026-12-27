package online.kingdomkeys.kingdomkeys.network.cts;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.api.event.ItemUseEvent;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.entity.magic.FireBarrierEntity;
import online.kingdomkeys.kingdomkeys.item.KKPotionItem;
import online.kingdomkeys.kingdomkeys.network.Packet;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.stc.SCSyncPlayerData;
import online.kingdomkeys.kingdomkeys.util.Utils;
import online.kingdomkeys.kingdomkeys.world.HeartlessForm;

public record CSUseItemPacket(int slot, String target) implements Packet {

	public static final Type<CSUseItemPacket> TYPE = new Type<>(KingdomKeys.rl("cs_use_item"));

	public static final StreamCodec<FriendlyByteBuf, CSUseItemPacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.INT, CSUseItemPacket::slot,
			ByteBufCodecs.STRING_UTF8, CSUseItemPacket::target,
			CSUseItemPacket::new
	);

	public CSUseItemPacket(int slot) {
		this(slot, "");
	}

	@Override
	public void handle(IPayloadContext context) {
		// A Heartless has no keyblade, magic, forms or items
		if (HeartlessForm.isHeartless(context.player()) || FireBarrierEntity.isBusy(context.player())) {
			return;
		}

		Player player = context.player();
		PlayerData playerData = PlayerData.get(player);
		ItemStack equipped = playerData.getEquippedItem(slot);
		if (equipped == null || !(equipped.getItem() instanceof KKPotionItem potion)) {
			return;
		}

		Player targetEntity = target.isEmpty() ? player : Utils.getPlayerByName(player.level(), target);
		if (targetEntity == null) {
			player.displayClientMessage(Component.translatable("argument.entity.notfound.player"), true);
			return;
		}

        if (NeoForge.EVENT_BUS.post(new ItemUseEvent(player, potion)).isCanceled())
            return;

		potion.potionEffect(targetEntity);
		//AT maybe one day
		//playerData.equipItem(slot, Utils.takeFromBag(player, BagItem.Type.CONSUMABLES_BAG, potion));
		playerData.equipItem(slot, ItemStack.EMPTY);

		PacketHandler.sendTo(new SCSyncPlayerData(player), (ServerPlayer) player);
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
