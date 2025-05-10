package org.example.lastmanstadning;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

//Trieda pre náboj zbrane
public class Projectile {
    private double x;
    private double y;
    private double velocityX;
    private final double speed = 10.0;
    private final double size = 8.0;
    private final double knockbackEffect = 8.0;
    private boolean active = true;

    public Projectile(double startX, double startY, boolean facingRight) {
        this.x = startX;
        this.y = startY;
        this.velocityX = facingRight ? speed : -speed;
    }

    public void update() {
        x += velocityX;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillOval(x, y, size, size);
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getSize() {
        return size;
    }
    public double getKnockbackEffect() {
        return knockbackEffect;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isCollidingWithPlayer(Player player) {
        return x + size > player.getX() &&
                x < player.getX() + player.getWidth() &&
                y + size > player.getY() &&
                y < player.getY() + player.getHeight();
    }

    public boolean isOutOfBounds(double screenWidth, double screenHeight) {
        return x < 0 || x > screenWidth || y < 0 || y > screenHeight;
    }
}
