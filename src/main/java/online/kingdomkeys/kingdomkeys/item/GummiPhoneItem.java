package online.kingdomkeys.kingdomkeys.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import online.kingdomkeys.kingdomkeys.api.item.IItemCategory;
import online.kingdomkeys.kingdomkeys.api.item.ItemCategory;
import online.kingdomkeys.kingdomkeys.data.GummiShipData;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.network.stc.SCOpenGummiPhone;

import java.util.List;
import java.util.Optional;

public class GummiPhoneItem extends Item implements IItemCategory, ICreativeTab {
	public GummiPhoneItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		if (context.getPlayer() instanceof ServerPlayer player) {
			open(player, context.getItemInHand(), Optional.of(context.getClickedPos()));
		}
		return InteractionResult.sidedSuccess(context.getLevel().isClientSide);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (player instanceof ServerPlayer serverPlayer) {
			open(serverPlayer, stack, Optional.empty());
		}
		return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
	}

	private static void open(ServerPlayer player, ItemStack stack, Optional<BlockPos> clicked) {
		importShip(player, stack);
		SCOpenGummiPhone.send(player, clicked);
	}

	// Phones used to keep a ship themselves
	private static void importShip(ServerPlayer player, ItemStack stack) {
		GummiStructure structure = stack.get(ModComponents.GUMMI_STRUCTURE);
		if (structure == null) {
			return;
		}
		if (!player.getUUID().equals(structure.getOwnerID())) {
			player.displayClientMessage(Component.translatable("kingdomkeys.gummi.phone.not_yours"), true);
			return;
		}

		CompoundTag tag = new CompoundTag();
		tag.put("data", structure.serializeNBT(player.registryAccess()));
		tag.putFloat("damage", stack.getOrDefault(ModComponents.GUMMI_DAMAGE, 0F));
		tag.putInt("fuel", stack.getOrDefault(ModComponents.GUMMI_FUEL, 0));
		GummiShipData.get(player.server).importStored(player, tag);

		stack.remove(ModComponents.GUMMI_STRUCTURE);
		stack.remove(ModComponents.GUMMI_DAMAGE);
		stack.remove(ModComponents.GUMMI_FUEL);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		if (stack.has(ModComponents.GUMMI_STRUCTURE)) {
			tooltip.add(Component.translatable("kingdomkeys.gummi.phone.call_ship").withStyle(ChatFormatting.GRAY).append(ChatFormatting.RED + stack.get(ModComponents.GUMMI_STRUCTURE).getName()));
		}
		tooltip.add(Component.translatable("kingdomkeys.gummi.phone.open_hint").withStyle(ChatFormatting.GRAY));
		tooltip.add(Component.translatable("kingdomkeys.gummi.phone.store_hint").withStyle(ChatFormatting.GRAY));
		super.appendHoverText(stack, context, tooltip, flag);
	}

	@Override
	public ItemCategory getCategory() {
		return ItemCategory.MISC;
	}

	@Override
	public ICreativeTab.Tab getTab() {
		return Tab.GUMMI;
	}
}
