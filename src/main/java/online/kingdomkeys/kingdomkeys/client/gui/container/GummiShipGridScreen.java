package online.kingdomkeys.kingdomkeys.client.gui.container;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.neoforged.neoforge.client.model.data.ModelData;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.client.ClientUtils;
import online.kingdomkeys.kingdomkeys.client.gui.elements.MenuBackground;
import online.kingdomkeys.kingdomkeys.client.gui.elements.buttons.MenuScrollBar;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

/** A menu with a grid of ships to choose from */
public abstract class GummiShipGridScreen<T> extends MenuBackground {

	private static final int CELL = 64;
	private static final int GAP = 4;
	private static final int COLUMNS = 4;
	private static final int LABEL = 10;
	private static final int ROW = CELL + LABEL + GAP;

	/** Room for the ship to spin inside its cell without clipping the corners */
	private static final float FIT = 0.75F;
	private static final long SPIN_PERIOD = 9000L;
	/** Where a ship rests when it isn't the hovered one: a three quarter view showing front, side and top */
	private static final float RESTING_ANGLE = 45F;

	private static final long MAX_UNPACKED = 2097152L;

	protected final Screen parent;
	private final List<Cell<T>> ships = new ArrayList<>();
	private MenuScrollBar scrollBar;

	protected GummiShipGridScreen(String title, Color color, @Nullable Screen parent) {
		super(title, color);
		this.parent = parent;
		this.shouldCloseOnMenu = true;
	}

	@Override
	public void init() {
		super.init();
		ships.clear();
		loadShips();
		scrollBar = new MenuScrollBar(gridLeft() + COLUMNS * CELL + (COLUMNS - 1) * GAP + 6, gridTop(), gridBottom(), viewHeight(), contentHeight(), false);
	}

	/** Reads a compressed ship. Without a name it uses the one the ship was built with */
	protected void addShip(@Nullable String name, byte[] data, T extra) {
		try {
			CompoundTag tag = NbtIo.readCompressed(new ByteArrayInputStream(data), NbtAccounter.create(MAX_UNPACKED));
			GummiStructure structure = new GummiStructure(minecraft.level.registryAccess(), tag);
			ships.add(new Cell<>(name == null ? structure.getName() : name, structure, shell(structure), extra));
		} catch (Exception e) {
			KingdomKeys.LOGGER.warn("Skipping unreadable gummi ship {}", name, e);
		}
	}

	protected abstract void loadShips();

	protected abstract Component emptyMessage();

	protected abstract void choose(Cell<T> cell);

	/** What goes at the top of a cell, by default which hangar the ship needs and how big it is */
	protected Component label(Cell<T> cell) {
		return Component.literal(size(cell.structure()));
	}

	protected List<Component> tooltip(Cell<T> cell) {
		return List.of();
	}

	static List<BlockPos> shell(GummiStructure structure) {
		BlockState[][][] blocks = structure.getBlocks();
		List<BlockPos> visible = new ArrayList<>();

		for (int x = 0; x < structure.getWidth(); x++) {
			for (int y = 0; y < structure.getHeight(); y++) {
				for (int z = 0; z < structure.getDepth(); z++) {
					if (!present(blocks, x, y, z)) {
						continue;
					}

					// Ignore buried blocks to make render lighter (only ignores solid ones)
					boolean buried = opaque(blocks, x - 1, y, z) && opaque(blocks, x + 1, y, z)
							&& opaque(blocks, x, y - 1, z) && opaque(blocks, x, y + 1, z)
							&& opaque(blocks, x, y, z - 1) && opaque(blocks, x, y, z + 1);

					if (!buried) {
						visible.add(new BlockPos(x, y, z));
					}
				}
			}
		}

		return visible;
	}

	private static BlockState at(BlockState[][][] blocks, int x, int y, int z) {
		if (x < 0 || y < 0 || z < 0 || x >= blocks.length || y >= blocks[x].length || z >= blocks[x][y].length) {
			return null;
		}
		return blocks[x][y][z];
	}

	private static boolean present(BlockState[][][] blocks, int x, int y, int z) {
		BlockState state = at(blocks, x, y, z);
		return state != null && !state.isAir();
	}

	private static boolean opaque(BlockState[][][] blocks, int x, int y, int z) {
		BlockState state = at(blocks, x, y, z);
		return state != null && !state.isAir() && state.canOcclude();
	}

	@Override
	public void render(@NotNull GuiGraphics gui, int mouseX, int mouseY, float partialTicks) {
		drawMenuBackground(gui, mouseX, mouseY, partialTicks);

		if (ships.isEmpty()) {
			gui.drawCenteredString(font, emptyMessage(), width / 2, height / 2, 0xA0A0A0);
			return;
		}

		float spin = (System.currentTimeMillis() % SPIN_PERIOD) / (float) SPIN_PERIOD * 360F;

		Cell<T> pointed = null;
		gui.enableScissor(0, gridTop(), width, gridBottom());
		for (int i = 0; i < ships.size(); i++) {
			int x = cellX(i);
			int y = cellY(i);
			if (y + CELL + LABEL < gridTop() || y > gridBottom()) {
				continue;
			}
			Cell<T> ship = ships.get(i);
			boolean hovered = hovering(mouseX, mouseY, x, y);
			if (hovered) {
				pointed = ship;
			}

			gui.fill(x, y, x + CELL, y + CELL + LABEL, hovered ? 0x50FFFFFF : 0x60000000);
			gui.renderOutline(x, y, CELL, CELL + LABEL, hovered ? 0xFFFFFFFF : 0xFF404040);

			GummiStructure structure = ship.structure();
			BoundingBox bounds = new BoundingBox(0, 0, 0, structure.getWidth() - 1, structure.getHeight() - 1, structure.getDepth() - 1);
			float scale = CELL * FIT / Math.max(structure.getWidth(), Math.max(structure.getHeight(), structure.getDepth()));
			renderShip(gui, structure, ship.visible(), bounds, x + CELL / 2F, y + CELL / 2F, scale, hovered ? spin : RESTING_ANGLE);

			gui.drawCenteredString(font, label(ship), x + CELL / 2, y + 2, 0xC0C0C0);
			ClientUtils.drawScrollingString(gui, font, Component.literal(ship.name()), x + 2, x + CELL - 2, y + CELL + 1, 0xFFFFFF, true);
		}
		gui.disableScissor();

		scrollBar.render(gui, mouseX, mouseY, partialTicks);

		if (pointed != null && !tooltip(pointed).isEmpty()) {
			gui.pose().pushPose();
			gui.pose().translate(0, 0, 200); // Over the ships
			gui.renderComponentTooltip(font, tooltip(pointed), mouseX, mouseY);
			gui.pose().popPose();
		}
	}

	private static String size(GummiStructure structure) {
		int side = Math.max(structure.getWidth(), Math.max(structure.getHeight(), structure.getDepth()));
		int level = Math.max(0, Mth.ceil((side - 5) / 2F));

		return "Lv" + (level + 1) + " " + side + "³";
	}

	/** Draws a ship seen from above and turned by spin, with the center of its bounds at x, y */
	static void renderShip(GuiGraphics gui, GummiStructure structure, List<BlockPos> visible, BoundingBox bounds, float x, float y, float scale, float spin) {
		BlockState[][][] blocks = structure.getBlocks();

		PoseStack pose = gui.pose();
		pose.pushPose();
		{
			pose.translate(x, y, 100F);
			pose.scale(scale, -scale, scale);
			pose.mulPose(Axis.XP.rotationDegrees(30F));
			pose.mulPose(Axis.YP.rotationDegrees(spin));
			pose.translate(-bounds.minX() - bounds.getXSpan() / 2F, -bounds.minY() - bounds.getYSpan() / 2F, -bounds.minZ() - bounds.getZSpan() / 2F);

			Lighting.setupFor3DItems();
			MultiBufferSource.BufferSource buffers = gui.bufferSource();

			for (BlockPos at : visible) {
				pose.pushPose();
				pose.translate(at.getX(), at.getY(), at.getZ());
				Minecraft.getInstance().getBlockRenderer().renderSingleBlock(blocks[at.getX()][at.getY()][at.getZ()], pose, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, Sheets.translucentCullBlockSheet());
				pose.popPose();
			}

			gui.flush();
		}
		pose.popPose();
	}

	@Override
	public boolean mouseClicked(double mouseX, double mouseY, int button) {
		scrollBar.mouseClicked(mouseX, mouseY, button);

		for (int i = 0; i < ships.size(); i++) {
			if (hovering((int) mouseX, (int) mouseY, cellX(i), cellY(i))) {
				choose(ships.get(i));
				return true;
			}
		}

		return super.mouseClicked(mouseX, mouseY, button);
	}

	@Override
	public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
		scrollBar.mouseDragged(mouseX, mouseY, button, dragX, dragY);
		scrollBar.updateScroll();
		return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
	}

	@Override
	public boolean mouseReleased(double mouseX, double mouseY, int button) {
		scrollBar.mouseReleased(mouseX, mouseY, button);
		return super.mouseReleased(mouseX, mouseY, button);
	}

	@Override
	public boolean mouseScrolled(double mouseX, double mouseY, double deltaX, double deltaY) {
		scrollBar.mouseScrolled(mouseX, mouseY, deltaX, deltaY);
		return true;
	}

	@Override
	public void onClose() {
		minecraft.setScreen(parent);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	private int gridLeft() {
		return (width - (COLUMNS * CELL + (COLUMNS - 1) * GAP)) / 2;
	}

	private int gridTop() {
		return (int) topBarHeight + 4;
	}

	private int gridBottom() {
		return (int) (topBarHeight + middleHeight) - 4;
	}

	private int viewHeight() {
		return gridBottom() - gridTop();
	}

	private int contentHeight() {
		return (ships.size() + COLUMNS - 1) / COLUMNS * ROW - GAP;
	}

	private int cellX(int index) {
		return gridLeft() + (index % COLUMNS) * (CELL + GAP);
	}

	private int cellY(int index) {
		return gridTop() + (index / COLUMNS) * ROW - (int) scrollBar.scrollOffset;
	}

	private boolean hovering(int mouseX, int mouseY, int x, int y) {
		return mouseY >= gridTop() && mouseY < gridBottom() && mouseX >= x && mouseX < x + CELL && mouseY >= y && mouseY < y + CELL + LABEL;
	}

	protected record Cell<T>(String name, GummiStructure structure, List<BlockPos> visible, T data) {
	}
}
