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
    private Player opponent;
    private final Set<KeyCode> pressedKeys = new HashSet<>();
    private boolean upPressedLastFrame = false;


    @Override
    public void start(Stage primaryStage) {

        // Tvorba platna
        Canvas canvas = new Canvas();
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Map map = new Map();
        player = new Player();
        opponent = new Player();
        map.loadMap();
        map.drawMap(gc);

        // Nastavenie okna
        Group root = new Group();
        root.getChildren().add(canvas);
        Scene scene = new Scene(root);
        canvas.widthProperty().bind(scene.widthProperty());
        canvas.heightProperty().bind(scene.heightProperty());
        player.setScreenSize(canvas.getWidth(), canvas.getHeight());

        // Animacie -> pohyb, skok, strelba, pad pod platformu etc.
        new AnimationTimer() {
            @Override
            public void handle(long now) {

                if (pressedKeys.contains(KeyCode.LEFT)) {
                    player.moveLeft();
                }
                if (pressedKeys.contains(KeyCode.RIGHT)) {
                    player.moveRight();
                }

                boolean currentlyPressed = pressedKeys.contains(KeyCode.UP);
                if (currentlyPressed && !upPressedLastFrame) {
                    player.jump();
                }

                if (pressedKeys.contains(KeyCode.Z)) {
                    player.shoot();
                }

                if (pressedKeys.contains(KeyCode.DOWN)) {
                    player.drop();
                } else {
                    player.stopDrop();
                }
                upPressedLastFrame = currentlyPressed;

                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                map.drawMap(gc);
                player.update(map.getPlatforms());
                player.draw(gc);
            }
        }.start();

        //Detekcia klavesov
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