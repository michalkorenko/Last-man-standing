package org.example.lastmanstadning;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.Glow;
import javafx.scene.paint.Color;

public class Projectile {
    public double x;
    public double y;
    private final double projectileVelocityX;
    private final double size = 8.0;
    private final double knockbackEffect = 6.0;
    private final Color projectileColor;
    public Player shooter;

    public Projectile(double startX, double startY, boolean facingRight, Player shooter) {
        this.x = startX;
        this.y = startY;
        double speed = 10.0;
        this.projectileVelocityX = facingRight ? speed : -speed;
        this.shooter = shooter;

        double r = Math.random();
        double g = Math.random();
        double b = Math.random();
        this.projectileColor = new Color(r, g, b, 1.0);
    }

    public void update() {
        x += projectileVelocityX;
    }

    public void draw(GraphicsContext gc) {
        gc.save();

        Glow glow = new Glow();
        glow.setLevel(0.5);
        gc.setEffect(glow);

        gc.setFill(projectileColor);
        gc.fillOval(x, y, size, size);

        gc.setFill(Color.BLACK);
        gc.fillOval(x + size/4, y + size/4, size/2, size/2);

        gc.setEffect(null);
        gc.restore();
    }

    public double getProjectileVelocityX() {
        return projectileVelocityX;
    }

    public double getKnockbackEffect() {
        return knockbackEffect;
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
