import java.awt.Color;
import java.awt.Rectangle;
import java.util.HashSet;

/**
 * The Hairball class represents a projectile fired by a cat in the game.
 * It tracks the hairball's position, velocity, owner color, and spawn time.
 * The hairball can move, detect collisions with walls and shields, and bounce off obstacles.
 * @author Owais Ahmad
 * Collaborators: Jaza Shahid
 */
public class Hairball {
    public double x;
    public double y;
    public int width = 10;
    public int height = 10;
    public double dx;
    public double dy;
    private Color ownerColor;
    long spawnTime;

    /**
     * Constructs a Hairball with specified position, velocity, and owner color.
     * @param x          initial x-coordinate
     * @param y          initial y-coordinate
     * @param dx         velocity in x-direction
     * @param dy         velocity in y-direction
     * @param ownerColor color of the hairball's owner
     */
    public Hairball(double x, double y, double dx, double dy, Color ownerColor) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
        this.ownerColor = ownerColor;
        this.spawnTime = System.currentTimeMillis();
    }

    /**
     * Moves the hairball by its velocity and checks for collisions with walls or shields.
     * The hairball bounces off walls and the cat's shield if collisions are detected.
     * @param walls set of wall rectangles in the game environment
     * @param cat   the cat object, used to check for shield collisions
     */
    public void move(HashSet<Rectangle> walls, Cat cat) {
        x += dx;
        Rectangle futureX = getBounds();
        futureX.x += dx;
        y += dy;
        Rectangle futureY = getBounds();
        futureY.y += dy;

        if (cat.isShieldHit(this)) {
            dx = -dx;
            dy = -dy;
            x += dx * 2;
            y += dy * 2;
        } else {
            // Check for collisions with walls (horizontal)
            for (Rectangle wall : walls) {
                if (futureX.intersects(wall)) {
                    dx = -dx;
                    x += dx * 2;
                    break;
                }
            }

            for (Rectangle wall : walls) {
                // Check vertical collision
                if (futureY.intersects(wall)) {
                    dy = -dy;
                    y += dy * 2;
                    break;
                }
            }
        }
    }

    /**
     * Returns the bounding rectangle of the hairball at its current position.
     * @return a Rectangle representing the hairball's bounds
     */
    public Rectangle getBounds() {
        return new Rectangle((int) Math.round(x), (int) Math.round(y), width, height);    }

    /**
     * Returns the color of the hairball's owner.
     * @return the owner's color
     */
    public Color getOwnerColor() {
        return ownerColor;
    }

}