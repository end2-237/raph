package com.stylix.util;

import java.awt.*;

public class Theme {
    // Palette couleurs STYLIX
    public static final Color AUBERGINE       = new Color(0x3B1A3A);
    public static final Color AUBERGINE_MID   = new Color(0x5C2E5A);
    public static final Color AUBERGINE_LIGHT = new Color(0x8B4F88);
    public static final Color OR              = new Color(0xC9963A);
    public static final Color OR_LIGHT        = new Color(0xE8B96A);
    public static final Color OR_PALE         = new Color(0xF5E4C0);
    public static final Color CREME           = new Color(0xFAF5EE);
    public static final Color CREME_DARK      = new Color(0xEDE4D6);
    public static final Color BG              = new Color(0xF0E9E0);
    public static final Color BLANC           = Color.WHITE;
    public static final Color GRIS            = new Color(0x9A9590);
    public static final Color TEXTE           = new Color(0x1E0E1D);
    public static final Color TEXTE_LIGHT     = new Color(0x6B5569);
    public static final Color SUCCESS         = new Color(0x2D7A4F);
    public static final Color SUCCESS_BG      = new Color(0xE8F5EE);
    public static final Color WARNING         = new Color(0xA0621A);
    public static final Color WARNING_BG      = new Color(0xFDF3E0);
    public static final Color DANGER          = new Color(0x8B2020);
    public static final Color DANGER_BG       = new Color(0xFDEAEA);
    public static final Color INFO            = new Color(0x5C2E5A);
    public static final Color INFO_BG         = new Color(0xEEE9F7);

    // Typographies
    public static Font cormorant(int style, float size) {
        return new Font("Serif", style, (int) size);
    }

    public static Font dmSans(int style, float size) {
        return new Font("SansSerif", style, (int) size);
    }
}
