import javax.swing.Timer;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.Rectangle;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Queue;
import java.util.LinkedList;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Font;
import java.awt.FontMetrics;

/**
 * MazePanel manages the core gameplay panel for a 2-player cat shooting maze game.
 * Handles movement, shooting, collisions, power-ups, game timing, and rendering.
 * @author Owais Ahmad
 * Collaborators: Jaza Shahid
 */
public class MazePanel extends JPanel {
    private HashSet<Rectangle> walls;
    private Cat cat1, cat2;
    private final int SPEED = 3;
    private final boolean[] keys = new boolean[256];
    private Queue<Hairball> hairballs = new LinkedList<>();
    private long lastShotCat1 = 0;
    private long lastShotCat2 = 0;
    private final int SHOOT_DELAY = 300;  // 500ms (adjustable)
    private final int GAME_LEFT = 30;
    private final int GAME_TOP = 30;
    private final int GAME_WIDTH = 850;
    private final int GAME_HEIGHT = 650;
    private PUManager powerUpManager;
    // Timer variables (put at the top of MazePanel class)
    private boolean timerStarted = false;
    private long gameStartTime;
    private Timer swingTimer;
    private int GAME_DURATION = 60*1000*2;

    /**
     * Constructs the MazePanel and initializes game components, listeners, and timer.
     */
    public MazePanel() {
        walls = new HashSet<>();
        createMap();
        Color customOrange = new Color(255, 179, 102);
        cat1 = new Cat(70, 580, customOrange, false);  // Orange cat starts facing right
        cat2 = new Cat(750, 70, Color.LIGHT_GRAY, true);  // Gray cat starts facing left
        powerUpManager = new PUManager(GAME_LEFT, GAME_TOP, GAME_WIDTH, GAME_HEIGHT, walls);
        swingTimer = new Timer(1000, e -> repaint());
        setFocusable(true);
        setupKeyListeners();
        Timer timer = new Timer(15, e -> {
            updateMovement();
            updateHairballs();
            powerUpManager.updatePowerUps(cat1, cat2);
            repaint();
            // Check if time limit reached
            long elapsedTime = System.currentTimeMillis() - gameStartTime;
            if (elapsedTime >= GAME_DURATION) {
                endGameByTimer();
            }
        });
        timer.start();
        gameStartTime = System.currentTimeMillis();
    }

    /**
     * Sets up keyboard listeners for player movement and shooting controls.
     */
    private void setupKeyListeners() {
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() < keys.length)
                    keys[e.getKeyCode()] = true;
                long cat1Bullets = hairballs.stream().filter(h -> h.getOwnerColor().equals(cat1.bodyColor)).count();
                long cat2Bullets = hairballs.stream().filter(h -> h.getOwnerColor().equals(cat2.bodyColor)).count();

                if (e.getKeyCode() == KeyEvent.VK_F) {  // Cat1 Shoots
                    if (System.currentTimeMillis() - lastShotCat1 >= SHOOT_DELAY && cat1Bullets < 5) {
                        double bulletSpeed = 3.5;
                        double angle = cat1.facingAngle - Math.PI / 2;
                        double dx = bulletSpeed * Math.cos(angle);
                        double dy = bulletSpeed * Math.sin(angle);
                        int centerX = cat1.x + (cat1.size + 5) / 2;
                        int centerY = cat1.y + cat1.size / 2;
                        double spawnDistance = cat1.size *.6;
                        double hairballX = centerX - 5 + spawnDistance * Math.cos(angle);
                        double hairballY = centerY - 5 + spawnDistance * Math.sin(angle);
                        hairballs.add(new Hairball(hairballX, hairballY, dx, dy, cat1.bodyColor));
                        lastShotCat1 = System.currentTimeMillis();
                    }
                }

                if (e.getKeyCode() == KeyEvent.VK_M) {  // Cat2 Shoots
                    if (System.currentTimeMillis() - lastShotCat2 >= SHOOT_DELAY && cat2Bullets < 5) {
                        double bulletSpeed = 3.5;
                        double angle = cat2.facingAngle - Math.PI / 2;
                        double dx = bulletSpeed * Math.cos(angle);
                        double dy = bulletSpeed * Math.sin(angle);
                        int centerX = cat2.x + (cat2.size + 5) / 2;
                        int centerY = cat2.y + cat2.size / 2;
                        double spawnDistance = cat2.size *.6;
                        double hairballX = centerX - 5 + spawnDistance * Math.cos(angle);
                        double hairballY = centerY - 5 + spawnDistance * Math.sin(angle);
                        hairballs.add(new Hairball(hairballX, hairballY, dx, dy, cat2.bodyColor));
                        lastShotCat2 = System.currentTimeMillis();
                    }
                }
            }

            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() < keys.length)
                    keys[e.getKeyCode()] = false;
            }
        });
    }
    /**
     * Updates player movement based on current key presses.
     */
    private void updateMovement() {
        // Cat 1 Controls - WASD
        if (keys[KeyEvent.VK_A]) cat1.rotate(-0.1); // Counterclockwise
        if (keys[KeyEvent.VK_D]) cat1.rotate(0.1);  // Clockwise
        if (keys[KeyEvent.VK_W]) cat1.moveForward(SPEED, walls);
        if (keys[KeyEvent.VK_S]) cat1.moveForward(-SPEED, walls);
        // Cat 2 Controls - Arrow Keys
        if (keys[KeyEvent.VK_LEFT]) cat2.rotate(-0.1);
        if (keys[KeyEvent.VK_RIGHT]) cat2.rotate(0.1);
        if (keys[KeyEvent.VK_UP]) cat2.moveForward(SPEED, walls);
        if (keys[KeyEvent.VK_DOWN]) cat2.moveForward(-SPEED, walls);
    }

    /**
     * Updates hairball positions and handles collisions or expiration.
     */
    private void updateHairballs() {
        Queue<Hairball> updated = new LinkedList<>();
        while (!hairballs.isEmpty()) {
            Hairball hb = hairballs.poll();
            hb.move(walls, cat1);  // For cat1, or
            hb.move(walls, cat2);  // For cat2
            Rectangle bounds = hb.getBounds();
            // Check collision with opponent cat only
            boolean hit = false;
            if (hb.getOwnerColor() != cat1.bodyColor && bounds.intersects(new Rectangle(cat1.x, cat1.y, cat1.size, cat1.size))) {
                cat1.takeDamage(10);
                hit = true;
            } else if (hb.getOwnerColor() != cat2.bodyColor && bounds.intersects(new Rectangle(cat2.x, cat2.y, cat2.size, cat2.size))) {
                cat2.takeDamage(10);
                hit = true;
            }
            if (!hit && System.currentTimeMillis() - hb.spawnTime <= 10000) {
                updated.add(hb);
            }
        }
        hairballs = updated;
        checkGameOver();
    }

    /**
     * Checks if the game has ended due to either cat dying.
     */
    private void checkGameOver() {
        if (cat1.isDead() || cat2.isDead()) {
            String winner;
            if (cat1.isDead() && cat2.isDead()) {
                winner = "It's a tie!";
            } else if (cat1.isDead()) {
                winner = "Bolin Wins!";
            } else {
                winner = "Bumi Wins!";
            }

            JOptionPane.showMessageDialog(this, winner);
            System.exit(0);
        }
    }

    /**
     * Creates the maze map by generating walls with random placement (excluding spawn zones).
     */
    private void createMap() {
        int rows = 15, cols = 20, cellSize = 40;
        walls.clear();
        // Borders
        walls.add(new Rectangle(30, 30, 850, 10));
        walls.add(new Rectangle(30, 30, 10, 650));
        walls.add(new Rectangle(880, 30, 10, 650));
        walls.add(new Rectangle(30, 680, 850, 10));
        //Walls
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                boolean inRedZone = row >= 12 && row <= 14 && col >= 0 && col <= 2;
                boolean inBlueZone = row >= 0 && row <= 2 && col >= 15 && col <= 19;
                if (inRedZone || inBlueZone) continue;

                if (Math.random() < 0.1) {
                    int x = col * cellSize + 50;
                    int y = row * cellSize + 50;
                    int width = Math.random() < 0.5 ? 80 : 20;
                    int height = width == 80 ? 20 : 80;
                    walls.add(new Rectangle(x, y, width, height));
                }
            }
        }
    }
    /**
     * Paints the game panel: walls, cats, and hairballs.
     * @param g Graphics object for rendering
     */
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        // Draw walls
        g.setColor(Color.DARK_GRAY);
        for (Rectangle wall : walls) {
            g.fillRect(wall.x, wall.y, wall.width, wall.height);
        }
        //Draw Cats
        cat1.draw(g);
        cat2.draw(g);
        // Draw hairballs
        g.setColor(new Color(255, 165, 0));
        for (Hairball hairball : hairballs) {
            g.setColor(hairball.getOwnerColor());
            g.fillOval((int) Math.round(hairball.x), (int) Math.round(hairball.y), hairball.width, hairball.height);        }
        // Draw health bars
        cat1.getHealthBar().draw(g, cat1.x, cat1.y - 15, 50, 8);  // Positioning the health bar above cat1
        cat2.getHealthBar().draw(g, cat2.x, cat2.y - 15, 50, 8);  // Positioning the health bar above cat2
        // Draw HP as text above health bars
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Orange HP: " + cat1.getHealthBar().getCurrentHealth(), 40, 25);
        g.drawString("Gray HP: " + cat2.getHealthBar().getCurrentHealth(), 750, 25);
        // Draw power-ups
        powerUpManager.drawPowerUps(g);
        if (timerStarted) {
            long elapsed = System.currentTimeMillis() - gameStartTime;
            long remaining = GAME_DURATION - elapsed;
            if (remaining < 0) remaining = 0;
            long seconds = (remaining / 1000) % 60;
            long minutes = remaining / (60 * 1000);
            String timeText = String.format("%02d:%02d", minutes, seconds);
            g.setFont(new Font("Arial", Font.BOLD, 25));
            g.setColor(Color.BLACK);
            // Draw centered
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(timeText);
            int x = (getWidth() - textWidth) / 2;
            int y = 25; // 40px from top
            g.drawString(timeText, x, y);
            //Auto stop game when timer hits 0
            if (remaining == 0) {
                swingTimer.stop();
                timerStarted = false;
            }
        }

    }

    /**
     * Ends the game when the timer runs out and shows a tie.
     */
    private void endGameByTimer() {
        String winner;
        if (cat1.getHealthBar().getHealth() > cat2.getHealthBar().getHealth()) {
            winner = "Orange Cat Wins (by HP)!";
        } else if (cat2.getHealthBar().getHealth() > cat1.getHealthBar().getHealth()) {
            winner = "Gray Cat Wins (by HP)!";
        } else {
            winner = "Time's up! It's a tie!";
        }

        JOptionPane.showMessageDialog(this, winner);
        System.exit(0);
    }

    /**
     * Starts 2-minute timer
     */
    public void startGameTimer() {
        if (!timerStarted) {
            timerStarted = true;
            gameStartTime = System.currentTimeMillis();
            swingTimer.start();
        }
    }


}