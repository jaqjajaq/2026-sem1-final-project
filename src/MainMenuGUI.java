import javax.swing.*;
import java.awt.event.*;

public class MainMenuGUI extends JPanel {
    public MainMenuGUI(GameGUI gui) {
        JButton startGame = new JButton("New Game");

        ActionListener startListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                gui.navigate("New Game");
            }
        };

        startGame.addActionListener(startListener);

        add(startGame);
    }
}
