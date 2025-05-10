package org.example.lastmanstadning;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.List;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class Player {

    private boolean dropping = false;
    private final Image spriteSheet;
    private double x;
    private double y;
    private boolean facingRight = true;
    private double velocityY = 0;
    private double velocityX = 0;
    private boolean isJumping = false;
    private boolean canDoubleJump = false;
    private int jumpCount = 0;
    double width = 75;
    double height = 60;
    private double previousY;
    boolean onPlatform = false;
    final double gravity = 0.2;
    private long lastShotTime = 0;
    private final long shootCooldown = 500;
    private List<Projectile> projectiles = new ArrayList<>();
    private double screenWidth;
    private double screenHeight;

    public Player() {
        this.spriteSheet = new Image(getClass().getResourceAsStream("/lms.png"));
        x = 100;
        y = 0;
        previousY = y;
    }

    //Vykreslovanie postavicky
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
        } else {
            gc.setFill(Color.BLUE);
            gc.fillRect(x, y, width, height);
        }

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


        for (Projectile p : projectiles) {
            p.update();
        }
    }


    // Detekcia dotyku s platformou (len zhora)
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
        velocityX = -5;
        facingRight = false;
    }

    public void moveRight() {
        velocityX = 5;
        facingRight = true;
    }
    public void drop() {
        dropping = true;
    }

    public void stopDrop() {
        dropping = false;
    }

    public void jump() {    //Skok z platformy
        if (!isJumping) {
            velocityY = -7;
            isJumping = true;
            jumpCount = 1;
            canDoubleJump = true;
        }

        else if (canDoubleJump && jumpCount == 1) { // "Dvojskok vo vzduchu"
            velocityY = -5;
            jumpCount = 2;
            canDoubleJump = false;
        }
    }

    //Strielanie
    public void shoot() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastShotTime >= shootCooldown) {
            double bulletX = facingRight ? x + width - 10 : x + 10;
            double bulletY = y + height / 2;
            Projectile bullet = new Projectile(bulletX, bulletY, facingRight);
            projectiles.add(bullet);
            lastShotTime = currentTime;
        }
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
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

    public boolean isFacingRight() {
        return facingRight;
    }

    public boolean canDoubleJump() {
        return canDoubleJump;
    }
}

