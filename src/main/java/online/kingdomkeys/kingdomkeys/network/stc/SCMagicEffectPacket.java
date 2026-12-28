package online.kingdomkeys.kingdomkeys.network.stc;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.client.ClientPacketHandler;
import online.kingdomkeys.kingdomkeys.network.Packet;

/** Effect of a spell, that follows the entity if there is one */
public record SCMagicEffectPacket(MagicType magicType, int entity, Vec3 pos, float size, int color) implements Packet {

	public enum MagicType {
		REFLECT(9), GRAVITY(18), WARP(22), WATER(14), CURE(28), ESUNA(28), FIRE(14), THUNDER(10), ICE(22), ICICLES(32), ZERO_GRAVITY(26), STATUS(18);

		public final int ticks;

		MagicType(int ticks) {
			this.ticks = ticks;
		}
	}

	public SCMagicEffectPacket(MagicType magicType, Vec3 pos, float size) {
		this(magicType, pos, size, 0xFFFFFF);
	}

	public SCMagicEffectPacket(MagicType magicType, Vec3 pos, float size, int color) {
		this(magicType, -1, pos, size, color);
	}

	public SCMagicEffectPacket(MagicType magicType, LivingEntity entity, float size) {
		this(magicType, entity.getId(), entity.position(), size, 0xFFFFFF);
	}

	public static final Type<SCMagicEffectPacket> TYPE = new Type<>(KingdomKeys.rl("sc_magic_effect"));

	public static final StreamCodec<FriendlyByteBuf, SCMagicEffectPacket> STREAM_CODEC = StreamCodec.of(
			(buf, packet) -> {
				buf.writeEnum(packet.magicType);
				buf.writeVarInt(packet.entity);
				buf.writeVec3(packet.pos);
				buf.writeFloat(packet.size);
				buf.writeInt(packet.color);
			},
			buf -> new SCMagicEffectPacket(buf.readEnum(MagicType.class), buf.readVarInt(), buf.readVec3(), buf.readFloat(), buf.readInt())
	);

	@Override
	public void handle(IPayloadContext context) {
		if (FMLEnvironment.dist.isClient()) {
			ClientPacketHandler.addMagicEffect(this);
		}
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
