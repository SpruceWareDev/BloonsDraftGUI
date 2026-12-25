package dev.spruce.draftgui.utils;

import com.raylib.Raylib;

import java.awt.*;

public class Colours {

    public static final Raylib.Color DARKEST = javaColorToRaylibColor(new Color(88, 13, 115));
    public static final Raylib.Color DARKER = javaColorToRaylibColor(new Color(130, 42, 143));
    public static final Raylib.Color DARK = javaColorToRaylibColor(new Color(131, 51, 157));
    public static final Raylib.Color MEDIUM = javaColorToRaylibColor(new Color(158, 98, 182));
    public static final Raylib.Color LIGHT = javaColorToRaylibColor(new Color(197, 135, 255));

    public static Raylib.Color rgb(int r, int g, int b) {
        return new Raylib.Color().r((byte) r).g((byte) g).b((byte) b).a((byte) 255);
    }

    public static Raylib.Color rgba(int r, int g, int b, int a) {
        return new Raylib.Color().r((byte) r).g((byte) g).b((byte) b).a((byte) a);
    }

    public static Raylib.Color javaColorToRaylibColor(Color color) {
        return new Raylib.Color().r((byte) color.getRed()).g((byte) color.getGreen()).b((byte) color.getBlue()).a((byte) color.getAlpha());
    }

    /**
     * Darkens a given Color by a specified amount.
     *
     * @param color  The original color to darken.
     * @param amount The amount to darken the color, where 0 leaves the color unchanged
     *               and 1 makes it completely black. Values outside the range [0, 1]
     *               will be clamped.
     * @return A new Color that is darkened by the specified amount.
     */
    public static Raylib.Color darkenColor(Raylib.Color color, float amount) {
        // Clamp the amount to the range [0, 1]
        amount = Math.max(0, Math.min(1, amount));

        // Calculate the darkened RGB values
        int r = (int) (color.r() * (1 - amount));
        int g = (int) (color.g() * (1 - amount));
        int b = (int) (color.b() * (1 - amount));

        // Return the new darkened color with the same alpha value
        return new Raylib.Color().r((byte) r).g((byte) g).b((byte) b).a(color.a());
    }
}
