import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.border.TitledBorder;
import java.awt.CardLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Component;
import java.awt.Image;



/**
 * StartupPanel represents the main startup screen for the Cat Duels game.
 * It displays the title, introduction to the characters, controls, power-ups,
 * and a button to start the game.
 * @author Owais Ahmad
 * Collaborators: Jaza Shahid
 */

class StartupPanel extends JPanel {

    /**
     * Constructs the StartupPanel with all the UI components for the startup screen.
     *
     * @param cardLayout The CardLayout controlling the panel switching.
     * @param container  The container panel that holds the different screens.
     * @param mazePanel  The MazePanel where the game is played
     */
    public StartupPanel(CardLayout cardLayout, JPanel container, MazePanel mazePanel) {
        setLayout(new BorderLayout());
        Color panelBgColor = new Color(35, 35, 35);

        // Title Label
        JLabel titleLabel = new JLabel("CAT DUELS", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Center panel holds all main content
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);

        // --- Cats Section ---
        JPanel catsPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        catsPanel.setForeground(Color.white);
        catsPanel.setBackground(panelBgColor);
        TitledBorder catsBorder = BorderFactory.createTitledBorder("Meet the Cats!");
        catsBorder.setTitleFont(new Font("Arial", Font.BOLD, 18));
        catsBorder.setTitleColor(Color.WHITE);
        catsPanel.setBorder(catsBorder);
        catsPanel.add(createCatPanel("Bumi", "images/orange_cat.png"));
        catsPanel.add(createCatPanel("Bolin", "images/gray_cat.png"));

        // --- Controls Section ---
        JPanel controlsSection = new JPanel(new GridLayout(1, 2, 40, 0));
        controlsSection.setBackground(panelBgColor);
        TitledBorder controlsBorder = BorderFactory.createTitledBorder("Controls");
        controlsBorder.setTitleFont(new Font("Arial", Font.BOLD, 18));
        controlsBorder.setTitleColor(Color.WHITE);
        controlsSection.setBorder(controlsBorder);
        controlsSection.add(createControlsPanel("images/wasd.jpg", "images/f_key.png"));
        controlsSection.add(createControlsPanel("images/arrows.png", "images/pad0_key.png"));

        // --- Power-Ups Section ---
        JPanel powerUpPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        powerUpPanel.setBackground(panelBgColor);
        TitledBorder powerUpBorder = BorderFactory.createTitledBorder("Power-Ups");
        powerUpBorder.setTitleFont(new Font("Arial", Font.BOLD, 18));
        powerUpBorder.setTitleColor(Color.WHITE);
        powerUpPanel.setBorder(powerUpBorder);
        powerUpPanel.add(createPowerUpPanel("Kibble", "images/health_pu.png", "Restores 20 HP"));
        powerUpPanel.add(createPowerUpPanel("Collar", "images/shield_pu.png", "Temporary invincibility for 10s"));
        powerUpPanel.add(createPowerUpPanel("Water", "images/bad_pu.png", "Reduces 50 HP!"));

        // --- Start Button ---
        JButton startButton = new JButton("MEOW!(play)");
        startButton.setFont(new Font("Arial", Font.BOLD, 30));
        startButton.setForeground(Color.WHITE);
        startButton.setBackground(new Color(35, 35, 35));
        startButton.setOpaque(true);
        startButton.setBorderPainted(false);
        startButton.setFocusPainted(false);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        startButton.addActionListener(e -> {
            cardLayout.show(container, "Game");
            mazePanel.requestFocusInWindow();
            mazePanel.startGameTimer();
        });

        // Add all panels to center panel
        centerPanel.add(catsPanel);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(controlsSection);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(powerUpPanel);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(startButton);

        // Add title and center panel to main panel
        add(titleLabel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Creates a panel showing control keys for movement and shooting.
     *
     * @param moveImagePath  Path to the image representing movement controls.
     * @param shootImagePath Path to the image representing shooting controls.
     * @return A JPanel displaying the controls.
     */
    private JPanel createControlsPanel(String moveImagePath, String shootImagePath) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        // Move label and image
        JLabel controlsLabel = new JLabel("Move");
        controlsLabel.setFont(new Font("Arial", Font.BOLD, 18));
        controlsLabel.setForeground(Color.white);
        controlsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        ImageIcon moveIcon = new ImageIcon(moveImagePath);
        Image moveScaled = moveIcon.getImage().getScaledInstance(80, 40, Image.SCALE_SMOOTH);
        JLabel moveImage = new JLabel(new ImageIcon(moveScaled));
        moveImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Shoot label and image
        JLabel shootLabel = new JLabel("Shoot Hairballs(-10 HP)");
        shootLabel.setForeground(Color.white);
        shootLabel.setFont(new Font("Arial", Font.BOLD, 18));
        shootLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        ImageIcon shootIcon = new ImageIcon(shootImagePath);
        Image shootScaled = shootIcon.getImage().getScaledInstance(50, 40, Image.SCALE_SMOOTH);
        JLabel shootImage = new JLabel(new ImageIcon(shootScaled));
        shootImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components to panel
        panel.add(controlsLabel);
        panel.add(moveImage);
        panel.add(Box.createVerticalStrut(5));
        panel.add(shootLabel);
        panel.add(shootImage);

        return panel;
    }

    /**
     * Creates a panel displaying a cat's image and name.
     *
     * @param label     The cat's name.
     * @param imagePath Path to the image of the cat.
     * @return A JPanel containing the cat's image and name.
     */
    private JPanel createCatPanel(String label, String imagePath) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        ImageIcon icon = new ImageIcon(imagePath);
        Image scaled = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaled));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel(label, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        nameLabel.setForeground(Color.white);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(imageLabel);
        panel.add(nameLabel);
        panel.add(Box.createVerticalStrut(8)); // spacing

        return panel;
    }

    /**
     * Creates a panel displaying a power-up's image, name, and description.
     *
     * @param name      Name of the power-up.
     * @param imagePath Path to the image of the power-up.
     * @param desc      Description of what the power-up does.
     * @return A JPanel containing the power-up's details.
     */
    private JPanel createPowerUpPanel(String name, String imagePath, String desc) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setOpaque(false);

        ImageIcon icon = new ImageIcon(imagePath);
        Image scaled = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaled));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
        nameLabel.setForeground(Color.white);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel descLabel = new JLabel(desc, SwingConstants.CENTER);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        descLabel.setForeground(Color.white);

        panel.add(imageLabel, BorderLayout.NORTH);
        panel.add(nameLabel, BorderLayout.CENTER);
        panel.add(descLabel, BorderLayout.SOUTH);

        return panel;
    }
}