package com.onepiece.fruits.ability;

import net.minecraft.util.Formatting;

public enum FruitType {
    GOMU_GOMU("Gomu Gomu no Mi", "Rubber Human", FruitCategory.PARAMECIA,
        "§bGives the user a rubber body, allowing them to stretch, bounce, and inflate.", 0xFF69B4, 0xFF1493),
    MERA_MERA("Mera Mera no Mi", "Fire Human", FruitCategory.LOGIA,
        "§cAllows the user to create, control, and transform into fire at will.", 0xFF4500, 0xFF8C00),
    GORO_GORO("Goro Goro no Mi", "Lightning Human", FruitCategory.LOGIA,
        "§eGrants control over lightning, intangibility, and mantra.", 0xFFD700, 0xFFA500),
    HIE_HIE("Hie Hie no Mi", "Ice Human", FruitCategory.LOGIA,
        "§bAllows the user to create, control, and transform into ice.", 0x00BFFF, 0x87CEEB),
    YAMI_YAMI("Yami Yami no Mi", "Darkness Human", FruitCategory.LOGIA,
        "§8Controls darkness and gravity, nullifying other Devil Fruit powers.", 0x2F2F2F, 0x1A1A1A);

    private final String displayName, userTitle, description;
    private final FruitCategory category;
    private final int primaryColor, secondaryColor;

    FruitType(String dn, String ut, FruitCategory cat, String desc, int pc, int sc) {
        displayName = dn; userTitle = ut; category = cat; description = desc; primaryColor = pc; secondaryColor = sc;
    }
    public String getDisplayName() { return displayName; }
    public String getUserTitle() { return userTitle; }
    public FruitCategory getCategory() { return category; }
    public String getDescription() { return description; }
    public int getPrimaryColor() { return primaryColor; }
    public int getSecondaryColor() { return secondaryColor; }
    public Formatting getChatColor() {
        return switch (this) {
            case GOMU_GOMU -> Formatting.LIGHT_PURPLE;
            case MERA_MERA -> Formatting.RED;
            case GORO_GORO -> Formatting.YELLOW;
            case HIE_HIE -> Formatting.AQUA;
            case YAMI_YAMI -> Formatting.DARK_GRAY;
        };
    }
}
