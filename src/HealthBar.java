import java.awt.Color;
import java.awt.Graphics;

/**
 * A class that represents a simple green health bar for displaying current health.
 *   * @author Jaza Shahid
 *   * Collaborators: Owais Ahmad
 *   * Teacher Name: Ms. Bailey
 *   * Period: 5
 *   * Due Date: 05/06/2025
 */
public class HealthBar {
    private int health;
    private int maxHealth;
    private int x;
    private int y;
    private final Color barColor;

    /**
     * Constructs a HealthBar with a given starting health and bar color.
     *
     * @param health   The initial and maximum health.
     * @param barColor The color used for the health bar (not currently used, always green).
     */
    public HealthBar(int health, Color barColor) {
        this.health = health;
        this.maxHealth = health;  // maxHealth is the same as the starting health
        this.barColor = barColor; // Store the color (unused in current draw)
    }

    /**
     * Sets the health to a new value, clamped between 0 and maxHealth.
     *
     * @param health The new health value.
     */
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(health, maxHealth));
    }

    /**
     * Returns the current health value.
     *
     * @return The current health.
     */
    public int getHealth() {
        return health;
    }


    /**
     * Increases health by the specified amount of healing.
     *
     * @param amount The amount of health to restore.
     */
    public void heal(int amount) {
        setHealth(health + amount);
    }

    /**
     * Returns the current health value.
     *
     * @return The current health.
     */
    public int getCurrentHealth() {
        return health;
    }

    /**
     * Sets the position where the health bar should be drawn.
     *
     * @param x The x-coordinate of the health bar.
     * @param y The y-coordinate of the health bar.
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Draws the health bar at the specified position and size.
     *
     * @param g      The Graphics object used for drawing.
     * @param x      The x-coordinate where the bar should be drawn.
     * @param y      The y-coordinate where the bar should be drawn.
     * @param width  The total width of the health bar.
     * @param height The total height of the health bar.
     */
    public void draw(Graphics g, int x, int y, int width, int height) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, (int) (width * (health / 100.0)), height);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);
    }
}