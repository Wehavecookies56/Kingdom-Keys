package online.kingdomkeys.kingdomkeys.client.gui.container;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.data.GummiShipData;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.CSCallGummiShip;
import online.kingdomkeys.kingdomkeys.network.stc.SCOpenGummiPhone;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GummiPhoneScreen extends GummiShipGridScreen<SCOpenGummiPhone.LinkedShip> {

	private final SCOpenGummiPhone message;

	public GummiPhoneScreen(SCOpenGummiPhone message) {
		super("kingdomkeys.gummi.phone.title", Color.CYAN, null);
		this.message = message;
	}

	@Override
	protected void loadShips() {
		for (SCOpenGummiPhone.LinkedShip ship : message.ships()) {
			addShip(null, ship.structure(), ship);
		}
	}

	@Override
	protected Component emptyMessage() {
		return Component.translatable("kingdomkeys.gummi.phone.no_ship");
	}

	private static Component state(GummiShipData.State state) {
		return switch (state) {
			case AWAY -> Component.translatable("kingdomkeys.gummi.phone.state.away").withStyle(ChatFormatting.AQUA);
			case STORED -> Component.translatable("kingdomkeys.gummi.phone.state.stored").withStyle(ChatFormatting.GREEN);
			case WRECKED -> Component.translatable("kingdomkeys.gummi.phone.state.wrecked").withStyle(ChatFormatting.RED);
		};
	}

	@Override
	protected Component label(Cell<SCOpenGummiPhone.LinkedShip> cell) {
		return state(cell.data().state());
	}

	@Override
	protected List<Component> tooltip(Cell<SCOpenGummiPhone.LinkedShip> cell) {
		SCOpenGummiPhone.LinkedShip ship = cell.data();
		GummiStructure structure = cell.structure();
		int armour = Utils.getShipStats(structure).armour();

		List<Component> lines = new ArrayList<>();
		lines.add(Component.literal(cell.name()));
		lines.add(state(ship.state()));
		lines.add(Component.translatable("kingdomkeys.gummi.phone.health").append(Math.max(0, Math.round(armour - ship.damage())) + "/" + armour).withStyle(ChatFormatting.GRAY));
		if (ModConfigs.SERVER.gummiShipFuelSystem.get()) {
			lines.add(Component.translatable("kingdomkeys.gummi.phone.fuel").append(ship.fuel() + "/" + GummiShipEntity.getMaxFuelForSize(structure.getWidth())).withStyle(ChatFormatting.GRAY));
		}
		if (ship.state() == GummiShipData.State.AWAY) {
			BlockPos pos = ship.lastPos().pos();
			lines.add(Component.literal(ship.lastPos().dimension().location().getPath().replace('_', ' ') + " (" + pos.toShortString() + ")").withStyle(ChatFormatting.DARK_GRAY));
		}
		return lines;
	}

	@Override
	protected void choose(Cell<SCOpenGummiPhone.LinkedShip> cell) {
		minecraft.level.playSound(minecraft.player, minecraft.player.blockPosition(), ModSounds.menu_in.get(), SoundSource.MASTER, 1.0F, 1.0F);
		PacketHandler.sendToServer(new CSCallGummiShip(cell.data().id(), message.clicked()));
		onClose();
	}
}
