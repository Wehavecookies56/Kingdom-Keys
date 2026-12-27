package online.kingdomkeys.kingdomkeys.client.gui.container;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.client.ClientUtils;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.CSLoadGummiShipFile;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/** The ships saved as files, each cell holding the raw file to send it on */
public class GummiShipFilesScreen extends GummiShipGridScreen<byte[]> {

	private final int containerID;

	public GummiShipFilesScreen(Screen parent, int containerID) {
		super("container.gummi_hangar.load_file", Color.CYAN, parent);
		this.containerID = containerID;
	}

	@Override
	protected void loadShips() {
		Path folder = ClientUtils.gummiShipFolder();

		if (!Files.isDirectory(folder)) {
			return;
		}

		try (Stream<Path> files = Files.list(folder)) {
			for (Path file : files.filter(file -> file.getFileName().toString().endsWith(".nbt")).sorted().toList()) {
				byte[] data = Files.readAllBytes(file);
				addShip(file.getFileName().toString().replaceFirst("\\.nbt$", ""), data, data);
			}
		} catch (IOException e) {
			KingdomKeys.LOGGER.error("Could not read saved gummi ships", e);
		}
	}

	@Override
	protected Component emptyMessage() {
		return Component.translatable("container.gummi_hangar.no_saved_ships");
	}

	@Override
	protected void choose(Cell<byte[]> ship) {
		if (ship.data().length > CSLoadGummiShipFile.MAX_BYTES) {
			minecraft.player.displayClientMessage(Component.translatable(Strings.WarningFileTooBig), false);
			return;
		}

		PacketHandler.sendToServer(new CSLoadGummiShipFile(ship.name(), ship.data(), containerID));
		minecraft.setScreen(parent);
	}
}
