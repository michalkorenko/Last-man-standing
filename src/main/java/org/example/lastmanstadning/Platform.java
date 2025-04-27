package org.example.lastmanstadning;

public class Platform {
    private double x, y;     // pozicia platformy
    private double width, height; // rozmery platformy

    // kontruktor
    public Platform(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // gettery pre poziciu a rozmery
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
