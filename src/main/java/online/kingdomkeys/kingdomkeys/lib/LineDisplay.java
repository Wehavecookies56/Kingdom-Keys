package online.kingdomkeys.kingdomkeys.lib;

import net.minecraft.network.chat.Component;

public enum LineDisplay {
    OFF("off"), ODD("odd"), EVEN("even"), BOTH("both");

    final String name;

    LineDisplay(String name) {
        this.name = name;
    }

    public Component getDisplayName() {
        return Component.translatable("kingdomkeys.gummi.hangar.area." + this.name);
    }

    public LineDisplay next() {
        return switch (this) {
            case OFF -> ODD;
            case ODD -> EVEN;
            case EVEN -> BOTH;
            case BOTH -> OFF;
        };
    }

    public boolean shows(boolean even) {
        return this == BOTH || this == (even ? EVEN : ODD);
    }

}
