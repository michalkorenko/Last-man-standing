package org.example.lastmanstadning;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;
import javafx.animation.*;

import javafx.scene.effect.*;
import javafx.scene.layout.Region;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;


public class HelloApplication extends Application {

    private Player player;
    private final List<Enemy> aiEnemies = new ArrayList<>();
    private final List<Player> allPlayers = new ArrayList<>();
    private final Set<KeyCode> pressedKeys = new HashSet<>();
    private boolean upPressedLastFrame = false;
    private boolean gameOver = false;
    private final int numEnemies = 1;
    private Map map;
    private GraphicsContext gc;
    private Canvas canvas;
    private Stage primaryStage;
    private Scene gameScene;
    private Scene menuScene;
    private Scene gameOverScene;
    private AnimationTimer gameLoop;
    private AudioManager audioManager;
    private AnimationTimer backgroundAnimation;


    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Last Man Standing");
        audioManager = AudioManager.getInstance();

        createMenuScene();
        primaryStage.setScene(menuScene);
        primaryStage.setFullScreen(true);
        primaryStage.show();
        audioManager.playMenuMusic();
    }

    public void createMenuScene() {
        //Pozadie + animacia
        StackPane menuRoot = new StackPane();
        Canvas backgroundCanvas = new Canvas(1920, 1080);
        GraphicsContext bgGc = backgroundCanvas.getGraphicsContext2D();

        backgroundAnimation = new AnimationTimer() {
            private double time = 0;
            private final int numStars = 100;
            private final double[] starX = new double[numStars];
            private final double[] starY = new double[numStars];
            private final double[] starSize = new double[numStars];
            private final double[] starSpeed = new double[numStars];

            {
                for (int i = 0; i < numStars; i++) {
                    starX[i] = Math.random() * backgroundCanvas.getWidth();
                    starY[i] = Math.random() * backgroundCanvas.getHeight();
                    starSize[i] = Math.random() * 3 + 1;
                    starSpeed[i] = Math.random() * 2 + 0.5;
                }
            }

            @Override
            public void handle(long now) {

                time += 0.016;
                bgGc.setFill(Color.rgb(10, 18, 41));
                bgGc.fillRect(0, 0, backgroundCanvas.getWidth(), backgroundCanvas.getHeight());

                //Efekt na pozadi
                for (int i = 0; i < 5; i++) {
                    double x = backgroundCanvas.getWidth() * 0.5 + Math.sin(time * 0.1 + i) * 200;
                    double y = backgroundCanvas.getHeight() * 0.5 + Math.cos(time * 0.1 + i) * 100;

                    RadialGradient gradient = new RadialGradient(
                            0, 0, x, y, 300, false, CycleMethod.NO_CYCLE,
                            new Stop(0, Color.rgb(100, 50, 150, 0.1)),
                            new Stop(1, Color.rgb(10, 20, 40, 0))
                    );

                    bgGc.setFill(gradient);
                    bgGc.fillOval(x - 400, y - 400, 800, 800);
                }

                // Hviezdy na pozadi
                for (int i = 0; i < numStars; i++) {
                    starX[i] -= starSpeed[i];
                    if (starX[i] < 0) {
                        starX[i] = backgroundCanvas.getWidth();
                        starY[i] = Math.random() * backgroundCanvas.getHeight();
                    }

                    double pulse = 0.75 + Math.sin(time * 3 + i) * 0.25;
                    double size = starSize[i] * pulse;

                    bgGc.setFill(Color.WHITE);
                    bgGc.fillOval(starX[i], starY[i], size, size);
                }
            }
        };


        backgroundAnimation.start();

        VBox contentBox = new VBox(30);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setMaxWidth(600);
        contentBox.setPadding(new Insets(50));



        // Menu
        Label titleLabel = new Label("LAST MAN STANDING");
        titleLabel.setFont(Font.font("Impact", FontWeight.BOLD, 60));
        titleLabel.setWrapText(true);
        titleLabel.setMaxWidth(500);
        titleLabel.setTextAlignment(TextAlignment.CENTER);
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setEffect(new DropShadow(30, Color.BLUE));

        Reflection reflection = new Reflection();
        reflection.setFraction(0.4);

        DropShadow dropShadow = new DropShadow(30, Color.BLUE);
        reflection.setInput(dropShadow);
        titleLabel.setEffect(reflection);

        String buttonStyle = "-fx-background-color: linear-gradient(#3a3a3a, #121212); " +
                "-fx-background-radius: 30; " +
                "-fx-background-insets: 0,1,2,3,0; " +
                "-fx-text-fill: #d0d0d0; " +
                "-fx-font-family: 'Impact'; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 24px; " +
                "-fx-padding: 15 30 15 30; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 5, 0.0, 0, 1);";

        String buttonHoverStyle = "-fx-background-color: linear-gradient(#5a5aa0, #3232a0); " +
                "-fx-text-fill: white; " +
                "-fx-font-family: 'Impact'; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 24px; " +
                "-fx-padding: 15 30 15 30; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(100,100,255,0.8), 15, 0.0, 0, 1);";

        // Tlacidlo "Start Game" + efekty
        Button startButton = new Button("START GAME");
        startButton.setStyle(buttonStyle);
        startButton.setPrefSize(300, 60);

        startButton.setOnMouseEntered(e -> {
            startButton.setStyle(buttonHoverStyle);
            ScaleTransition st = new ScaleTransition(Duration.millis(150), startButton);
            st.setToX(1.1);
            st.setToY(1.1);
            st.play();
        });

        startButton.setOnMouseExited(e -> {
            startButton.setStyle(buttonStyle);
            ScaleTransition st = new ScaleTransition(Duration.millis(150), startButton);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        startButton.setOnAction(e -> {
            if (backgroundAnimation != null) {
                backgroundAnimation.stop();
                backgroundAnimation = null;
            }

            initGame();
            primaryStage.setScene(gameScene);
            primaryStage.setFullScreen(true);
            gameLoop.start();
            audioManager.playGameMusic();
        });

        // Tlacidlo "exit"
        Button exitButton = new Button("EXIT");
        exitButton.setStyle(buttonStyle);
        exitButton.setPrefSize(300, 60);
        exitButton.setOnMouseEntered(e -> {
            exitButton.setStyle(buttonHoverStyle);
            ScaleTransition st = new ScaleTransition(Duration.millis(150), exitButton);
            st.setToX(1.1);
            st.setToY(1.1);
            st.play();
        });

        exitButton.setOnMouseExited(e -> {
            exitButton.setStyle(buttonStyle);
            ScaleTransition st = new ScaleTransition(Duration.millis(150), exitButton);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        exitButton.setOnAction(e -> {
            // Vyblednutie pri stlaceni tlacidla "Exit"
            FadeTransition ft = new FadeTransition(Duration.millis(1000), menuRoot);
            ft.setFromValue(1.0);
            ft.setToValue(0.0);
            ft.setOnFinished(event -> primaryStage.close());
            ft.play();
        });

        contentBox.getChildren().addAll(
                titleLabel,
                new Region() {{ setMinHeight(20); }},
                startButton,
                exitButton
        );

        Rectangle panel = new Rectangle(600, 700);
        panel.setFill(Color.rgb(0, 0, 0, 0.7));
        panel.setArcWidth(30);
        panel.setArcHeight(30);
        panel.setEffect(new DropShadow(20, Color.BLACK));

        Label versionLabel = new Label("v1.0");
        versionLabel.setTextFill(Color.GRAY);
        StackPane.setAlignment(versionLabel, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(versionLabel, new Insets(0, 20, 10, 0));

        menuRoot.getChildren().addAll(backgroundCanvas, panel, contentBox, versionLabel);

        menuScene = new Scene(menuRoot, 1600, 900);

        // Handler v Menu
        menuScene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            }
            if (e.getCode() == KeyCode.ESCAPE && primaryStage.isFullScreen()) {
                primaryStage.setFullScreen(false);
            }
        });
    }

    // Okno na konci hry
    private void createGameOverScene(boolean playerWon) {
        StackPane gameOverRoot = new StackPane();
        gameOverRoot.setStyle("-fx-background-color: rgb(10,18,41);");

        Rectangle panel = new Rectangle(500, 400);
        panel.setFill(Color.rgb(20, 20, 60, 0.8));
        panel.setArcWidth(30);
        panel.setArcHeight(30);
        panel.setEffect(new DropShadow(20, Color.BLACK));

        VBox contentBox = new VBox(30);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setMaxWidth(400);
        contentBox.setPadding(new Insets(40));

        //Sprava na konci hry
        Label gameOverLabel = new Label(playerWon ? "YOU WIN!" : "YOU LOST");
        gameOverLabel.setFont(Font.font("Impact", FontWeight.BOLD, 48));
        gameOverLabel.setTextFill(Color.WHITE);
        gameOverLabel.setEffect(new DropShadow(10, Color.BLUE));

        String buttonStyle = "-fx-background-color: linear-gradient(#3a3a3a, #121212); " +
                "-fx-background-radius: 30; " +
                "-fx-background-insets: 0,1,2,3,0; " +
                "-fx-text-fill: #d0d0d0; " +
                "-fx-font-family: 'Impact'; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 24px; " +
                "-fx-padding: 15 30 15 30; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 5, 0.0, 0, 1);";

        String buttonHoverStyle = "-fx-background-color: linear-gradient(#5a5aa0, #3232a0); " +
                "-fx-text-fill: white; " +
                "-fx-font-family: 'Impact'; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 24px; " +
                "-fx-padding: 15 30 15 30; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(100,100,255,0.8), 15, 0.0, 0, 1);";

        Button menuButton = new Button("MAIN MENU");
        menuButton.setStyle(buttonStyle);
        menuButton.setPrefSize(240, 60);

        menuButton.setOnMouseEntered(e -> {
            menuButton.setStyle(buttonHoverStyle);
            ScaleTransition st = new ScaleTransition(Duration.millis(150), menuButton);
            st.setToX(1.1);
            st.setToY(1.1);
            st.play();
        });

        menuButton.setOnMouseExited(e -> {
            menuButton.setStyle(buttonStyle);
            ScaleTransition st = new ScaleTransition(Duration.millis(150), menuButton);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        menuButton.setOnAction(e -> {
            primaryStage.setScene(menuScene);
            primaryStage.setFullScreen(true);
        });

        contentBox.getChildren().addAll(gameOverLabel, menuButton);
        gameOverRoot.setOpacity(0.0);

        gameOverRoot.getChildren().addAll(panel, contentBox);
        gameOverScene = new Scene(gameOverRoot, 800, 600);

        gameOverScene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            }
            if (e.getCode() == KeyCode.ESCAPE && primaryStage.isFullScreen()) {
                primaryStage.setFullScreen(false);
            }
        });
    }

    public void initGame() {
        gameOver = false;

        double screenWidth = primaryStage.getWidth();
        double screenHeight = primaryStage.getHeight();

        canvas = new Canvas();
        canvas.setWidth(screenWidth);
        canvas.setHeight(screenHeight);
        gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, screenWidth, screenHeight);

        map = new Map();
        map.loadMap();

        allPlayers.clear();
        aiEnemies.clear();

        double playerStartX = 500;
        double playerStartY = 0;

        player = new Player(playerStartX, playerStartY);
        player.setScreenSize(screenWidth, screenHeight);
        allPlayers.add(player);

        //Vykreslenie hracov
        for (int i = 0; i < numEnemies; i++) {
            double enemyStartX = 500;
            double enemyStartY = 0;

            Enemy ai = new Enemy(enemyStartX, enemyStartY, player);
            ai.setScreenSize(screenWidth, screenHeight);
            aiEnemies.add(ai);
            allPlayers.add(ai);
        }

        Group root = new Group();
        root.getChildren().add(canvas);
        gameScene = new Scene(root);

        canvas.widthProperty().bind(primaryStage.widthProperty());
        canvas.heightProperty().bind(primaryStage.heightProperty());

        gameScene.setOnKeyPressed(event -> {
            pressedKeys.add(event.getCode());

            if (event.getCode() == KeyCode.SPACE) {
                primaryStage.setFullScreen(!primaryStage.isFullScreen());
            }

            if (event.getCode() == KeyCode.ESCAPE) {
                if (primaryStage.isFullScreen()) {
                    primaryStage.setFullScreen(false);
                }
            }
        });

        gameScene.setOnKeyReleased(event -> pressedKeys.remove(event.getCode()));

        if (gameLoop != null) {
            gameLoop.stop();
        }

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateGame();
                renderGame();
            }
        };
    }

    public void updateGame() {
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

        List<Player> playersToRemove = new ArrayList<>();
        for (Player p : allPlayers) {
            p.update(map.getPlatforms());
            p.setScreenSize(canvas.getWidth(), canvas.getHeight());

            if (p.isDead()) {
                playersToRemove.add(p);
            }

            p.checkProjectileCollisions(allPlayers);
        }

        for (Enemy enemy : aiEnemies) {
            enemy.updateAI(map.getPlatforms(), allPlayers);
        }

        allPlayers.removeAll(playersToRemove);
        aiEnemies.removeAll(playersToRemove);

        if (player.isDead()) {
            endGame(false);
        } else if (aiEnemies.isEmpty()) {
            endGame(true);
        }
    }

    private void renderGame() {
        if (gameOver) {
            return;
        }

        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        map.drawMap(gc);

        gc.setFill(Color.WHITE);
        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFont(new Font("Arial", 20));
        gc.fillText("Lives left: " + player.getLives(), 20, 30);

        if (!aiEnemies.isEmpty()) {
            gc.setFill(Color.WHITE);
            gc.setTextAlign(TextAlignment.RIGHT);
            gc.setFont(new Font("Arial", 20));
            gc.fillText("Enemy lives left: " + aiEnemies.get(0).getLives(), canvas.getWidth() - 20, 30);
        }

        for (Player p : allPlayers) {
            p.draw(gc);
        }

        if (player.getLives() <= 0) {
            endGame(false);
        } else if (aiEnemies.isEmpty() || (aiEnemies.size() > 0 && aiEnemies.get(0).getLives() <= 0)) {
            endGame(true);
        }
    }

    private void endGame(boolean playerWon) {
        if (gameOver) return;

        gameOver = true;
        gameLoop.stop();

        createGameOverScene(playerWon);

        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), canvas);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            primaryStage.setScene(gameOverScene);
            primaryStage.setFullScreen(true);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(300), gameOverScene.getRoot());
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();

            audioManager.playMenuMusic();
        });
        fadeOut.play();
    }

    @Override
    public void stop() {
        audioManager.stopAllMusic();
    }

    public static void main(String[] args) {
        launch(args);
    }
}