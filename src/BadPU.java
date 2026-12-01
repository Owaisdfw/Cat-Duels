import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;

/**
 * Represents a harmful power-up that damages the Cat when collected.
 * The BadPU is visually displayed as a blue water droplet with a white highlight.
 * When activated, it decreases the Cat's health by a specified amount.
 * @author Jaza Shahid
 * Collaborators: Owais Ahmad
 */
public class BadPU extends PowerUp {

    /**
     * Constructs a BadPU (Harmful Power-Up) at the specified coordinates.
     * @param x The x-coordinate of the BadPU.
     * @param y The y-coordinate of the BadPU.
     */
    public BadPU(int x, int y) {
        super(x, y);
        this.color = new Color(0, 150, 255);
    }

    /**
     * Applies the negative effect to the specified cat by dealing damage
     * and marking the power-up as collected.
     * @param cat The Cat object that will take damage.
     */
    @Override
    public void applyEffect(Cat cat) {
        if (!isCollected()) {
            cat.takeDamage(50);
            setCollected(true);
            deactivate();
        }
    }

    /**
     * Draws the BadPU on the screen if it is active.
     * @param g The Graphics object used for drawing.
     */
    @Override
    public void draw(Graphics g) {
        if (isActive()) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(color);

            int centerX = getX() + width / 2;
            int centerY = getY() + height / 2;

            int dropletWidth = width;
            int dropletHeight = height;

            // Main droplet body (Oval)
            g2.fillOval(getX(), getY() + dropletHeight / 4, dropletWidth - 10, dropletHeight - 10);
            // Triangle tip
            Polygon top = new Polygon();
            top.addPoint(centerX - 5, getY());
            top.addPoint(getX(), getY() + dropletHeight / 2);
            top.addPoint(getX() + dropletWidth - 10, getY() + dropletHeight / 2);
            g2.fillPolygon(top);
            // Shiny white highlight (top-left arc)
            g2.setColor(Color.WHITE);
            int highlightWidth = width / 4;
            int highlightHeight = height / 4;
            g2.fillOval(getX() + width / 6, getY() + height / 3, highlightWidth, highlightHeight);
        }
    }
}