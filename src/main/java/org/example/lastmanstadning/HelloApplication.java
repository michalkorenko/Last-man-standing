package org.example.lastmanstadning;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import java.util.HashSet;
import java.util.Set;


public class HelloApplication extends Application {

    private Player player;
    private final Set<KeyCode> pressedKeys = new HashSet<>();
    @Override
    public void start(Stage primaryStage) {


        // TVORBA PLATNA
        Canvas canvas = new Canvas();
        GraphicsContext gc = canvas.getGraphicsContext2D();


        // Vytvorenie mapy
        Map map = new Map();
        player = new Player();
        map.loadMap();  // Načítanie platformy do mapy

        // Vykreslenie mapy (platformy)
        map.drawMap(gc);

        // Nastavenie okna
        Group root = new Group();
        root.getChildren().add(canvas);
        Scene scene = new Scene(root);
        canvas.widthProperty().bind(scene.widthProperty());
        canvas.heightProperty().bind(scene.heightProperty());

        // všetko čo sa týka animácií -> pohyb, skok, etc.
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (pressedKeys.contains(KeyCode.LEFT)) {
                    player.moveLeft();
                }
                if (pressedKeys.contains(KeyCode.RIGHT)) {
                    player.moveRight();
                }
                if (pressedKeys.contains(KeyCode.UP)) {
                    player.jump();
                }
                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                map.drawMap(gc);
                player.update(map.getPlatforms());
                player.draw(gc);
            }
        }.start();

        //Detekovanie stlačených klávesov
        scene.setOnKeyPressed(event -> pressedKeys.add(event.getCode()));
        scene.setOnKeyReleased(event -> pressedKeys.remove(event.getCode()));

        primaryStage.setTitle("Moja Hra");
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setFullScreen(true);
    }

    public static void main(String[] args) {
        launch(args);
    }
}