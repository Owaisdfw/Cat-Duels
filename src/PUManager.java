import javax.swing.Timer;
import java.awt.Rectangle;
import java.awt.Graphics;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

/**
 * PUManager is responsible for managing power-ups in the game.
 * It handles spawning, updating, drawing, adding, and removing power-ups.
 * @author Jaza Shahid
 * Collaborators: Owais Ahmad
 */
public class PUManager {
    private HashSet<PowerUp> powerUps;
    private Random random;
    private Timer powerUpTimer;
    private final int SPAWN_INTERVAL = 15000;
    private final int leftBound, topBound, widthBound, heightBound;
    private final int buffer = 20;
    private HashSet<Rectangle> walls;
    private final int MAX_ALLOWED_PUs = 2;

    /**
     * Constructs a PUManager object to manage power-ups within specified bounds.
     *
     * @param left   The left boundary of the playable area.
     * @param top    The top boundary of the playable area.
     * @param width  The width of the playable area.
     * @param height The height of the playable area.
     * @param walls  A set of rectangles representing obstacles (walls).
     */
    public PUManager(int left, int top, int width, int height, HashSet<Rectangle> walls) {
        this.leftBound = left;
        this.topBound = top;
        this.widthBound = width;
        this.heightBound = height;
        this.walls = walls;
        powerUps = new HashSet<>();
        random = new Random();
        spawnPowerUp();
        spawnPowerUp();
        // Timer to ensure max 2 power-ups every 15 sec
        powerUpTimer = new Timer(SPAWN_INTERVAL, e -> {
            while (powerUps.size() < MAX_ALLOWED_PUs) {
                spawnPowerUp();
            }
        });
        powerUpTimer.start();
    }

    /**
     * Spawns a new power-up at a random position that does not collide with walls or other power-ups.
     */
    private void spawnPowerUp() {
        int powerUpSize = 20;
        Rectangle newPU;
        int x, y;
        boolean collides;
        int wallBuffer = 20;

        if (powerUps.size() >= MAX_ALLOWED_PUs) return;

        do {
            x = random.nextInt(widthBound - powerUpSize - 2 * buffer) + leftBound + buffer;
            y = random.nextInt(heightBound - powerUpSize - 2 * buffer) + topBound + buffer;
            newPU = new Rectangle(x, y, powerUpSize, powerUpSize);

            collides = false;

            for (Rectangle wall : walls) {
                Rectangle inflatedWall = new Rectangle(
                        wall.x - wallBuffer,
                        wall.y - wallBuffer,
                        wall.width + 2 * wallBuffer,
                        wall.height + 2 * wallBuffer
                );

                if (newPU.intersects(inflatedWall)) {
                    collides = true;
                    break;
                }
            }
            // Check collision with existing power-ups
            if (!collides) {
                for (PowerUp existing : powerUps) {
                    if (newPU.intersects(existing.getBounds())) {
                        collides = true;
                        break;
                    }
                }
            }
        }
        while (collides); // Keep generating until it's in a free spot
        PowerUp powerUp = createRandomPowerUp(x, y);
        addPowerUp(powerUp);
    }

    /**
     * Creates a random type of power-up (Health, Shield, or Bad) at the specified coordinates.
     *
     * @param x The x-coordinate of the power-up.
     * @param y The y-coordinate of the power-up.
     * @return A new PowerUp object (HealthPU, ShieldPU, or BadPU).
     */
    private PowerUp createRandomPowerUp(int x, int y) {
        int randomChoice = random.nextInt(3);

        if (randomChoice == 0) {
            return new HealthPU(x, y);
        } else if (randomChoice == 1) {
            return new ShieldPU(x, y);
        } else {
            return new BadPU(x, y);
        }
    }

    /**
     * Updates the status of power-ups by checking collisions with cats and removing expired or collected power-ups.
     *
     * @param cat1 The first cat in the game.
     * @param cat2 The second cat in the game.
     */
    public void updatePowerUps(Cat cat1, Cat cat2) {
        Iterator<PowerUp> iterator = powerUps.iterator();
        while (iterator.hasNext()) {
            PowerUp powerUp = iterator.next();

            if (powerUp.isExpired() || powerUp.isCollected()) {
                iterator.remove();
            }

            if (powerUp.getBounds().intersects(new Rectangle(cat1.x, cat1.y, cat1.size, cat1.size)) && !powerUp.isCollected()) {
                powerUp.applyEffect(cat1);
                powerUp.setCollected(true);
            } else if (powerUp.getBounds().intersects(new Rectangle(cat2.x, cat2.y, cat2.size, cat2.size)) && !powerUp.isCollected()) {
                powerUp.applyEffect(cat2);
                powerUp.setCollected(true);
            }
        }
    }

    /**
     * Draws all active power-ups onto the game screen.
     *
     * @param g The Graphics object used for rendering.
     */
    public void drawPowerUps(Graphics g) {
        for (PowerUp powerUp : powerUps) {
            powerUp.draw(g);
        }
    }

    /**
     * Adds a power-up to the set of active power-ups.
     *
     * @param powerUp The PowerUp object to add.
     */
    public void addPowerUp(PowerUp powerUp) {
        powerUps.add(powerUp);
    }

}