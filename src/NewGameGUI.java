import javax.swing.*;
import java.awt.event.*;

public class NewGameGUI extends JPanel {
    public NewGameGUI(GameGUI gui) {
        JTextField player1Name = new JTextField(20);
        JTextField player2Name = new JTextField(20);
        JButton startGame = new JButton("Start Game");
        JButton backButton = new JButton("Back");

        JCheckBox random = new JCheckBox("Randomize card dealing");
        JCheckBox externalDeck = new JCheckBox("Load deck from file newCards.txt");

        ActionListener startListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String name1 = player1Name.getText();
                String name2 = player2Name.getText();

                gui.startGame(name1, name2, random.isSelected(), externalDeck.isSelected());
            }
        };

        ActionListener backListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                gui.navigate("Main Menu");
            }
        };

        startGame.addActionListener(startListener);
        backButton.addActionListener(backListener);

        add(player1Name);
        add(player2Name);
        add(startGame);
        add(backButton);
        add(random);
        add(externalDeck);
    }
}
