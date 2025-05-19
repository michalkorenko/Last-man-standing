package org.example.lastmanstadning;

import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.image.Image;

public class Map {
    private final List<Platform> platforms;
    private final Image backgroundImage;
    private double width = 1920;
    private double height = 1080;

    public Map() {
        this.platforms = new ArrayList<>();
        this.backgroundImage = new Image(getClass().getResourceAsStream("/vectory-bg-test-2.jpg"));
    }

    // Nacitanie platform do mapy
    public void loadMap() {
        platforms.add(new Platform(100, 250, 200, 20));
        platforms.add(new Platform(300, 250, 200, 20));
        platforms.add(new Platform(500, 250, 200, 20));
        platforms.add(new Platform(700, 250, 200, 20));
        platforms.add(new Platform(900, 250, 200, 20));
        platforms.add(new Platform(1100, 250, 200, 20));
        platforms.add(new Platform(100, 350, 200, 20));
        platforms.add(new Platform(300, 350, 200, 20));
        platforms.add(new Platform(500, 350, 200, 20));
        platforms.add(new Platform(700, 350, 200, 20));
        platforms.add(new Platform(900, 350, 200, 20));
        platforms.add(new Platform(1100, 350, 200, 20));
        platforms.add(new Platform(100, 450, 200, 20));
        platforms.add(new Platform(300, 450, 200, 20));
        platforms.add(new Platform(500, 450, 200, 20));
        platforms.add(new Platform(700, 450, 200, 20));
        platforms.add(new Platform(900, 450, 200, 20));
        platforms.add(new Platform(1100, 450, 200, 20));
        platforms.add(new Platform(100, 550, 200, 20));
        platforms.add(new Platform(300, 550, 200, 20));
        platforms.add(new Platform(500, 550, 200, 20));
        platforms.add(new Platform(700, 550, 200, 20));
        platforms.add(new Platform(900, 550, 200, 20));
        platforms.add(new Platform(1100, 550, 200, 20));
        platforms.add(new Platform(100, 650, 200, 20));
        platforms.add(new Platform(300, 650, 200, 20));
        platforms.add(new Platform(500, 650, 200, 20));
        platforms.add(new Platform(700, 650, 200, 20));
        platforms.add(new Platform(900, 650, 200, 20));
        platforms.add(new Platform(1100, 650, 200, 20));

    }

    // Vykreslenie mapy
    public void drawMap(GraphicsContext gc) {
        gc.drawImage(backgroundImage, 0, 0, width, height);
        for (Platform platform : platforms) {
            gc.drawImage(platform.getPlatformImage(), platform.getX(), platform.getY(), platform.getWidth(), platform.getHeight());
        }
    }

    public List<Platform> getPlatforms() {
        return platforms;
    }
}

