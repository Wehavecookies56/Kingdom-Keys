package online.kingdomkeys.kingdomkeys.block.gummi;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.List;

/** Each one gives the ship that carries it a boost to store */
public class GummiHasteBlock extends GummiBlockBase {
    public static final int MAX_BOOSTS = 3;

    public GummiHasteBlock(GummiBlockProperties gummiProperties) {
        super(gummiProperties);
    }

    @Override
    protected void appendStats(List<Component> tooltip) {
        tooltip.add(Component.translatable("kingdomkeys.gummi.block.haste", MAX_BOOSTS).withStyle(ChatFormatting.GRAY));
    }
}
