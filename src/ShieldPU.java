import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
/**
 * Represents a shield power-up that gives the Cat temporary protection when collected.
 * The ShieldPU displays as a black collar outline with a silver bell and, when activated,
 * grants the Cat a shield effect.
 * @author Jaza Shahid
 * Collaborators: Owais Ahmad
 */
public class ShieldPU extends PowerUp {

    /**
     * Constructs a ShieldPU (Shield Power-Up) at the specified coordinates.
     * @param x The x-coordinate of the ShieldPU.
     * @param y The y-coordinate of the ShieldPU.
     */
    public ShieldPU(int x, int y) {
        super(x, y);
        this.color = Color.YELLOW;
    }

    /**
     * Applies the shield effect to the specified cat, activating its shield and marking the power-up as collected.
     * @param cat The Cat object that will receive the shield effect.
     */
    @Override
    public void applyEffect(Cat cat) {
        cat.activateShield(System.currentTimeMillis());
        setCollected(true);
        deactivate();
    }

    /**
     * Draws the ShieldPU on the screen if it is active.
     * @param g The Graphics object used for drawing.
     */
    @Override
    public void draw(Graphics g) {
        if (isActive()) {
            Graphics2D g2d = (Graphics2D) g;

            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(5));
            g2d.drawOval(getX(), getY(), width, height);

            g2d.setColor(Color.LIGHT_GRAY);
            int bellDiameter = width / 3;
            int bellX = getX() + width / 2 - bellDiameter / 2;
            int bellY = getY() + height - bellDiameter / 2;
            g2d.fillOval(bellX, bellY, bellDiameter, bellDiameter);
        }
    }
}