import java.awt.Color;
import java.awt.Rectangle;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.BasicStroke;
import java.util.HashSet;

/**
 * The Cat class represents a drawable cat character that can move, rotate,
 * have a shield, and display a health bar in a 2D game.
 * @author Jaza Shahid
 * Collaborators: Owais Ahmad
 */
public class Cat {
    int x, y;
    int size;
    Color bodyColor;
    public double facingAngle;
    private boolean isSecondPlayer;
    private HealthBar healthBar;
    private int health;
    private boolean hasShield = false;
    final long SHIELD_DURATION = 10000;
    long shieldActivationTime = 0;
    private double leftoverX = 0, leftoverY = 0;  // fractions of a pixel not yet moved
    /**
     * Constructs a Cat object at the specified position with the given color and facing direction.
     * @param x the x-coordinate of the cat
     * @param y the y-coordinate of the cat
     * @param color the body color of the cat
     * @param facesLeft true if the cat is the second player (facing left), false otherwise
     */
    public Cat(int x, int y, Color color, boolean facesLeft) {
        this.x = x;
        this.y = y;
        this.size = 35;
        this.bodyColor = color;
        this.isSecondPlayer = isSecondPlayer;
        this.facingAngle = 0;
        this.health = 100;
        this.healthBar = new HealthBar(health, bodyColor);
        this.hasShield = false;
    }

    /**
     * Checks if the shield is currently active based on activation time.
     * @return true if the shield is active, false otherwise
     */
    public boolean isShieldActive() {
        return hasShield && (System.currentTimeMillis() - shieldActivationTime < SHIELD_DURATION);
    }

    /**
     * Activates the shield and records the activation time.
     * @param duration the duration for which the shield should be active (unused)
     */
    public void activateShield(long duration) {
        this.shieldActivationTime = System.currentTimeMillis();
        this.hasShield = true;
    }

    /**
     * Moves the cat by the given delta values if the movement does not cause a collision with walls.
     * @param dx change in x-coordinate
     * @param dy change in y-coordinate
     * @param walls set of rectangles representing walls
     */
    public void moveIfPossible(int dx, int dy, HashSet<Rectangle> walls) {
        Rectangle moved = new Rectangle(x + dx, y + dy, size, size);
        for (Rectangle wall : walls) {
            if (moved.intersects(wall)) return;
        }
        x += dx;
        y += dy;
    }

    /**
     * Draws the cat, its health bar, and the shield (if active) on the given Graphics context.
     * @param g the Graphics context
     */
    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        AffineTransform old = g2.getTransform();
        int centerX = x + (size + 5) / 2;
        int centerY = y + size / 2;
        g2.translate(centerX, centerY);
        g2.rotate(facingAngle);
        // Draw the cat body and head
        g2.setColor(bodyColor);
        g2.fillOval(-(size + 5) / 2, -size / 2, size + 5, size);
        // Ears
        int earOffsetX = size / 3;
        int earOffsetY = -size / 2;
        Polygon leftEar = new Polygon();
        leftEar.addPoint(-earOffsetX - 4, earOffsetY + 8);
        leftEar.addPoint(-earOffsetX, earOffsetY - 6);
        leftEar.addPoint(-earOffsetX + 10, earOffsetY + 2);
        g2.fillPolygon(leftEar);
        Polygon rightEar = new Polygon();
        rightEar.addPoint(earOffsetX - 10, earOffsetY + 5);
        rightEar.addPoint(earOffsetX, earOffsetY - 5);
        rightEar.addPoint(earOffsetX + 4, earOffsetY + 5);
        g2.fillPolygon(rightEar);
        // Eyes and nose
        g2.setColor(Color.BLACK);
        g2.fillOval(-10, -size / 6, 6, 6);  // Left eye
        g2.fillOval(4, -size / 6, 6, 6);    // Right eye
        g2.setColor(new Color(255, 105, 180)); // Pink for the nose
        Polygon nose = new Polygon();
        nose.addPoint(0, 0);
        nose.addPoint(-3, 5);
        nose.addPoint(3, 5);
        g2.fillPolygon(nose);
        // Smile
        g2.setColor(Color.BLACK);
        g2.drawArc(-8, 4, 8, 6, 180, 180);
        g2.drawArc(0, 4, 8, 6, 180, 180);
        // Whiskers
        int whiskerY = 4;
        for (int i = -1; i <= 1; i++) {
            g2.drawLine(-size / 2, whiskerY + i * 2, -size / 4, whiskerY + i * 2);
            g2.drawLine(size / 4, whiskerY + i * 2, size / 2, whiskerY + i * 2);
        }
        g2.setTransform(old);
        // Health bar (positioning just above the cat)
        healthBar.setPosition(x, y - 20);
        int healthBarWidth = 50;
        int healthBarHeight = 8;
        int healthBarX = x;
        int healthBarY = y - 15;
        healthBar.draw(g, healthBarX, healthBarY, healthBarWidth, healthBarHeight);
        // Draw the shield if it's active
        if (isShieldActive()) {
            Graphics2D g2d = (Graphics2D) g;
            Stroke oldStroke = g2d.getStroke();
            g2d.setStroke(new BasicStroke(5));
            g2d.setColor(Color.BLACK);  // Shield color
            g2d.drawOval(x - 10, y - 10, size + 20, size + 20);

            g2d.setStroke(oldStroke);
        }
    }

    /**
     * Checks if the cat's shield intersects with the given Hairball object.
     * @param hb the Hairball to check collision with
     * @return true if the shield intersects the hairball, false otherwise
     */
    public boolean isShieldHit(Hairball hb) {
        if (isShieldActive()) {
            if (hb.getOwnerColor().equals(bodyColor)) {
                return false;
            } else {
                Rectangle shieldBounds = new Rectangle(x - 10, y - 10, size + 20, size + 20);
                return shieldBounds.intersects(hb.getBounds());
            }
        }
        return false;
    }


    /**
     * Reduces the cat's health by the given damage amount.
     * @param amount the amount of damage
     */
    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) health = 0;
        healthBar.setHealth(health);
    }

    /**
     * Checks if the cat is dead (health is zero or less).
     * @return true if dead, false otherwise
     */
    public boolean isDead() {
        return health <= 0;
    }

    /**
     * Returns the cat's HealthBar object.
     * @return the HealthBar object
     */
    public HealthBar getHealthBar() {
        return healthBar;
    }

    /**
     * Rotates the cat by the given angle delta (radians).
     * @param angleDelta the change in angle in radians
     */
    public void rotate(double angleDelta) {
        facingAngle += angleDelta;
    }

    /**
     * Moves the cat forward by the given speed in the direction it's facing,
     * if no collision with walls occurs.
     * @param speed the speed of movement
     * @param walls set of rectangles representing walls
     */
    public void moveForward(int speed, HashSet<Rectangle> walls) {
        double movementAngle = facingAngle - Math.PI / 2;
        double exactX = speed * Math.cos(movementAngle) + leftoverX;
        double exactY = speed * Math.sin(movementAngle) + leftoverY;
        int dx = (int) Math.round(exactX);
        int dy = (int) Math.round(exactY);
        leftoverX = exactX - dx;
        leftoverY = exactY - dy;
        moveIfPossible(dx, dy, walls);
    }
}