import java.awt.Color;
import java.awt.Rectangle;
import java.awt.Graphics;

/**
 * Represents a generic power-up in the game that can be collected by the Cat.
 * This base class handles common properties such as position, size, activity status,
 * expiration time, and basic rendering logic.
 * @author Jaza Shahid
 * Collaborators: Owais Ahmad
 */
public class PowerUp {
    protected int x, y;
    protected int width = 35, height = 35;
    protected boolean collected = false;
    protected Color color;
    protected boolean isActive = true;
    protected long spawnTime;
    protected final long DURATION = 20000;

    /**
     * Constructs a PowerUp at the specified coordinates with default settings.
     * @param x The x-coordinate of the power-up.
     * @param y The y-coordinate of the power-up.
     */
    public PowerUp(int x, int y) {
        this.x = x;
        this.y = y;
        this.isActive = true;
        this.color = Color.GREEN;
        this.spawnTime = System.currentTimeMillis();
        this.collected = false;
    }

    /**
     * Checks if the power-up has expired based on its duration.
     * @return true if the power-up has expired; false otherwise.
     */
    public boolean isExpired() {
        return System.currentTimeMillis() - spawnTime > DURATION;
    }

    /**
     * Checks if the power-up has been collected.
     * @return true if collected; false otherwise.
     */
    public boolean isCollected() {
        return collected;
    }

    /**
     * Marks the power-up as collected and deactivates it.
     * @param collected true to mark as collected.
     */
    public void setCollected(boolean collected) {
        this.collected = collected;
        this.deactivate();
    }

    /**
     * Checks if the power-up is still active (not collected and not expired).
     * @return true if active; false otherwise.
     */
    public boolean isActive() {
        return !collected && !isExpired();
    }

    /**
     * Gets the bounding rectangle of the power-up, used for collision detection.
     * @return A Rectangle representing the bounds of the power-up.
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Deactivates the power-up, preventing it from being rendered or collected.
     */
    public void deactivate() {
        this.isActive = false;
    }

    /**
     * Gets the x-coordinate of the power-up.
     * @return The x-coordinate.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the power-up.
     * @return The y-coordinate.
     */
    public int getY() {
        return y;
    }

    /**
     * Applies the effect of the power-up to the specified cat.
     * Subclasses should override this to implement specific behaviors.
     * @param cat The Cat object to apply the effect to.
     */
    public void applyEffect(Cat cat) {
        // No-op in base class
    }

    /**
     * Draws the power-up on the screen if it is active.
     * Subclasses may override this to customize appearance.
     * @param g The Graphics object used for drawing.
     */
    public void draw(Graphics g) {
        if (isActive()) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
        }
    }
}