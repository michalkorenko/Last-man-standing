package org.example.lastmanstadning;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.image.Image;

public class Map {
    private final List<Platform> platforms;
    private final Image backgroundImage;
    private double width = 1920;
    private double height = 1080;

    // Konstruktor Mapy
    public Map() {
        this.platforms = new ArrayList<>();
        this.backgroundImage = new Image(getClass().getResourceAsStream("/vectory-bg-test-2.jpg"));
    }

    // Nacitanie platform do mapy
    public void loadMap() {
        platforms.add(new Platform(150, 150, 100, 20));
        platforms.add(new Platform(100, 350, 200, 20));
        platforms.add(new Platform(150, 550, 100, 20));
        platforms.add(new Platform(100, 750, 200, 20));
        platforms.add(new Platform(550, 250, 300, 20));
        platforms.add(new Platform(550, 450, 300, 20));
        platforms.add(new Platform(550, 650, 300, 20));
        platforms.add(new Platform(1050, 150, 100, 20));
        platforms.add(new Platform(1000, 350, 200, 20));
        platforms.add(new Platform(1050, 550, 100, 20));
        platforms.add(new Platform(1000, 750, 200, 20));

    }

    // Vykreslenie mapy
    public void drawMap(GraphicsContext gc) {
        gc.drawImage(backgroundImage, 0, 0, width, height);
        for (Platform platform : platforms) {
            gc.setFill(Color.BLACK);
            gc.fillRect(platform.getX(), platform.getY(), platform.getWidth(), platform.getHeight());  // Vykreslenie platformy
        }
    }

    //Nastavovanie vysky
    public void setWindowSize(double width, double height) {
        this.width = width;
        this.height = height;
    }


    public List<Platform> getPlatforms() {
        return platforms;
    }
}

