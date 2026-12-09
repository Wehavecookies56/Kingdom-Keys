package online.kingdomkeys.kingdomkeys.client.gui.elements.buttons;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.NeoForge;
import online.kingdomkeys.kingdomkeys.ability.Ability;
import online.kingdomkeys.kingdomkeys.ability.ModAbilities;
import online.kingdomkeys.kingdomkeys.api.event.EquipmentEvent;
import online.kingdomkeys.kingdomkeys.api.item.IKeychain;
import online.kingdomkeys.kingdomkeys.api.item.ItemCategory;
import online.kingdomkeys.kingdomkeys.client.ClientUtils;
import online.kingdomkeys.kingdomkeys.client.gui.elements.MenuBackground;
import online.kingdomkeys.kingdomkeys.client.gui.menu.items.equipment.MenuEquipmentScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.items.equipment.MenuEquipmentSelectorScreen;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.driveform.DriveForm;
import online.kingdomkeys.kingdomkeys.item.BagItem;
import online.kingdomkeys.kingdomkeys.item.KeybladeItem;
import online.kingdomkeys.kingdomkeys.lib.Constants;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.menu.BagInventory;
import online.kingdomkeys.kingdomkeys.network.PacketHandler;
import online.kingdomkeys.kingdomkeys.network.cts.CSEquipKeychain;
import online.kingdomkeys.kingdomkeys.network.cts.CSSummonKeyblade;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.awt.*;
import java.util.List;

public class MenuSelectEquipmentButton extends MenuButtonBase {
	public ItemStack stack;
	public int slot;
	boolean selected;
	int colour, labelColour;
	MenuEquipmentSelectorScreen parent;
	Minecraft minecraft;

	public MenuSelectEquipmentButton(ItemStack stack, int slot, int x, int y, int widthIn, MenuEquipmentSelectorScreen parent, int colour) {
		super(x, y, widthIn, 20, "", b -> {
			if (b.visible && b.active) {
				if (slot != -1) {
					Player player = Minecraft.getInstance().player;
					PlayerData playerData = PlayerData.get(player);
					// Slots at or below the offset are inside the keychains bag rather than the inventory
					boolean fromBag = slot <= MenuEquipmentSelectorScreen.BAG_OFFSET;
					ItemStack stackToEquip;

					if (fromBag) {
						if (!Utils.hasOnlyOneBag(player, BagItem.Type.KEYCHAINS_BAG)) //Only one bag should be in the inv
							return;

						ItemStack keychainBag = Utils.getBag(player, BagItem.Type.KEYCHAINS_BAG);
						if (keychainBag.isEmpty())
							return;
						if (!(keychainBag.getCapability(Capabilities.ItemHandler.ITEM) instanceof BagInventory bagInv))
							return;

						stackToEquip = bagInv.getStackInSlot(Math.abs(slot - MenuEquipmentSelectorScreen.BAG_OFFSET));
					} else {
						stackToEquip = player.getInventory().getItem(slot);
					}

					if (playerData.canEquipKeychain(parent.form, stackToEquip) && !NeoForge.EVENT_BUS.post(new EquipmentEvent.Keychain(player, playerData.getEquippedKeychain(parent.form), stackToEquip, slot, parent.form)).isCanceled()) {
						if (Utils.findSummoned(player.getInventory(), playerData.getEquippedKeychain(DriveForm.NONE)) > -1)
							PacketHandler.sendToServer(new CSSummonKeyblade(true));
						PacketHandler.sendToServer(new CSEquipKeychain(parent.form, slot));
						ItemStack stackPreviouslyEquipped = playerData.equipKeychain(parent.form, stackToEquip);

						if (stackPreviouslyEquipped != null) {
							if (fromBag) {
								ItemStack keychainBag = Utils.getBag(player, BagItem.Type.KEYCHAINS_BAG);
								if (keychainBag.getCapability(Capabilities.ItemHandler.ITEM) instanceof BagInventory bagInv) {
									bagInv.setStackInSlot(Math.abs(slot - MenuEquipmentSelectorScreen.BAG_OFFSET), stackPreviouslyEquipped);
								}
							} else {
								player.getInventory().setItem(slot, stackPreviouslyEquipped);
							}
						}
					}
				} else {
					Minecraft.getInstance().setScreen(new MenuEquipmentScreen());
				}
			}
		});
		this.stack = stack;
		width = widthIn;//(int) (parent.width * 0.29F);
		height = 14;
		this.colour = colour;
		this.labelColour = 0xFFEB1C;
		this.parent = parent;
		this.slot = slot;
		minecraft = Minecraft.getInstance();
	}

	@Override
	public void setWidth(int width) {
		super.setWidth(width);
	}

	@Override
	public void renderWidget(GuiGraphics gui, int mouseX, int mouseY, float partialTicks) {
		PoseStack matrixStack = gui.pose();
		isHovered = mouseX > getX() && mouseY >= getY() && mouseX < getX() + width && mouseY < getY() + height;
		Color col = Color.decode(String.valueOf(colour));
		RenderSystem.setShaderColor(1, 1, 1, 1);
		ItemCategory category = ItemCategory.TOOL;
		
		KeybladeItem keyblade;
		if(ItemStack.matches(stack, ItemStack.EMPTY) || !(stack.getItem() instanceof IKeychain)) {
			keyblade = null;
		} else {
			keyblade = ((IKeychain) stack.getItem()).toSummon();
		}
		if (visible) {
			Lighting.setupForFlatItems();
			float itemWidth = width * 0.6F;
			matrixStack.pushPose();
			RenderSystem.enableBlend();
			
			RenderSystem.setShaderColor(col.getRed() / 255F, col.getGreen() / 255F, col.getBlue() / 255F, 1);
			matrixStack.translate(getX() + 0.6F, getY(), 0);
			matrixStack.scale(0.5F, 0.5F, 1);
			gui.blit(Constants.MENU_TEXTURE, 0, 0, 166, 34, 18, 28);
			gui.blit(Constants.MENU_TEXTURE, 16, 0, (int) ((itemWidth * 2) - (17 + 17))+2, 28, 186, 34, 2, 28, 256, 256);
			gui.blit(Constants.MENU_TEXTURE, (int) ((itemWidth * 2) - 17), 0, 186, 34, 17, 28);
			RenderSystem.setShaderColor(1, 1, 1, 1);
			gui.blit(Constants.MENU_TEXTURE, 6, 4, category.getU(), category.getV(), 20, 20);
			matrixStack.popPose();
			String itemName = keyblade == null ? "---" : new ItemStack(keyblade).getHoverName().getString();

			gui.drawString(minecraft.font, itemName, getX() + 15, getY() + 3, 0xFFFFFF);
			float labelWidth = width * 0.39F;

			matrixStack.pushPose();
			{
				RenderSystem.enableBlend();
				RenderSystem.setShaderColor(col.getRed() / 255F, col.getGreen() / 255F, col.getBlue() / 255F, 1);
				matrixStack.translate(getX() + itemWidth + 2.1F, getY(), 0);
				matrixStack.scale(0.5F, 0.5F, 1);
				gui.blit(Constants.MENU_TEXTURE, 0, 0, 219, 34, 15, 28);
				gui.blit(Constants.MENU_TEXTURE, 13, 0, (int) ((labelWidth * 2) - (17 + 14))+2, 28, 186, 34, 2, 28, 256, 256);
				gui.blit(Constants.MENU_TEXTURE, (int) ((labelWidth * 2) - 17), 0, 186, 34, 17, 28);
			}
			matrixStack.popPose();

			String ab = "N/A";
			if (keyblade != null) {
				int level = keyblade.getKeybladeLevel(stack);
				List<ResourceLocation> abilities = Utils.getKeybladeAbilitiesAtLevel(keyblade, level);
				if (!abilities.isEmpty()) {
					Ability a = ModAbilities.registry.get(abilities.get(0));
					ab = Utils.translateToLocal(a.getTranslationKey());
					if(abilities.size() > 1) {
						ab+= " [+"+(abilities.size()-1)+"]";
					}
				}
			}

			float centerX = (labelWidth / 2) - (minecraft.font.width(ab) / 2);
			RenderSystem.setShaderColor(1,1,1,1);
			gui.drawString(minecraft.font, ab, (int) (getX() + itemWidth + centerX + 3), getY() + 3, labelColour);

			if (isButtonRendered(mouseY) && (selected || isHovered)) { //highlighted
				matrixStack.pushPose();
				{
					RenderSystem.enableBlend();
					matrixStack.translate(getX() + 0.6F, getY(), 0);
					matrixStack.scale(0.5F, 0.5F, 1);
					gui.blit(Constants.MENU_TEXTURE, 0, 0, 128, 34, 18, 28);
					gui.blit(Constants.MENU_TEXTURE, 16, 0, (int) ((itemWidth * 2) - (17 * 2)) + 2, 28, 148, 34, 2, 28, 256, 256);
					gui.blit(Constants.MENU_TEXTURE, (int) ((itemWidth * 2) - 17), 0, 148, 34, 17, 28);
					RenderSystem.disableBlend();
				}
				matrixStack.popPose();
			}

		}
	}

	public void renderData(GuiGraphics gui, int mouseX, int mouseY, float partialTicks) {
		KeybladeItem keyblade = ItemStack.matches(stack, ItemStack.EMPTY) || !(stack.getItem() instanceof IKeychain) ? null : ((IKeychain) stack.getItem()).toSummon();
		PoseStack matrixStack = gui.pose();
		Font fr = minecraft.font;

		if (isButtonRendered(mouseY) && (selected || isHovered)) { //Render stuff on the right
			if(keyblade != null) {
				float iconPosX = parent.width * 0.69F;
				float iconPosY = parent.height * 0.1833F;
				float iconHeight = parent.height * 0.3148F;
				Lighting.setupForFlatItems();
				matrixStack.pushPose();
				{
					matrixStack.translate(iconPosX, iconPosY, 0);
					matrixStack.scale(0.0625F * iconHeight, 0.0625F * iconHeight, 1);
					ClientUtils.drawItemAsIcon(new ItemStack(keyblade), matrixStack, 0, 0, 16);
				}
				matrixStack.popPose();
				float strPosX = parent.width * 0.685F;
				float strPosY = parent.height * 0.5185F;
				float strNumPosX = parent.width * 0.78F;
				float magPosY = parent.height * 0.5657F;
				float abiPosX = parent.width * 0.72F;
				float abiPosY = parent.height * 0.62F;

				String strengthStr = String.valueOf(keyblade.getStrength(stack));
				String magicStr = String.valueOf(keyblade.getMagic(stack));
				PlayerData playerData = PlayerData.get(minecraft.player);
				int strength = playerData.getStrength(true) + keyblade.getStrength(stack);
				int magic = playerData.getMagic(true) + keyblade.getMagic(stack);

				String totalStrengthStr = String.valueOf(strength);
				String totalMagicStr = String.valueOf(magic);
				String openBracketStr = " [ ";
				String openBracketMag = " [ ";
				String totalStr = String.valueOf(strength);
				String totalMag = String.valueOf(magic);
				if (totalStr.length() == 1) {
					openBracketStr += " ";
				}
				if (totalMag.length() == 1) {
					openBracketMag += " ";
				}

				gui.drawString(fr, Component.translatable(Strings.Gui_Menu_Status_Strength).getString(), (int) strPosX, (int) strPosY, 0xEE8603);
				gui.drawString(fr, strengthStr, (int) strNumPosX, (int) strPosY, 0xFFFFFF);
				gui.drawString(fr, openBracketStr, (int) strNumPosX + fr.width(strengthStr), (int) strPosY, 0xBF6004);
				gui.drawString(fr, totalStrengthStr, (int) strNumPosX + fr.width(strengthStr) + fr.width(openBracketStr), (int) strPosY, 0xFBEA21);
				gui.drawString(fr, "]", (int) strNumPosX + fr.width(strengthStr) + fr.width(openBracketStr) + fr.width(totalStrengthStr), (int) strPosY, 0xBF6004);

				gui.drawString(fr, Component.translatable(Strings.Gui_Menu_Status_Magic).getString(), (int) strPosX, (int) magPosY, 0xEE8603);
				gui.drawString(fr, magicStr, (int) strNumPosX, (int) magPosY, 0xFFFFFF);
				gui.drawString(fr, openBracketMag, (int) strNumPosX + fr.width(magicStr), (int) magPosY, 0xBF6004);
				gui.drawString(fr, totalMagicStr, (int) strNumPosX + fr.width(magicStr) + fr.width(openBracketMag), (int) magPosY, 0xFBEA21);
				gui.drawString(fr, "]", (int) strNumPosX + fr.width(magicStr) + fr.width(openBracketMag) + fr.width(totalMagicStr), (int) magPosY, 0xBF6004);
				int level = keyblade.getKeybladeLevel(stack);

				List<ResourceLocation> abilities = Utils.getKeybladeAbilitiesAtLevel(keyblade,level);

				if(!abilities.isEmpty()) {
					gui.drawString(fr, ChatFormatting.UNDERLINE + Component.translatable(Strings.Gui_Menu_Status_Abilities).getString(), (int) abiPosX, (int) abiPosY, 0xEE8603);
					for(int i = 0; i < abilities.size();i++) {
						Ability ability = ModAbilities.registry.get(abilities.get(i));
						gui.blit(Constants.MENU_TEXTURE, (int) strPosX-2, (int) abiPosY + ((i+1)*12)-4, 73, 102, 12, 12);
						gui.drawString(fr, Utils.translateToLocal(ability.getTranslationKey()), (int) strPosX+14, (int) abiPosY + ((i+1)*12)-1, 0xFFFFFF);
					}
				}
				ClientUtils.drawSplitString(gui, keyblade.getDesc(), (int) MenuBackground.tooltipPosX, (int) MenuBackground.tooltipPosY, (int) (parent.width * 0.46875F), 0x43B5E9);
			}
		}
		Lighting.setupForFlatItems();
	}

	@Override
	public boolean mouseClicked(double mouseX, double mouseY, int button) {
		if(isButtonRendered(mouseY))
			return super.mouseClicked(mouseX, mouseY, button);
		else
			return false;
	}

	public boolean isButtonRendered(double mouseY){
		return mouseY >= parent.scrollBar.getY() && mouseY <= parent.scrollBar.getBottom()+2;
	}

	@Override
	public void playDownSound(SoundManager soundHandler) {
		soundHandler.play(SimpleSoundInstance.forUI(ModSounds.menu_in.get(), 1.0F, 1.0F));
	}
}
