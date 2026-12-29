package online.kingdomkeys.kingdomkeys.network.cts;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiHangarBlock;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.item.GummiShipBlueprintItem;
import online.kingdomkeys.kingdomkeys.item.ModComponents;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.menu.GummiHangarMenu;
import online.kingdomkeys.kingdomkeys.network.Packet;
import online.kingdomkeys.kingdomkeys.network.stc.SCShowWarning;
import online.kingdomkeys.kingdomkeys.util.Utils;

import static online.kingdomkeys.kingdomkeys.block.gummi.GummiHangarBlock.DISPLAY_BLUEPRINT;

public record CSImportExportGummiShip(String name, int containerID, boolean export) implements Packet {

	public static final Type<CSImportExportGummiShip> TYPE = new Type<>(KingdomKeys.rl("cs_import_export_gummi_ship"));

	public static final StreamCodec<FriendlyByteBuf, CSImportExportGummiShip> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.STRING_UTF8, CSImportExportGummiShip::name,
			ByteBufCodecs.INT, CSImportExportGummiShip::containerID,
			ByteBufCodecs.BOOL, CSImportExportGummiShip::export,
			CSImportExportGummiShip::new
	);

	@Override
	public void handle(IPayloadContext context) {
		Player player = context.player();
		if (player.containerMenu.containerId != containerID)
			return;

		GummiHangarMenu container = (GummiHangarMenu) player.containerMenu;
		ItemStack stack = container.getItems().getFirst();

		BlockPos origin = container.TE.getBlockPos();
		Level level = player.level();

		BlockState hangar = level.getBlockState(origin);
		GummiStructure struct = Utils.getGummiStructureWithFacing(player.getUUID(), name, level, origin, hangar.getValue(GummiHangarBlock.FACING), container.TE.getAreaSize());

		if(export) {
			if (GummiShipBlueprintItem.isBlueprint(stack)) {
				stack.set(ModComponents.GUMMI_STRUCTURE, struct.withoutBlockEntities());
				stack.set(ModComponents.BLUEPRINT_NAME, name);
				container.TE.placeBlueprint();
			}
		} else {
			//IMPORT
			GummiStructure blueprint = stack.get(ModComponents.GUMMI_STRUCTURE);

			// The creative blueprint directly builds it
			if (GummiShipBlueprintItem.isCreative(stack) && blueprint != null) {
				int hangarSize = container.TE.getAreaSize();
				if (Utils.occupiedBounds(struct) != null || Utils.getAmountOfGummiShipsInBuildPlate(level, origin, hangar.getValue(GummiHangarBlock.FACING), hangarSize) > 0) {
					SCShowWarning.send(player, Component.translatable(Strings.WarningPlateNotClear), ModSounds.error.get());
					return;
				}

				GummiStructure fitted = Utils.resizeStructure(blueprint, hangarSize);

				if (fitted == null) {
					Component warning = Component.translatable(Strings.WarningBlueprintTooBig);
					player.sendSystemMessage(warning);
					SCShowWarning.send(player, warning, ModSounds.error.get());
					return;
				}

				Utils.placeGummiStructure(level, origin, hangar.getValue(GummiHangarBlock.FACING), hangarSize, fitted, null);
				container.TE.useBlueprintName();
				return;
			}

			level.setBlockAndUpdate(origin,hangar.setValue(DISPLAY_BLUEPRINT, !hangar.getValue(DISPLAY_BLUEPRINT)));
			if (!hangar.getValue(DISPLAY_BLUEPRINT)) {
				container.TE.loadBlueprint();
			}
		}
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}