import javax.swing.*;
import java.awt.*;

public class GameGUI {
    private JFrame frame;
    private GameMaster game;

    public GameGUI() {
        frame = new JFrame("Mythica");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        MainMenuGUI mainMenu = new MainMenuGUI(this);

        mainMenu.setPreferredSize(new Dimension(800, 600));
        frame.setContentPane(mainMenu);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void navigate(String panel) {
        JPanel newPanel;

        switch (panel) {
            case "New Game":
                newPanel = new NewGameGUI(this);
                break;
            case "Play":
                newPanel = new PlayGUI(this, game);
                break;
            default:
                newPanel = new MainMenuGUI(this);
                break;
        }


        newPanel.setPreferredSize(new Dimension(800, 600));
        frame.setContentPane(newPanel);
        frame.pack();
        frame.revalidate();
        frame.repaint();
    }

    public void startGame(String name1, String name2, boolean random, boolean externalDeck) {
        Player player1 = new Player(name1);
        Player player2 = new Player(name2);
        game = new GameMaster(player1, player2, random, externalDeck);

        navigate("Play");
    }
}