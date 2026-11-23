import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class StartMenu extends JPanel {
    public StartMenu(GameGUI gui) {
        JTextField player1Name = new JTextField(20);
        JTextField player2Name = new JTextField(20);
        JButton startGame = new JButton("Start Game");

        ActionListener startListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String name1 = player1Name.getText();
                String name2 = player2Name.getText();

                gui.startGame(name1, name2);
            }
        };

        startGame.addActionListener(startListener);

        add(player1Name);
        add(player2Name);
        add(startGame);
    }
}
