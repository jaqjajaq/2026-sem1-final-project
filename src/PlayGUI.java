import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PlayGUI extends JPanel {
    private GameGUI gui;
    private GameMaster game;

    private JLabel turnsLabel;
    private JTextArea gameLogs;
    private JPanel p1Cards;
    private JPanel p2Cards;
    private JPanel p1Tokens;
    private JPanel p2Tokens;
    private JButton attackButton;
    private JButton swapButton;

    private Timer timer;
    private ArrayList<GameEvent> queue;

    public PlayGUI(GameGUI initialGui, GameMaster initialGame) {
        gui = initialGui;
        game = initialGame;
        queue = new ArrayList<>();

        setLayout(new BorderLayout(0, 15));
        int padding = 15;
        setBorder(new EmptyBorder(padding,padding,padding,padding));

        add(createHeader(), BorderLayout.NORTH);
        add(createCardsArea(), BorderLayout.CENTER);

        for (int i = 0; i < 10; i++) {
            game.dealCard();
        }

        queue.addAll(game.takeEvents());

        timer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                tick();
            }
        });
        timer.start();
    }

    public JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JPanel topbar = new JPanel();
        topbar.setPreferredSize(new Dimension(800, 35));
        topbar.setLayout(new BoxLayout(topbar, BoxLayout.X_AXIS));

        turnsLabel = new JLabel();
        topbar.add(turnsLabel);
        topbar.add(Box.createHorizontalGlue());
        JButton exitButton = new JButton("Exit Game");
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                exitGame();
            }
        });
        topbar.add(exitButton);

        JPanel actions = new JPanel();
        actions.setPreferredSize(new Dimension(800, 130));
        actions.setLayout(new BorderLayout(15, 0));

        gameLogs = new JTextArea();
        gameLogs.setEditable(false);
        gameLogs.setLineWrap(true);
        gameLogs.setWrapStyleWord(true);
        gameLogs.setCaretPosition(gameLogs.getDocument().getLength());

        JScrollPane status = new JScrollPane(gameLogs);
        status.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        actions.add(status, BorderLayout.CENTER);
        actions.add(createButtons(), BorderLayout.EAST);

        setActionsEnabled(false);

        header.add(topbar);
        header.add(actions);

        return header;
    }

    private JPanel createButtons() {
        JPanel buttons = new JPanel();
        buttons.setLayout(new GridLayout(2, 1, 0, 15));
        buttons.setPreferredSize(new Dimension(250, 130));

        attackButton = new JButton("Attack");
        attackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                doAction("attack");
            }
        });
        buttons.add(attackButton);

        swapButton = new JButton("Swap");
        swapButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                doAction("swap");
            }
        });

        buttons.add(swapButton);
        return buttons;
    }

    private JPanel createRow(Player p, JPanel cards, JPanel tokens) {
        JPanel row = new JPanel(new BorderLayout(15, 0));
        int padding = 10;
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(p.getName()),
            BorderFactory.createEmptyBorder(0,padding,0,padding)  // left & right padding
        ));

        row.add(cards, BorderLayout.CENTER);
        row.add(tokens, BorderLayout.EAST);
        return row;
    }

    public JPanel createCardsArea() {
        JPanel cardsArea = new JPanel(new GridLayout(2, 1, 0, 15));

        p1Cards = new JPanel();
        p2Cards = new JPanel();

        p1Cards.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 5));
        p2Cards.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 5));

        p1Tokens = new JPanel();
        p1Tokens.setLayout(new BoxLayout(p1Tokens, BoxLayout.Y_AXIS));

        p2Tokens = new JPanel();
        p2Tokens.setLayout(new BoxLayout(p2Tokens, BoxLayout.Y_AXIS));

        p1Tokens.add(Box.createVerticalGlue());
        p2Tokens.add(Box.createVerticalGlue());
        for (int i = 0; i < 3; i++) {
            if (i > 0) {
                p1Tokens.add(Box.createVerticalStrut(10));
                p2Tokens.add(Box.createVerticalStrut(10));
            }

            p1Tokens.add(new TokenGUI());
            p2Tokens.add(new TokenGUI());
        }
        p1Tokens.add(Box.createVerticalGlue());
        p2Tokens.add(Box.createVerticalGlue());

        cardsArea.add(createRow(game.getPlayer1(), p1Cards, p1Tokens));
        cardsArea.add(createRow(game.getPlayer2(), p2Cards, p2Tokens));

        return cardsArea;
    }

    private void tick() {
        if (queue.isEmpty()) {
            if (game.hasWinner()) {
                timer.stop();
                gui.navigate("End");
            } else {
                setActionsEnabled(true);
            }
            return;
        }
        setActionsEnabled(false);

        GameEvent e = queue.remove(0);
        handle(e);

        if (e.message != null) {
            gameLogs.append(e.message + "\n");
            gameLogs.setCaretPosition(gameLogs.getDocument().getLength());
        }
    }

    // handle an event
    private void handle(GameEvent event) {
        switch (event.type) {
            case "turn":
                turnsLabel.setText("Turns: " + Integer.toString(event.value));
                break;
            case "deal":
                JPanel hand = getPlayerHandJPanel(event.player);
                hand.add(new CardGUI(event.card));
                hand.revalidate();
                hand.repaint();
                break;
            case "damage":
                CardGUI cg = (CardGUI) getCardGUI(event.player, event.card);
                cg.setHealth(event.value);
                break;
            case "attack":
                // Just exists for message to be printed in tick()
                break;
            case "swap":
                JPanel hand2 = getPlayerHandJPanel(event.player);
                CardGUI a = getCardGUI(event.player, event.card);    // old card
                CardGUI b = getCardGUI(event.player, event.card2);   // new card

                int i = hand2.getComponentZOrder(a);
                int j = hand2.getComponentZOrder(b);

                hand2.setComponentZOrder(b, i);   // move b to a's spot
                hand2.setComponentZOrder(a, j);   // move a to b's old spot

                hand2.revalidate();
                hand2.repaint();
                break;
            case "discard":
                CardGUI discarded = getCardGUI(event.player, event.card);
                JPanel hand3 = getPlayerHandJPanel(event.player);
                hand3.remove(discarded);
                hand3.revalidate();
                hand3.repaint();
                break;
            case "draw":
                if (event.card == null) break;
                JPanel hand4 = getPlayerHandJPanel(event.player);
                hand4.add(new CardGUI(event.card));
                hand4.revalidate();
                hand4.repaint();
                break;
            case "token":
                for (Component c : getPlayerTokensPanel(event.player).getComponents()) {
                    if (c instanceof TokenGUI) {
                        TokenGUI t = (TokenGUI) c;
                        if (!t.isFilled()) {
                            t.fill();
                            break;
                        }
                    }
                }
                break;
            case "win":
                timer.stop();
                System.out.println("Placeholder. Win thing");
                break;
        }
    }

    private JPanel getPlayerHandJPanel(Player p) {
        return p == game.getPlayer1() ? p1Cards : p2Cards;
    }

    private JPanel getPlayerTokensPanel(Player p) {
        return p == game.getPlayer1() ? p1Tokens : p2Tokens;
    }

    private CardGUI getCardGUI(Player p, Card c) {
        JPanel hand = getPlayerHandJPanel(p);
        for (Component component : hand.getComponents()) {
            if (component instanceof CardGUI && ((CardGUI) component).getCard() == c) {
                return (CardGUI) component;
            }
        }
        return null;
    }

    private void doAction(String move) {
        String name = game.getActivePlayer().getName();
        if (!gameLogs.getText().endsWith("\n\n")) {
            gameLogs.append("\n");
        }
        gameLogs.append(String.format("%s chose to %s!\n", name, move));
        gameLogs.setCaretPosition(gameLogs.getDocument().getLength());

        game.play(move);
        queue.addAll(game.takeEvents());
    }

    private void setActionsEnabled(boolean enabled) {
        attackButton.setEnabled(enabled);
        swapButton.setEnabled(enabled);
    }

    private void exitGame() {
        timer.stop();
        gui.navigate("Main Menu");
    }

    private void pause(int duration) {
        timer.setInitialDelay(duration);
        timer.restart();
    }
}