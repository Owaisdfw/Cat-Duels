import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.CardLayout;
/**
 * The Main class serves as the entry point of the CAT DUELS game.
 * It initializes the main window and manages switching between the startup panel and the game panel.
 * @author Owais Ahmad
 * Collaborators: Jaza Shahid
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("CAT DUELS");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(920, 750);
            frame.setResizable(false);

            CardLayout cardLayout = new CardLayout();
            JPanel container = new JPanel(cardLayout);

            MazePanel mazePanel = new MazePanel();
            StartupPanel startupPanel = new StartupPanel(cardLayout, container, mazePanel);

            container.add(startupPanel, "Startup");
            container.add(mazePanel, "Game");

            frame.setContentPane(container);
            frame.setVisible(true);
        });
    }
}