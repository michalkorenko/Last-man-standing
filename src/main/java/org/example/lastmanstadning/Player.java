package org.example.lastmanstadning;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.Iterator;
import java.util.List;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class Player {

    private boolean dropping = false;
    protected Image spriteSheet;
    public double x;
    public double y;
    private boolean facingRight = true;
    protected double velocityY = 0;
    private boolean isJumping = false;
    private boolean canDoubleJump = false;
    public int jumpCount = 0;
    double width = 75;
    double height = 60;
    private double previousY;
    boolean onPlatform = false;
    final double gravity = 0.2;
    private long lastShotTime = 0;
    private List<Projectile> projectiles = new ArrayList<>();
    private double screenWidth;
    protected double screenHeight;
    protected double velocityX = 0;
    private boolean isAI = false;
    public int lives = 10;

    public Player(double startX, double startY) {
        this.spriteSheet = new Image(getClass().getResourceAsStream("/lms.png"));
        x = startX;
        y = startY;
        previousY = y;
    }

    public Player() {
        this(500, 0);
    }

    public Player(boolean isAI) {
        this();
        this.isAI = isAI;
    }

    public Player(double startX, double startY, boolean isAI){
        this(startX, startY);
        this.isAI = isAI;
    }

    public void draw(GraphicsContext gc) {

        if (spriteSheet != null) {
            if (facingRight) {
                gc.drawImage(spriteSheet, x, y, width, height);
            } else {
                gc.save();
                gc.scale(-1, 1);
                gc.drawImage(spriteSheet, -x - width, y, width, height);
                gc.restore();
            }
        } else { //Pre pripad NENACITANIA obrazkov
            gc.setFill(isAI ? Color.RED : Color.BLUE);
            gc.fillRect(x, y, width, height);
        }

        // Kreslenie projektilov
        for (Projectile p : projectiles) {
            p.draw(gc);
        }
    }

    //Vsetky udaje ktore sa musia aktualizovat
    public void update(List<Platform> platforms) {

        previousY = y;
        velocityY += gravity;
        y += velocityY;
        x += velocityX;


        if (y > screenHeight) {
            resetPosition();
            lives -= 1;
        }

        onPlatform = false;
        for (Platform p : platforms) {
            if (collisionWithPlatform(p, previousY)) {
                y = p.getY() - height;
                velocityY = 0;
                isJumping = false;
                jumpCount = 0;
                canDoubleJump = false;
                onPlatform = true;
                break;
            }
        }

        if (!onPlatform && !isJumping) {
            isJumping = true;
            jumpCount = 1;
        }

        if (!onPlatform) {
            isJumping = true;
            if (jumpCount == 0) {
                jumpCount = 1;
            }
        }

        // Zjemnenie pohybu, trenie
        if (velocityX > 0) {
            velocityX = Math.max(0, velocityX - 0.25);
        } else if (velocityX < 0) {
            velocityX = Math.min(0, velocityX + 0.25);
        }

        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            p.update();

            if (p.isOutOfBounds(screenWidth, screenHeight)) {
                it.remove();
            }
        }
    }

    //Kontrola kolizie s projektilom
    public void checkProjectileCollisions(List<Player> players) {
        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            for (Player otherPlayer : players) {
                if (otherPlayer == this){ //Osetrenie zasiahnutia sameho seba
                    continue;
                }
                //Knockback a odstranovanie projektilov, ktore zasiahli protihraca
                if (p.isCollidingWithPlayer(otherPlayer)) {
                    boolean knockRight = p.getProjectileVelocityX() > 0;
                    otherPlayer.applyKnockback(p.getKnockbackEffect(), knockRight);
                    it.remove();
                    break;
                }
            }
        }
    }

    public void applyKnockback(double force, boolean knockRight) {
        if (!knockRight) {
            velocityX -= force * 1.5;
        } else {
            velocityX += force * 1.5;
        }
    }


    public void resetPosition() {
        x = 100 + (Math.random() * (screenWidth - 200));
        y = 0;
        velocityX = 0;
        velocityY = 0;
    }

    public boolean collisionWithPlatform(Platform p, double previousY) {
        if (dropping){
            return false;
        }
        boolean collisionX = x + width > p.getX() && x < p.getX() + p.getWidth();
        boolean collisionY = y + height >= p.getY() && y + height <= p.getY() + 10;
        boolean wasAbovePlatform = previousY + height <= p.getY();
        boolean movingDownward = velocityY > 0;
        return collisionX && collisionY && wasAbovePlatform && movingDownward;
    }

    public void setScreenSize(double width, double height) {
        this.screenWidth = width;
        this.screenHeight = height;
    }

    public void moveLeft() {
        velocityX = -2.5;
        facingRight = false;
    }

    public void moveRight() {
        velocityX = 2.5;
        facingRight = true;
    }
    public void drop() {
        dropping = true;
    }

    public void stopDrop() {
        dropping = false;
    }

    public void jump() {
        if (!isJumping) {
            velocityY = -7;
            isJumping = true;
            jumpCount = 1;
            canDoubleJump = true;
        }

        else if (canDoubleJump && jumpCount == 1) {
            velocityY = -5;
            jumpCount = 2;
            canDoubleJump = false;
        }
    }

    public void shoot() {
        long currentTime = System.currentTimeMillis();
        long shootCooldown = 250;
        if (currentTime - lastShotTime >= shootCooldown) {
            double bulletX = facingRight ? x + width - 10 : x + 10;
            double bulletY = y + height / 2;
            Projectile bullet = new Projectile(bulletX, bulletY, facingRight, this);
            projectiles.add(bullet);
            lastShotTime = currentTime;
        }
    }

    public boolean isDead() {
        return y > screenHeight;
    }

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

    public int getLives() {
        return lives;
    }

    public boolean isJumping() {
        return isJumping;
    }
}

