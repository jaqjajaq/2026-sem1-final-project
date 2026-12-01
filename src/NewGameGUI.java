import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NewGameGUI extends JPanel {
    public NewGameGUI(GameGUI gui) {
        setLayout(new BorderLayout());

        JLabel background = new JLabel(AssetManager.NEW_GAME_BG);
        background.setLayout(new GridBagLayout());   // centers everything inside it

        JTextField player1Name = new JTextField(20);
        JTextField player2Name = new JTextField(20);
        JButton startGame = new JButton("Start Game");
        JButton backButton = new JButton("Back");

        JCheckBox random = new JCheckBox("Randomize card dealing");
        JCheckBox externalDeck = new JCheckBox("Load deck from file newCards.txt");

        startGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String name1 = player1Name.getText();
                String name2 = player2Name.getText();
                gui.startGame(name1, name2, random.isSelected(), externalDeck.isSelected());
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                gui.navigate("Main Menu");
            }
        });

        Color textColor = new Color(0xe8dcc0);

        // Row 1: [ name1 ]  VS  [ name2 ]
        JPanel nameRow = new JPanel();
        nameRow.setOpaque(false);
        JLabel vs = new JLabel("VS");
        vs.setForeground(textColor);
        nameRow.add(player1Name);
        nameRow.add(vs);
        nameRow.add(player2Name);

        // Row 2: checkboxes stacked, left-aligned with each other
        random.setOpaque(false);
        random.setForeground(textColor);
        externalDeck.setOpaque(false);
        externalDeck.setForeground(textColor);

        JPanel options = new JPanel();
        options.setOpaque(false);
        options.setLayout(new BoxLayout(options, BoxLayout.Y_AXIS));
        options.add(random);
        options.add(externalDeck);

        // Row 3: Back and Start side by side
        JPanel buttonRow = new JPanel();
        buttonRow.setOpaque(false);
        buttonRow.add(backButton);
        buttonRow.add(startGame);

        // Stack the three rows in one centered column
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;

        c.gridy = 0;
        background.add(nameRow, c);

        c.gridy = 1;
        c.insets = new Insets(20, 0, 0, 0);   // 20px gap above this row
        background.add(options, c);

        c.gridy = 2;
        background.add(buttonRow, c);

        add(background, BorderLayout.CENTER);
    }
}