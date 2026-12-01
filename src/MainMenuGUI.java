import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenuGUI extends JPanel {
    public MainMenuGUI(GameGUI gui) {
        setLayout(new BorderLayout());

        JLabel background = new JLabel(AssetManager.MAIN_BG);
        background.setLayout(new BoxLayout(background, BoxLayout.Y_AXIS));

        JButton startGame = new JButton("New Game");
        startGame.setAlignmentX(Component.CENTER_ALIGNMENT);

        ActionListener startListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                gui.navigate("New Game");
            }
        };
        startGame.addActionListener(startListener);

        background.add(Box.createVerticalGlue());
        background.add(startGame);
        background.add(Box.createVerticalStrut(240));

        add(background, BorderLayout.CENTER);
    }
}