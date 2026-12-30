package online.kingdomkeys.kingdomkeys.client.gui.container;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.client.gui.widget.ExtendedButton;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiCostLevel;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiHangarBlock;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiHasteBlock;
import online.kingdomkeys.kingdomkeys.client.ClientUtils;
import online.kingdomkeys.kingdomkeys.client.gui.elements.PopupWarningScreen;
import online.kingdomkeys.kingdomkeys.client.gui.elements.RadarChart;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.entity.block.GummiCoreTileEntity;
import online.kingdomkeys.kingdomkeys.entity.block.GummiHangarTileEntity;
import online.kingdomkeys.kingdomkeys.item.GummiShipBlueprintItem;
import online.kingdomkeys.kingdomkeys.item.ModComponents;
import online.kingdomkeys.kingdomkeys.item.ModItems;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.menu.GummiHangarMenu;
import online.kingdomkeys.kingdomkeys.menu.GummiHangarMenu.Page;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.*;
import online.kingdomkeys.kingdomkeys.util.Utils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GummiHangarScreen extends AbstractContainerScreen<GummiHangarMenu> {
	private static final DecimalFormat df = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US));
	private static final ResourceLocation texture = KingdomKeys.rl("textures/gui/gummi_hangar.png");
	private static final ResourceLocation fuelBarTexture = KingdomKeys.rl("textures/gui/hpbar.png");
	private static final String KEY = "container.gummi_hangar.";

	private static final int PANEL_WIDTH = 104, PANEL_GAP = 4, PANEL_PADDING = 5, PANEL_TOP = 1;
	private static final int PANEL_HEADER = 14;

	/** The size of the tab sprites and how much they go over the edge of the menu */
	private static final int TAB_WIDTH = 32, TAB_HEIGHT = 28, TAB_OVERLAP = 4;
	/** Where the panel starts when it has to go on the right, clear of the tabs */
	private static final int PANEL_RIGHT = TAB_WIDTH - TAB_OVERLAP + PANEL_GAP;

	/** Where the slots and icons are in the texture */
	private static final int SPRITES_V = 216, FLAME_U = 54, GEAR_U = 72, SAVE_U = 88, LOAD_U = 104;
	private static final int ICON_BUTTON = 18, SMALL_BUTTON = 14;

	private static final int PREVIEW_X = 44, PREVIEW_Y = 35, PREVIEW_WIDTH = 88, PREVIEW_HEIGHT = 56;
	private static final float MAX_PREVIEW_SCALE = 16F;
	private static final long SPIN_PERIOD = 12000L;

	private static final int SETTINGS_WIDTH = 74, PAD_X = 90;
	private static final int SCAN_INTERVAL = 5;

	private static boolean panelCollapsed;

	private EditBox name;
	private Button panelToggle;
	private Button buildShip;
	private Button saveBlueprint, loadBlueprint, saveFile, loadFile, autoBuild;
	private Button smallerArea, biggerArea, upgrade, showCost, showWidth, showDepth, detectArea;
	private final List<Button> moveButtons = new ArrayList<>();

	private int ticks;
	private boolean blocksOnPlate, canShrink;
	private int shipsOnPlate;
	private GummiShipEntity ship;
	private GummiShipEntity.ShipStats plateStats;

	/** The ship in the blueprint slot, null if there is none */
	private GummiStructure blueprint;

	/** What the preview and the panel show, null if there is nothing */
	private GummiStructure shown;
	private BoundingBox shownBounds;
	private List<BlockPos> shownBlocks = List.of();
	private GummiShipEntity.ShipStats shownStats;

	public GummiHangarScreen(GummiHangarMenu container, Inventory inventory, Component title) {
		super(container, inventory, title);
		this.imageWidth = 176;
		this.imageHeight = 212;
	}

	private void saveToFile() {
		ItemStack blueprint = menu.getItems().getFirst();
		GummiStructure struct = blueprint.get(ModComponents.GUMMI_STRUCTURE);

		if (struct == null) {
			say(Component.translatable("container.gummi_hangar.nothing_to_save"));
			return;
		}

		String shipName = name.getValue().isBlank() ? struct.getName() : name.getValue();

		if (Files.exists(ClientUtils.gummiShipFile(shipName))) {
			minecraft.setScreen(new PopupWarningScreen(this, Component.translatable(Strings.WarningInformation), Component.translatable(Strings.WarningShipOverwrite, ClientUtils.gummiShipFileName(shipName)), new Color(112, 31, 35), () -> writeShip(shipName, struct)));
			return;
		}

		writeShip(shipName, struct);
	}

	private void writeShip(String shipName, GummiStructure struct) {
		try {
			ClientUtils.saveGummiShip(shipName, struct);
			say(Component.translatable("container.gummi_hangar.file_saved", ClientUtils.gummiShipFileName(shipName)));
		} catch (IOException e) {
			KingdomKeys.LOGGER.error("Could not save gummi ship {}", shipName, e);
			say(Component.translatable("container.gummi_hangar.file_unwritable"));
		}
	}

	private void loadFromFile() {
		minecraft.setScreen(new GummiShipFilesScreen(this));
	}

	private void say(Component message) {
		if (minecraft != null && minecraft.player != null) {
			minecraft.player.displayClientMessage(message, false);
		}
	}

	@Override
	protected void init() {
		super.init();
		String typed = name == null ? menu.TE.getLastShipName() : name.getValue();
		name = new EditBox(font, leftPos + 38, topPos + 16, 100, 16, Component.literal(typed));
		name.setValue(typed);

		scan();
		if (menu.page == null) {
			menu.page = blocksOnPlate || shipsOnPlate > 0 ? Page.SHIP : Page.BLUEPRINT;
			scan();
		}

		if (menu.page != Page.SETTINGS) {
			addRenderableWidget(name);
		}

		addRenderableWidget(new PageTab(Page.SHIP, new ItemStack(ModBlocks.gummiCore.get())));
		addRenderableWidget(new PageTab(Page.BLUEPRINT, new ItemStack(ModItems.gummiShipBlueprint.get())));
		addRenderableWidget(new PageTab(Page.SETTINGS, ItemStack.EMPTY));

		panelToggle = addRenderableWidget(new ExtendedButton(0, topPos + PANEL_TOP, SMALL_BUTTON, PANEL_HEADER, Component.empty(), p -> {
			panelCollapsed = !panelCollapsed;
			refreshButtons();
		}));

		moveButtons.clear();
		switch (menu.page) {
			case SHIP -> buildShip = addRenderableWidget(new ExtendedButton(leftPos + PREVIEW_X, topPos + 94, 76, ICON_BUTTON, Component.empty(), p -> buildOrEdit()));
			case BLUEPRINT -> initBlueprintPage();
			case SETTINGS -> initSettingsPage();
		}
		refreshButtons();
	}

	private void initBlueprintPage() {
		saveFile = addRenderableWidget(new IconButton(17, 36, "save_file", SAVE_U, p -> saveToFile()));
		loadFile = addRenderableWidget(new IconButton(17, 56, "load_file", LOAD_U, p -> loadFromFile()));
		saveBlueprint = addRenderableWidget(new ExtendedButton(leftPos + 37, topPos + 94, 57, ICON_BUTTON, Component.translatable(KEY + "save"), p -> saveBlueprint()));
		loadBlueprint = addRenderableWidget(new ExtendedButton(leftPos + 94, topPos + 94, 57, ICON_BUTTON, Component.empty(), p -> loadBlueprint()));
		autoBuild = addRenderableWidget(new ExtendedButton(leftPos + 152, topPos + 94, ICON_BUTTON, ICON_BUTTON, autoBuildLabel(), p -> {
			if (!menu.TE.isBuilding()) {
				setShipName(blueprintName());
			}
			PacketHandler.sendToServer(new CSToggleHangarBuildPacket(menu.containerId));
		}));
	}

	private void saveBlueprint() {
		Runnable save = () -> PacketHandler.sendToServer(new CSImportExportGummiShip(name.getValue(), menu.containerId, true));
		if (blueprint == null) {
			save.run();
		} else {
			minecraft.setScreen(new PopupWarningScreen(this, Component.translatable(Strings.WarningInformation), Component.translatable(Strings.WarningBlueprintOverwrite, blueprintName()), new Color(112, 31, 35), save));
		}
	}

	private void loadBlueprint() {
		boolean hiding = menu.TE.getBlockState().getValue(GummiHangarBlock.DISPLAY_BLUEPRINT) && !GummiShipBlueprintItem.isCreative(blueprintStack());
		if (!hiding) {
			setShipName(blueprintName());
		}
		PacketHandler.sendToServer(new CSImportExportGummiShip(name.getValue(), menu.containerId, false));
	}

	public void setShipName(String shipName) {
		if (!shipName.isEmpty()) {
			name.setValue(shipName);
		}
	}

	private String blueprintName() {
		return blueprintStack().getOrDefault(ModComponents.BLUEPRINT_NAME, "");
	}

	private void initSettingsPage() {
		int x = leftPos + 8;
		int y = topPos + 27;
		smallerArea = addRenderableWidget(new ExtendedButton(x, y, 12, SMALL_BUTTON, Component.literal("-"), p -> PacketHandler.sendToServer(new CSResizeHangarAreaPacket(false, menu.containerId))));
		biggerArea = addRenderableWidget(new ExtendedButton(x + SETTINGS_WIDTH - 12, y, 12, SMALL_BUTTON, Component.literal("+"), p -> PacketHandler.sendToServer(new CSResizeHangarAreaPacket(true, menu.containerId))));
		biggerArea.setTooltip(tooltip("area_bigger"));

		upgrade = addRenderableWidget(new ExtendedButton(x, y + 16, SETTINGS_WIDTH, SMALL_BUTTON, Component.translatable(KEY + "upgrade"), p -> PacketHandler.sendToServer(new CSUpgradeGummiHangarPacket(menu.containerId))));
		showCost = addRenderableWidget(new ExtendedButton(x, y + 34, SETTINGS_WIDTH, SMALL_BUTTON, Component.empty(), p -> PacketHandler.sendToServer(new CSShowHangarCostPacket(menu.containerId))));
		showWidth = addRenderableWidget(new ExtendedButton(x, y + 48, SETTINGS_WIDTH, SMALL_BUTTON, areaLabel(false), p -> PacketHandler.sendToServer(new CSShowHangarLinesPacket(false, menu.containerId))));
		showDepth = addRenderableWidget(new ExtendedButton(x, y + 62, SETTINGS_WIDTH, SMALL_BUTTON, areaLabel(true), p -> PacketHandler.sendToServer(new CSShowHangarLinesPacket(true, menu.containerId))));
		detectArea = addRenderableWidget(new ExtendedButton(leftPos + PAD_X, y + 55, SMALL_BUTTON * 3, SMALL_BUTTON, Component.translatable(KEY + "area_detect"), p -> PacketHandler.sendToServer(new CSDetectHangarLinesPacket(menu.containerId))));

		addMoveButton(0, 0, "⤓", "DOWN", "moveshiplower");
		addMoveButton(1, 0, "↑", "FORWARD", "moveshipfw");
		addMoveButton(2, 0, "⤒", "UP", "moveshiphigher");
		addMoveButton(0, 1, "←", "LEFT", "moveshipleft");
		addMoveButton(1, 1, "⌖", "CENTER", "centership");
		addMoveButton(2, 1, "→", "RIGHT", "moveshipright");
		addMoveButton(0, 2, "⟲", "COUNTERCLOCKWISE", "rotateshipccw");
		addMoveButton(1, 2, "↓", "BACKWARD", "moveshipbw");
		addMoveButton(2, 2, "⟳", "CLOCKWISE", "rotateshipcw");
	}

	private void addMoveButton(int column, int row, String symbol, String direction, String tooltip) {
		Button button = addRenderableWidget(new ExtendedButton(leftPos + PAD_X + column * SMALL_BUTTON, topPos + 27 + row * SMALL_BUTTON, SMALL_BUTTON, SMALL_BUTTON, Component.literal(symbol), p -> PacketHandler.sendToServer(new CSMoveGummiShipPacket(direction, menu.containerId))));
		button.setTooltip(tooltip(tooltip));
		moveButtons.add(button);
	}

	/** A tab on the right edge of the menu, with an item or the gear if it is empty */
	private class PageTab extends ExtendedButton {
		private final ResourceLocation sprite;
		private final ItemStack icon;

		PageTab(Page page, ItemStack icon) {
			super(leftPos + imageWidth - TAB_OVERLAP, topPos + page.ordinal() * TAB_HEIGHT, TAB_WIDTH, TAB_HEIGHT, Component.translatable(KEY + "page." + page.name().toLowerCase(Locale.ROOT)), p -> {
				menu.page = page;
				rebuildWidgets();
			});
			this.icon = icon;
			this.active = menu.page != page;
			this.sprite = ResourceLocation.withDefaultNamespace("advancements/tab_right_" + (page.ordinal() == 0 ? "top" : "middle") + (active ? "" : "_selected"));
			setTooltip(Tooltip.create(getMessage()));
		}

		@Override
		public void renderWidget(@NotNull GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
			gui.blitSprite(sprite, getX(), getY(), width, height);
			if (icon.isEmpty()) {
				gui.blit(texture, getX() + 6, getY() + 6, GEAR_U, SPRITES_V, 16, 16);
			} else {
				gui.renderItem(icon, getX() + 6, getY() + 6);
			}
		}
	}

	/** A button with a sprite of the hangar texture instead of its message */
	private class IconButton extends ExtendedButton {
		private final int u;

		IconButton(int x, int y, String key, int u, OnPress onPress) {
			super(leftPos + x, topPos + y, ICON_BUTTON, ICON_BUTTON, Component.translatable(KEY + key), onPress);
			this.u = u;
		}

		@Override
		public void renderWidget(@NotNull GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
			gui.blitSprite(SPRITES.get(active, isHoveredOrFocused()), getX(), getY(), width, height);
			gui.blit(texture, getX() + 1, getY() + 1, u, SPRITES_V, 16, 16);
			if (!active) {
				gui.fill(getX() + 1, getY() + 1, getX() + width - 1, getY() + height - 1, 0x90303030);
			}
		}
	}

	private static Tooltip tooltip(String key) {
		return Tooltip.create(Component.translatable(KEY + key));
	}

	private static Tooltip problem(String key) {
		return Tooltip.create(Component.translatable(key).withStyle(ChatFormatting.DARK_RED));
	}

	private void buildOrEdit() {
		if (ship == null) {
			PacketHandler.sendToServer(new CSBuildGummiShip(name.getValue(), menu.containerId));
		} else {
			PacketHandler.sendToServer(new CSEditGummiShip(name.getValue(), menu.containerId));
			setShipName(ship.structure.getName());
		}
		onClose();
	}

	@Override
	public void onClose() {
		if (!name.getValue().equals(menu.TE.getLastShipName())) {
			PacketHandler.sendToServer(new CSSetHangarShipNamePacket(name.getValue(), menu.containerId));
		}
		super.onClose();
	}

	/** Shift clicking an item can send it to a slot of another page */
	@Override
	protected void slotClicked(@NotNull Slot slot, int slotId, int mouseButton, @NotNull ClickType type) {
		Page page = menu.page;
		super.slotClicked(slot, slotId, mouseButton, type);
		if (menu.page != page) {
			rebuildWidgets();
		}
	}

	private ItemStack blueprintStack() {
		return menu.TE.inventory.get().getStackInSlot(0);
	}

	private void scan() {
		BlockPos origin = menu.TE.getBlockPos();
		Direction facing = menu.TE.getBlockState().getValue(GummiHangarBlock.FACING);
		int size = menu.TE.getAreaSize();

		GummiStructure plate = Utils.getGummiStructureWithFacing(minecraft.player.getUUID(), name.getValue(), minecraft.level, origin, facing, size);
		int[] plateBounds = Utils.occupiedBounds(plate);
		blocksOnPlate = plateBounds != null;
		plateStats = Utils.getShipStats(plate);
		ship = Utils.getGummiShipInBuildPlate(minecraft.level, origin, facing, size);
		if (ship != null && ship.structure == null) {
			ship = null;
		}
		canShrink = menu.TE.canShrinkArea(plateBounds) && (ship == null || Utils.fitsInHangar(ship.structure, size - 2));
		shipsOnPlate = Utils.getAmountOfGummiShipsInBuildPlate(minecraft.level, origin, facing, size);

		blueprint = blueprintStack().get(ModComponents.GUMMI_STRUCTURE);
		int[] blueprintBounds = blueprint == null ? null : Utils.occupiedBounds(blueprint);
		if (blueprintBounds == null) {
			blueprint = null;
		}

		shown = menu.page == Page.BLUEPRINT && blueprint != null ? blueprint : blocksOnPlate ? plate : ship != null ? ship.structure : null;
		int[] bounds = shown == null ? null : shown == blueprint ? blueprintBounds : shown == plate ? plateBounds : Utils.occupiedBounds(shown);
		if (bounds == null) {
			shown = null;
			shownStats = plateStats;
			return;
		}
		shownBounds = new BoundingBox(bounds[0], bounds[2], bounds[4], bounds[1], bounds[3], bounds[5]);
		shownBlocks = GummiShipGridScreen.shell(shown);
		shownStats = shown == plate ? plateStats : Utils.getShipStats(shown);
	}

	@Override
	protected void containerTick() {
		super.containerTick();
		if (++ticks % SCAN_INTERVAL == 0) {
			scan();
		}
		refreshButtons();
	}

	private void refreshButtons() {
		BlockState hangar = menu.TE.getBlockState();
		if (!hangar.is(ModBlocks.gummiHangar.get())) {
			return;
		}
		int size = menu.TE.getAreaSize();

		panelToggle.setX(isPanelLeft() ? leftPos - PANEL_GAP - SMALL_BUTTON : leftPos + imageWidth + PANEL_RIGHT);
		panelToggle.setMessage(Component.literal(panelCollapsed == isPanelLeft() ? "«" : "»"));
		panelToggle.setTooltip(tooltip(panelCollapsed ? "panel.show" : "panel.hide"));

		switch (menu.page) {
			case SHIP -> {
				boolean editing = shipsOnPlate > 0;
				boolean fits = ship == null || Utils.fitsInHangar(ship.structure, size);
				buildShip.setMessage(Component.translatable(KEY + (editing ? "edit" : "build")));
				// Taking a ship apart on top of blocks already there would fuse the two
				buildShip.active = editing ? ship != null && fits && !blocksOnPlate : blocksOnPlate && !name.getValue().isEmpty();
				buildShip.setTooltip(!fits ? problem(KEY + "gummitoobig")
						: editing ? blocksOnPlate ? problem(KEY + "gummifound") : null
						: !blocksOnPlate ? problem(KEY + "noblocks")
						: name.getValue().isEmpty() ? problem(KEY + "noname") : null);
			}
			case BLUEPRINT -> refreshBlueprintPage(hangar, size);
			case SETTINGS -> {
				int level = hangar.getValue(GummiHangarBlock.LEVEL);
				smallerArea.active = size > GummiHangarBlock.getSize(0) && canShrink;
				smallerArea.setTooltip(canShrink ? tooltip("area_smaller") : problem(KEY + "area_smaller.cut"));
				biggerArea.active = size < GummiHangarBlock.getSize(level);
				moveButtons.forEach(button -> button.active = blocksOnPlate);
				showCost.setMessage(Component.translatable("kingdomkeys.gummi.hangar.cost_value", CommonComponents.optionStatus(hangar.getValue(GummiHangarBlock.SHOW_COST))));
				showWidth.setMessage(areaLabel(false));
				showDepth.setMessage(areaLabel(true));
				detectArea.active = blocksOnPlate;
				detectArea.setTooltip(blocksOnPlate ? tooltip("area_detect.tooltip") : problem(KEY + "noblocks"));

				if (level >= Utils.getMaxHangarLevel()) {
					upgrade.active = false;
					upgrade.setTooltip(tooltip("upgrade.max"));
					return;
				}
				int price = Utils.getHangarCosts(level);
				upgrade.active = PlayerData.get(minecraft.player).getMunny() >= price;
				int current = GummiHangarBlock.getSize(level), next = GummiHangarBlock.getSize(level + 1);
				MutableComponent tip = Component.literal(areaText(current) + " → " + areaText(next) + "\n").append(Component.translatable("gui.synthesisbag.munny").append(": " + price).withStyle(ChatFormatting.YELLOW));
				if (!upgrade.active) {
					tip.append("\n").append(Component.translatable("gui.synthesisbag.notenoughmunny").withStyle(ChatFormatting.RED));
				}
				upgrade.setTooltip(Tooltip.create(tip));
			}
		}
	}

	private void refreshBlueprintPage(BlockState hangar, int size) {
		boolean hasBlueprint = GummiShipBlueprintItem.isBlueprint(blueprintStack());
		boolean creative = GummiShipBlueprintItem.isCreative(blueprintStack());
		boolean hologram = hangar.getValue(GummiHangarBlock.DISPLAY_BLUEPRINT) && !creative;

		saveBlueprint.active = hasBlueprint && blocksOnPlate && !name.getValue().isEmpty();
		saveBlueprint.setTooltip(!hasBlueprint ? problem(KEY + "noblueprint")
				: !blocksOnPlate ? problem(KEY + "noblocks")
				: name.getValue().isEmpty() ? problem(KEY + "noblueprintname") : tooltip("save.tooltip"));

		String action = creative ? "build" : hologram ? "hide" : "load";
		loadBlueprint.setMessage(Component.translatable(KEY + action));
		boolean clear = !creative || !blocksOnPlate && shipsOnPlate == 0;
		loadBlueprint.active = blueprint != null && (hologram || clear && Utils.fitsInHangar(blueprint, size));
		loadBlueprint.setTooltip(blueprint == null ? problem(KEY + "nothing_to_save")
				: loadBlueprint.active ? tooltip(action + ".tooltip") : problem(clear ? Strings.WarningBlueprintTooBig : Strings.WarningPlateNotClear));

		// Loading only needs somewhere to put the ship; saving needs one that already holds a ship
		loadFile.active = hasBlueprint;
		loadFile.setTooltip(hasBlueprint ? tooltip("load_file") : problem(KEY + "noblueprint"));
		saveFile.active = blueprint != null;
		saveFile.setTooltip(blueprint != null ? tooltip("save_file") : problem(KEY + "nothing_to_save"));

		boolean enabled = ModConfigs.SERVER.gummiHangarAutoBuild.get(), container = hasContainer(menu.TE.getBlockPos());
		autoBuild.active = menu.TE.isBuilding() || enabled && container && blueprint != null;
		autoBuild.setMessage(autoBuildLabel());
		MutableComponent tip = Component.translatable(KEY + "autobuild").append("\n").append(Component.translatable(KEY + "autobuild.tooltip").withStyle(ChatFormatting.GRAY));
		if (!autoBuild.active) {
			tip.append("\n").append(Component.translatable(KEY + (!enabled ? "autobuild.disabled" : !container ? "autobuild.nochest" : "nothing_to_save")).withStyle(ChatFormatting.DARK_RED));
		}
		autoBuild.setTooltip(Tooltip.create(tip));
	}

	@Override
	public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
		if (name.isFocused()) {
			if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
				onClose();
			}
			if (keyCode == GLFW.GLFW_KEY_ENTER) {
				name.setFocused(false);
			}
			return name.keyPressed(keyCode, scanCode, modifiers);
		} else {
			return super.keyPressed(keyCode, scanCode, modifiers);
		}
	}

    private static String areaText(int size) {
        return size + "x" + size + "x" + size;
    }

    private Component areaLabel(boolean depth) {
        return Component.translatable("kingdomkeys.gummi.hangar.area_" + (depth ? "depth" : "width"), (depth ? menu.TE.getAreaDepth() : menu.TE.getAreaWidth()).getDisplayName());
    }

    private Component autoBuildLabel() {
        return Component.literal(menu.TE.isBuilding() ? "\u23F8" : "\u25B6");
    }

    private boolean hasContainer(BlockPos origin) {
        for (Direction side : Direction.values()) {
            if (minecraft.level.getCapability(Capabilities.ItemHandler.BLOCK, origin.relative(side), side.getOpposite()) != null) {
                return true;
            }
        }

        return false;
    }

	@Override
	public void render(@NotNull GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
		super.render(gui, mouseX, mouseY, partialTick);
		this.renderTooltip(gui, mouseX, mouseY);
		if (chartTooltip != null) {
			gui.renderTooltip(font, chartTooltip.stream().flatMap(line -> font.split(line, CHART_TOOLTIP_WIDTH).stream()).toList(), mouseX, mouseY);
		}
		if (menu.page == Page.SHIP && isHoveringEnergyBar(mouseX, mouseY)) {
			gui.renderTooltip(font, Component.literal(Utils.getFormattedNumber(menu.getEnergy()) + " / " + Utils.getFormattedNumber(menu.getMaxEnergy()) + " FE"), mouseX, mouseY);
		}
	}

	private static final int OVER_LIMIT = 0xFF5555;
	private static final int COST_BAR_HEIGHT = 5, COST_GAP = 4;

	private int drawCostPanel(GuiGraphics gui, int x, int y, int width, GummiShipEntity.ShipStats stats, int costLimitLevel) {
		int max = GummiCostLevel.maxCost(costLimitLevel);
		boolean over = stats.cost() > max;
		int height = PANEL_PADDING + (font.lineHeight + 2) + COST_BAR_HEIGHT + 3;

		gui.fill(x, y, x + width, y + height, 0xC0000000);
		gui.renderOutline(x, y, width, height, 0xFF555555);

		int line = y - PANEL_PADDING + font.lineHeight;
		String value = stats.cost() + "/" + max;
		gui.drawString(font, Utils.translateToLocal("container.gummi_hangar.cost"), x + PANEL_PADDING, line, 0xA0A0A0, false);
		gui.drawString(font, value, x + width - PANEL_PADDING - font.width(value), line, over ? OVER_LIMIT : 0xFFFFFF, false);

		int barX = x + PANEL_PADDING;
		int barY = line + font.lineHeight + 2;
		int barWidth = width - PANEL_PADDING * 2;
		float used = max <= 0 ? 1F : Math.min((float) stats.cost() / max, 1F);
		int colour = over ? 0xFFFF5555 : used > 0.8F ? 0xFFFFC040 : 0xFF55DD55;

		gui.fill(barX, barY, barX + barWidth, barY + COST_BAR_HEIGHT, 0xFF303030);
		gui.fill(barX, barY, barX + Math.round(barWidth * used), barY + COST_BAR_HEIGHT, colour);

		return height;
	}

	private final RadarChart statsChart = new RadarChart(24);
	private static final int CHART_TOOLTIP_WIDTH = 180;
	private List<Component> chartTooltip;

	private static RadarChart.Axis chartAxis(String stat, int value, int max, Object... args) {
		String key = "container.gummi_hangar.chart." + stat;
		return new RadarChart.Axis(Utils.translateToLocal(key), value, max, List.of(Component.translatable(key).withStyle(ChatFormatting.WHITE), Component.translatable(key + ".tooltip", args).withStyle(ChatFormatting.GRAY)));
	}

	private void setChartAxes() {
		GummiShipEntity.ShipStats stats = shownStats;
		// Clockwise from the top, laid out as in Kingdom Hearts III. The last number is where each one fills the chart
		statsChart.setAxes(List.of(
				chartAxis("hp", stats.armour(), 2000),
				chartAxis("offense", stats.offense(), 1000),
				chartAxis("power", stats.horsepower(), 200, Mth.ceil(stats.weight() * Utils.HORSEPOWER_FOR_TOP_SPEED)),
				chartAxis("mobility", stats.mobility(), GummiShipEntity.MAX_ROLL_MOBILITY, Math.round(stats.getHandling() * 100), GummiShipEntity.MAX_ROLL_MOBILITY),
				chartAxis("seats", stats.passengerSlots().size(), 8),
				chartAxis("speed", Math.round(stats.speed()), 200)
		));
	}

	private List<String[]> statRows() {
		float mps = shownStats.getMeterPerSecond();
		List<String[]> rows = new ArrayList<>();
		rows.add(new String[]{Utils.translateToLocal(KEY + "effectivespeed"), (Float.isFinite(mps) ? df.format(mps) : "0") + " m/s"});
		rows.add(new String[]{Utils.translateToLocal(KEY + "weight"), String.valueOf(shownStats.weight())});
		if (ModConfigs.SERVER.gummiShipFuelSystem.get()) {
			rows.add(new String[]{Utils.translateToLocal(KEY + "fuel_use"), shownStats.getFuelPerTick() * 20 + "/s"});

			if (shown != null && shown != blueprint) {
				if (blocksOnPlate) {
					GummiCoreTileEntity core = menu.TE.editedCore(minecraft.level, menu.TE.getBlockPos(), menu.TE.getBlockState(), menu.TE.getAreaSize());
					if (core != null) {
						rows.add(new String[]{Utils.translateToLocal(KEY + "fuel"), core.getFuel() + "/" + GummiShipEntity.getMaxFuelForSize(menu.TE.getAreaSize())});
					}
				} else if (ship != null) {
					rows.add(new String[]{Utils.translateToLocal(KEY + "fuel"), ship.getFuel() + "/" + ship.getMaxFuel()});
				}
			}
		}
		return rows;
	}

	private String shownName() {
		return shown == null ? "" : shown == blueprint ? blueprintName() : blocksOnPlate ? name.getValue() : shown.getName();
	}

	private int panelWidth(List<String[]> rows) {
		int width = Math.max(PANEL_WIDTH, statsChart.getWidth(font) + PANEL_PADDING * 2);
		for (String[] row : rows) {
			width = Math.max(width, font.width(row[0]) + font.width(row[1]) + PANEL_PADDING * 3);
		}
		return width;
	}

	private boolean isPanelLeft() {
		setChartAxes();
		return leftPos - PANEL_GAP - panelWidth(statRows()) >= 0;
	}

	/** What sticks out of the menu, so JEI leaves it clear */
	public List<Rect2i> getExtraAreas() {
		List<Rect2i> areas = new ArrayList<>();
		areas.add(new Rect2i(leftPos + imageWidth, topPos, TAB_WIDTH - TAB_OVERLAP, Page.values().length * TAB_HEIGHT));
		if (panelCollapsed) {
			areas.add(new Rect2i(panelToggle.getX(), panelToggle.getY(), panelToggle.getWidth(), panelToggle.getHeight()));
		} else {
			int width = panelWidth(statRows());
			areas.add(new Rect2i(isPanelLeft() ? leftPos - PANEL_GAP - width : leftPos + imageWidth + PANEL_RIGHT, topPos, width, imageHeight));
		}
		return areas;
	}

	private static void drawBox(GuiGraphics gui, int x, int y, int width, int height) {
		gui.fill(x, y, x + width, y + height, 0xC0000000);
		gui.renderOutline(x, y, width, height, 0xFF555555);
	}

	private void drawStatsPanel(GuiGraphics gui, int mouseX, int mouseY) {
		setChartAxes();
		List<String[]> rows = statRows();
		int width = panelWidth(rows);
		boolean left = leftPos - PANEL_GAP - width >= 0;
		int x = left ? leftPos - PANEL_GAP - width : leftPos + imageWidth + PANEL_RIGHT;
		int y = topPos + PANEL_TOP;

		drawBox(gui, x, y, width, PANEL_HEADER);
		int nameX = left ? x : x + SMALL_BUTTON;
		ClientUtils.drawScrollingString(gui, font, Component.literal(shownName()), nameX + 3, nameX + width - SMALL_BUTTON - 3, y + 3, 0xFFFFFF, true);
		y += PANEL_HEADER + COST_GAP;

		y += drawCostPanel(gui, x, y, width, shownStats, menu.TE.getCostLimitLevel()) + COST_GAP;

		int chartHeight = statsChart.getHeight(font) + PANEL_PADDING * 2;
		drawBox(gui, x, y, width, chartHeight);
		statsChart.render(gui, font, x, y + PANEL_PADDING, width);
		chartTooltip = statsChart.getTooltip(font, x, y + PANEL_PADDING, width, mouseX, mouseY);
		y += chartHeight + COST_GAP;

		drawBox(gui, x, y, width, PANEL_PADDING * 2 + rows.size() * (font.lineHeight + 2) - 2);
		int line = y + PANEL_PADDING;
		for (String[] row : rows) {
			gui.drawString(font, row[0], x + PANEL_PADDING, line, 0xA0A0A0, false);
			gui.drawString(font, row[1], x + width - PANEL_PADDING - font.width(row[1]), line, 0xFFFFFF, false);
			line += font.lineHeight + 2;
		}
	}

	private void drawPreview(GuiGraphics gui) {
		int x = leftPos + PREVIEW_X, y = topPos + PREVIEW_Y;
		gui.fill(x, y, x + PREVIEW_WIDTH, y + PREVIEW_HEIGHT, 0xFF373737);
		gui.fill(x + 1, y + 1, x + PREVIEW_WIDTH, y + PREVIEW_HEIGHT, 0xFFFFFFFF);
		gui.fill(x + 1, y + 1, x + PREVIEW_WIDTH - 1, y + PREVIEW_HEIGHT - 1, menu.page == Page.BLUEPRINT ? 0xFF24508C : 0xFF20242E);

		int middleX = x + PREVIEW_WIDTH / 2, middleY = y + PREVIEW_HEIGHT / 2;
		if (shown == null) {
			List<FormattedCharSequence> lines = font.split(Component.translatable(KEY + "empty"), PREVIEW_WIDTH - 8);
			int line = middleY - lines.size() * font.lineHeight / 2;
			for (FormattedCharSequence text : lines) {
				gui.drawCenteredString(font, text, middleX, line, 0xA0A0A0);
				line += font.lineHeight;
			}
			return;
		}

		// The biggest that stays inside the box all the way round
		float diagonal = Mth.sqrt(Mth.square(shownBounds.getXSpan()) + Mth.square(shownBounds.getZSpan()));
		float scale = Math.min((PREVIEW_WIDTH - 6) / diagonal, (PREVIEW_HEIGHT - 6) / (shownBounds.getYSpan() * 0.87F + diagonal * 0.5F));
		float spin = (System.currentTimeMillis() % SPIN_PERIOD) / (float) SPIN_PERIOD * 360F;
		GummiShipGridScreen.renderShip(gui, shown, shownBlocks, shownBounds, middleX, middleY, Math.min(scale, MAX_PREVIEW_SCALE), spin);
	}

	@Override
	protected void renderLabels(@NotNull GuiGraphics gui, int mouseX, int mouseY) {
		BlockState hangar = menu.TE.getBlockState();
		int size = menu.TE.getAreaSize();
		String area = areaText(size);
		gui.drawString(font, title.getString() + " " + Utils.getHangarSizeFromLevel(hangar.getValue(GummiHangarBlock.LEVEL)) + " [" + area + "]", 8, 6, 4210752, false);
		gui.drawString(font, playerInventoryTitle, 8, imageHeight - 94, 4210752, false);

		// A ship as blocks counts as one more alongside any finished ones standing on the plate
		int ships = shipsOnPlate + (blocksOnPlate ? 1 : 0);
		Component stopped = !hangar.getValue(GummiHangarBlock.ACTIVE) ? Component.translatable("kingdomkeys.gummi.hangar.stopped_redstone")
				: menu.TE.tooManyCores ? Component.translatable("kingdomkeys.gummi.hangar.stopped_cores")
				: ships > 1 ? Component.translatable("kingdomkeys.gummi.hangar.several_ships", ships)
				: plateStats.hastes() > GummiHasteBlock.MAX_BOOSTS ? Component.translatable(Strings.WarningTooManyHastes, plateStats.hastes(), GummiHasteBlock.MAX_BOOSTS) : null;
		if (stopped != null) {
			gui.drawString(font, stopped, (imageWidth - font.width(stopped)) / 2, -11, 0xFF5555, true);
		}

		if (menu.page == Page.SETTINGS) {
			gui.drawString(font, Component.translatable(KEY + "area_size"), 8, 17, 4210752, false);
			gui.drawString(font, area, 8 + (SETTINGS_WIDTH - font.width(area)) / 2, 30, 4210752, false);
			gui.drawString(font, Component.translatable(KEY + "position"), PAD_X, 17, 4210752, false);
			if (blocksOnPlate && shown != null) {
				String dimensions = shownBounds.getXSpan() + "x" + shownBounds.getYSpan() + "x" + shownBounds.getZSpan();
				gui.drawString(font, dimensions, PAD_X, 73, 4210752, false);
			}
		} else if (menu.page == Page.SHIP) {
			drawFuel(gui);
		}
	}

	private void drawFuel(GuiGraphics gui) {
		if (menu.getMaxBurnTime() > 0) {
			int v = (int) ((float) menu.getBurnTime() / menu.getMaxBurnTime() * 14) + 1;
			gui.blit(texture, GummiHangarMenu.FUEL_SLOT_X, GummiHangarMenu.HANGAR_SLOTS_Y - 5 - v, 242, 14 - v, 14, v);
		}

		gui.pose().pushPose();
		{

		    float scaleX = 0.8F;
		    float scaleY = 1.5F;

		    float val = menu.getEnergy();
		    float max = menu.getMaxEnergy();
		    float fill = Mth.clamp(val / max, 0F, 1F);

		    gui.pose().translate(165.5, 79, 1);
		    gui.pose().scale(scaleX, scaleY, 1);

		    // --- Top ---
		    gui.pose().pushPose();
		    {
		        gui.pose().scale(2F / 3F, 1F, 1F);
		        this.blit(gui, fuelBarTexture, 0, 0, 0, 72, 12, 2);
		    }
		    gui.pose().popPose();

		    // --- Middle ---
		    gui.pose().pushPose();
		    {
		        gui.pose().translate(0, 1, 0);
		        gui.pose().scale(2F / 3F, 28F, 1F);
		        this.blit(gui, fuelBarTexture, 0, 0, 0, 74, 12, 1);
		    }
		    gui.pose().popPose();

		    // --- Bottom ---
		    gui.pose().pushPose();
		    {
		        gui.pose().translate(0, 29, 0);
		        gui.pose().scale(2F / 3F, 1F, 1F);
		        this.blit(gui, fuelBarTexture, 0, 0, 0, 72, 12, 2);
		    }
		    gui.pose().popPose();

		    gui.pose().pushPose();
		    {
		        float barHeight = 29F;
		        float scaledHeight = barHeight * fill;

		        gui.pose().translate(0, 30 - scaledHeight, 0);
		        gui.pose().scale(2F/3F, scaledHeight, 1F);
		        this.blit(gui, fuelBarTexture, 0, 0, 0, 78, 12, 1);
		    }
		    gui.pose().popPose();
		}
		gui.pose().popPose();
	}

    public void blit(GuiGraphics gui, ResourceLocation texture, int x, int y, int u, int v, int uwidth, int vheight) {
        gui.blit(texture, x, y, u ,v, uwidth, vheight);
    }

	@Override
	protected void renderBg(@NotNull GuiGraphics gui, float partialTicks, int mouseX, int mouseY) {
		gui.blit(texture, leftPos, topPos, 0, 0, imageWidth, imageHeight);

		for (int i = 0; i < GummiHangarTileEntity.NUMBER_OF_SLOTS; i++) {
			Slot slot = menu.getSlot(i);
			if (slot.isActive()) {
				gui.blit(texture, leftPos + slot.x - 1, topPos + slot.y - 1, i * 18, SPRITES_V, 18, 18);
			}
		}
		if (menu.page == Page.SHIP) {
			gui.blit(texture, leftPos + GummiHangarMenu.FUEL_SLOT_X, topPos + GummiHangarMenu.HANGAR_SLOTS_Y - 19, FLAME_U, SPRITES_V, 14, 14);
		}

		if (menu.page != Page.SETTINGS) {
			drawPreview(gui);
		}
		chartTooltip = null;
		if (!panelCollapsed) {
			drawStatsPanel(gui, mouseX, mouseY);
		}
	}

	@Override
	public boolean mouseReleased(double mouseX, double mouseY, int button) {
		if (!(mouseX >= name.getX() && mouseX <= name.getX() + name.getWidth() && mouseY >= name.getY() && mouseY <= name.getY() + name.getHeight())) {
			name.setFocused(false);
		}
		return super.mouseReleased(mouseX, mouseY, button);
	}

    private boolean isHoveringEnergyBar(double mouseX, double mouseY) {
        final float BAR_OFFSET_X = 165.5F;
        final float BAR_OFFSET_Y = 79F;

        final float BAR_WIDTH  = 12F;
        final float BAR_HEIGHT = 32F; // top(2) + mid(28) + bottom(2)

        final float scaleX = 0.8F;
        final float scaleY = 1.5F;

        double originX = leftPos + BAR_OFFSET_X;
        double originY = topPos  + BAR_OFFSET_Y;

        double localX = (mouseX - originX) / scaleX;
        double localY = (mouseY - originY) / scaleY;

        return localX >= 0 && localX <= BAR_WIDTH && localY >= 0 && localY <= BAR_HEIGHT;
    }
}
