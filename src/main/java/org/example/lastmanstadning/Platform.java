package org.example.lastmanstadning;

import javafx.scene.image.Image;

public class Platform {
    private final double x, y;
    private final double width, height;
    private final Image platformImage;

    // Konstruktor platformy
    public Platform(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.platformImage = new Image(getClass().getResourceAsStream("/grassplatform.png"));
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Image getPlatformImage() {
        return platformImage;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
