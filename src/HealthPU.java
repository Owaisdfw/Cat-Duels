import java.awt.Color;
import java.awt.Graphics;

/**
 * Represents a health power-up that restores the Cat's health when collected.
 * The HealthPU displays as a royal blue food bowl filled with clustered pieces of kibble.
 * When activated, it heals the Cat by a specified amount.
 * @author Jaza Shahid
 * Collaborators: Owais Ahmad
 */
public class HealthPU extends PowerUp {

    /**
     * Constructs a HealthPU (Health Power-Up) at the specified coordinates.
     * @param x The x-coordinate of the HealthPU.
     * @param y The y-coordinate of the HealthPU.
     */
    public HealthPU(int x, int y) {
        super(x, y);
        this.color = new Color(65, 105, 225);
    }

    /**
     * Applies the health effect to the specified cat by healing it and marking the power-up as collected.
     * @param cat The Cat object that will be healed.
     */
    @Override
    public void applyEffect(Cat cat) {
        cat.getHealthBar().heal(20);
        setCollected(true);
        deactivate();
    }

    /**
     * Draws the HealthPU on the screen if it is active.
     * @param g The Graphics object used for drawing.
     */
    @Override
    public void draw(Graphics g) {
        if (isActive()) {
            // Draw the bowl
            g.setColor(color);
            g.fillOval(getX(), getY(), width, height);
            // Draw the pieces of kibble (dark brown)
            g.setColor(new Color(101, 67, 33));
            int kibbleSize = 8;
            int centerX = getX() + width / 2;
            int centerY = getY() + height / 2;
            // Clustered kibble positions
            g.fillOval(centerX - 5, centerY - 4, kibbleSize, kibbleSize);
            g.fillOval(centerX - 4, centerY - 11, kibbleSize, kibbleSize);
            g.fillOval(centerX, centerY - 4, kibbleSize, kibbleSize);
            g.fillOval(centerX - 1, centerY + 4, kibbleSize, kibbleSize);
            g.fillOval(centerX - 6, centerY + 4, kibbleSize, kibbleSize);
            g.fillOval(centerX - 10, centerY, kibbleSize, kibbleSize);
            g.fillOval(centerX + 4, centerY, kibbleSize, kibbleSize);
            g.fillOval(centerX - 10, centerY - 5, kibbleSize, kibbleSize);
            g.fillOval(centerX + 4, centerY - 5, kibbleSize, kibbleSize);
        }
    }
}