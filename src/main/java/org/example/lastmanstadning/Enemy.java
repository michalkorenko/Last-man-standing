package org.example.lastmanstadning;

import javafx.scene.image.Image;


import java.util.List;
import java.util.Random;

public class Enemy extends Player {
    private final Random random = new Random();
    private long lastDecisionTime = 0;
    private long decisionInterval = 1000;
    public int aiLives = 11;
    private Player target;
    private final Image enemyImage = new Image(getClass().getResourceAsStream("/enemy.png"));
    private boolean knockbackActive = false;
    private int knockbackDuration = 0;
    private long lastShootTime = 0;
    private long shootCooldown = 250;

    public Enemy(double startX, double startY, Player target) {
        super(true);
        this.spriteSheet = new Image(getClass().getResourceAsStream("/enemy.png"));
        this.setPosition(startX, startY);
        this.target = target;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }


    public void updateAI(List<Platform> platforms, List<Player> players) {
        if (knockbackActive) {
            x += velocityX;
            y += velocityY;

            knockbackDuration--;
            if (knockbackDuration <= 0) {
                knockbackActive = false;
                velocityX = 0;
                velocityY = 0;
            }
        } else {
            moveBasedOnPlayerPosition(platforms);

            if (shouldShoot()) {
                shoot();
            }

            x += velocityX;
            super.update(platforms);
        }


        if (y > screenHeight) {
            resetPosition();
            lives -= 1;
        }
    }

    private void moveBasedOnPlayerPosition(List<Platform> platforms) {

        if (System.currentTimeMillis() - lastDecisionTime > decisionInterval) {
            lastDecisionTime = System.currentTimeMillis();

            if (random.nextBoolean()) {
                if (random.nextBoolean()) {
                    moveRight();
                } else {
                    moveLeft();
                }
            }
        }

        // Pohyb po osi Y
        if (target != null) {
            double yDifference = target.getY() - this.y;

            if (yDifference < -100 && onPlatform) {
                jump();
            }

            if (yDifference > 50) {
                boolean playerOnPlatform = false;
                if (target.onPlatform){
                    playerOnPlatform = true;
                }
                if (onPlatform && playerOnPlatform) {
                    drop();
                }
            } else {
                stopDrop();
            }

            if (yDifference < -50 && !isJumping()) {
                jump();
            }
        }
    }

    // Strelba
    private boolean shouldShoot() {
        if (target == null) return false;

        long currentTime = System.currentTimeMillis();
        if (currentTime - lastShootTime < shootCooldown) {
            return false;
        }

        // Zabezpecene otocenie k hracovi
        double yDifference = Math.abs(target.getY() - this.y);
        if (yDifference < 100) {
            if (target.getX() > this.x) {
                moveRight();
            } else {
                moveLeft();
            }
            lastShootTime = currentTime;
            return true;
        }

        return false;
    }
    @Override
    public void shoot() {
        super.shoot();
    }

}
