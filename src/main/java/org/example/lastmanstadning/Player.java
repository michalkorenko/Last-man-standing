package org.example.lastmanstadning;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.List;

public class Player {
    private Image spriteSheet;
    private double x;
    private double y;
    private boolean facingRight = true;
    private double velocityY = 0;
    private double gravitacia = 0.5;
    private boolean isJumping = false;
    double width = 100;
    double height = 120;

    public Player() {
        this.spriteSheet = new Image(getClass().getResourceAsStream("/lol.png"));
        x = 100;
        y = 100;
    }

    //zrkadlový obraz pri otočení
    public void draw(GraphicsContext gc) {
        if (facingRight) {
            gc.drawImage(spriteSheet, x, y, width, height);
        } else {
            gc.save();
            gc.scale(-1, 1);
            gc.drawImage(spriteSheet, -x - width, y, width, height);
            gc.restore();
        }
    }

    //vplyv gravitácie na rýchlost po ypsilonovej súradnici
    public void update(List<Platform> platforms) {
        velocityY += gravitacia;
        y += velocityY;

        for (Platform p : platforms) {
            if (this.collisionWithPlatform(p)){
                y = p.getY() - height;
                velocityY = 0;
                isJumping = false;
                break;
            }
        }
    }

    // kolízia s platformou a buffer
    public boolean collisionWithPlatform(Platform p) {
        return x + width > p.getX() &&
                x < p.getX() + p.getWidth() &&
                y + height >= p.getY() &&
                y + height <= p.getY() + 10;
    }

    public void moveLeft() {
        x -= 10;
        facingRight = false;
    }

    public void moveRight() {
        x += 10;
        facingRight = true;
    }

    //skákanie
    public void jump() {
        if (!isJumping) {
            velocityY = -10;
            isJumping = true;
        }
    }
}

