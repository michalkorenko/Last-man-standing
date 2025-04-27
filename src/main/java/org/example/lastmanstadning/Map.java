package org.example.lastmanstadning;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Reflection;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.image.Image;

public class Map {
    private final List<Platform> platforms;
    private final Image backgroundImage;
    private double width = 800;
    private double height = 600;

    // konstruktory Mapy
    public Map() {
        this.platforms = new ArrayList<>();
        this.backgroundImage = new Image(getClass().getResourceAsStream("/vectory-bg-test-2.jpg"));
    }

    // nacitanie platformy do mapy
    public void loadMap() {
        platforms.add(new Platform(50, 300, 200, 20));
        platforms.add(new Platform(200, 150, 150, 20));
    }

    // vykreslenie mapy
    public void drawMap(GraphicsContext gc) {
        gc.drawImage(backgroundImage, 0, 0, width, height);
        for (Platform platform : platforms) {
            DropShadow ds = new DropShadow();
            ds.setOffsetY(5.0);
            ds.setOffsetX(5.0);
            ds.setColor(Color.GRAY);
            Reflection reflection = new Reflection();
            ds.setInput(reflection);
            gc.setEffect(ds);
            gc.setFill(Color.GREEN);
            gc.fillRect(platform.getX(), platform.getY(), platform.getWidth(), platform.getHeight());  // Vykreslenie platformy
        }
    }

    //metoda a jej konstruktory na nastavenie vysky ktore sa ppouzije pri lambda vyrazoch
    public void setWindowSize(double width, double height) {
        this.width = width;
        this.height = height;
    }
}

