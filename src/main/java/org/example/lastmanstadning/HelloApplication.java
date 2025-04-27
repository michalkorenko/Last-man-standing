package org.example.lastmanstadning;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;



public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) {


        // TVORBA PLATNA
        Canvas canvas = new Canvas(800, 600);  // Rozmery plátna (800x600)
        GraphicsContext gc = canvas.getGraphicsContext2D();
        // Vytvorenie mapy
        Map map = new Map();
        map.loadMap();  // Načítanie platformy do mapy

        // Vykreslenie mapy (platformy)
        map.drawMap(gc);

        // Nastavenie scény a zobrazenie okna
        Group root = new Group();
        root.getChildren().add(canvas);
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Moja Hra");
        primaryStage.setFullScreen(true);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                primaryStage.setFullScreen(false);// Prepnutie na opačný stav fullscreen

            }
        });
        scene.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                primaryStage.setFullScreen(true); // Prepnutie z fullscreenu
            }
        });

        // nastavenie aby sa pozadie menilo, pouzitim lambda vyrazov
        primaryStage.widthProperty().addListener((observable, oldValue, newValue) -> {
            map.setWindowSize(newValue.doubleValue(), primaryStage.getHeight());
            canvas.setWidth(newValue.doubleValue());
            map.drawMap(gc);
        });

        primaryStage.heightProperty().addListener((observable, oldValue, newValue) -> {
            map.setWindowSize(primaryStage.getWidth(), newValue.doubleValue());
            canvas.setHeight(newValue.doubleValue());
            map.drawMap(gc);
        });

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}