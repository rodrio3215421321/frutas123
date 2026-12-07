package com.onepiece.fruits.ability;

public enum FruitCategory {
    PARAMECIA("Paramecia", "§fParamecia§r", 0xFFFFFF),
    LOGIA("Logia", "§bLogia§r", 0x00FFFF),
    ZOAN("Zoan", "§6Zoan§r", 0xFFA500);
    private final String name, displayName; private final int color;
    FruitCategory(String n, String dn, int c) { name = n; displayName = dn; color = c; }
    public String getName() { return name; }
    public String getDisplayName() { return displayName; }
    public int getColor() { return color; }
}
