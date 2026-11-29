import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class PlayGUI extends JPanel {
    private GameGUI gui;
    private GameMaster game;

    private JLabel turnsLabel;
    private JLabel activePlayerLabel;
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

        JLabel bg = new JLabel(AssetManager.PLAY_BG);
        bg.setLayout(new BorderLayout(0, 16));
        bg.setBorder(new EmptyBorder(16, 16, 16, 16));
        bg.add(createHeader(), BorderLayout.NORTH);
        bg.add(createCardsArea(), BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(bg);

        /*
        add(createHeader(), BorderLayout.NORTH);
        add(createCardsArea(), BorderLayout.CENTER);
        */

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

        setupDebugKey();
    }

    public JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JPanel topbar = new JPanel();
        topbar.setOpaque(false);
        topbar.setPreferredSize(new Dimension(768, 36));
        topbar.setLayout(new BoxLayout(topbar, BoxLayout.X_AXIS));

        turnsLabel = new JLabel();
        turnsLabel.setForeground(Color.WHITE);

        activePlayerLabel = new JLabel();
        activePlayerLabel.setForeground(Color.WHITE);

        topbar.add(turnsLabel);
        topbar.add(Box.createHorizontalStrut(32));
        topbar.add(activePlayerLabel);
        topbar.add(Box.createHorizontalGlue());

        JButton exitButton = new JButton("Exit Game");
        Dimension exitSize = new Dimension(96, 28);
        exitButton.setPreferredSize(exitSize);
        exitButton.setMinimumSize(exitSize);
        exitButton.setMaximumSize(exitSize);
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                exitGame();
            }
        });
        topbar.add(exitButton);

        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(768, 128));
        actions.setLayout(new BorderLayout(16, 0));

        gameLogs = new JTextArea();
        gameLogs.setOpaque(false);
        gameLogs.setEditable(false);
        gameLogs.setLineWrap(true);
        gameLogs.setWrapStyleWord(true);
        gameLogs.setCaretPosition(gameLogs.getDocument().getLength());

        gameLogs.setForeground(Color.WHITE);
        gameLogs.setCaretColor(Color.WHITE);
        gameLogs.setSelectionColor(Color.CYAN);
        gameLogs.setSelectedTextColor(Color.BLACK);

        JScrollPane status = new JScrollPane(gameLogs);
        status.setOpaque(false);
        status.getViewport().setOpaque(false);
        status.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        actions.add(status, BorderLayout.CENTER);
        actions.add(createButtons(), BorderLayout.EAST);

        setActionsEnabled(false);

        header.add(topbar);
        header.add(actions);

        return header;
    }

    private JPanel createButtons() {
        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.setLayout(new GridLayout(2, 1, 0, 16));
        buttons.setPreferredSize(new Dimension(250, 128));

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
        JPanel row = new JPanel(new BorderLayout(16, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(4, 14, 8, 14));

        JLabel nameLabel = new JLabel(p.getName());
        nameLabel.setPreferredSize(new Dimension(0, 20));
        nameLabel.setForeground(Color.WHITE);

        row.add(nameLabel, BorderLayout.NORTH);
        row.add(cards, BorderLayout.CENTER);
        row.add(tokens, BorderLayout.EAST);
        return row;
    }

    public JPanel createCardsArea() {
        JPanel cardsArea = new JPanel(new GridLayout(2, 1, 0, 16));
        cardsArea.setOpaque(false);

        p1Cards = new JPanel();
        p2Cards = new JPanel();

        p1Cards.setLayout(new FlowLayout(FlowLayout.CENTER, 24, 0));
        p1Cards.setOpaque(false);
        p2Cards.setLayout(new FlowLayout(FlowLayout.CENTER, 24, 0));
        p2Cards.setOpaque(false);

        p1Tokens = new JPanel();
        p1Tokens.setOpaque(false);
        p1Tokens.setLayout(new BoxLayout(p1Tokens, BoxLayout.Y_AXIS));

        p2Tokens = new JPanel();
        p2Tokens.setOpaque(false);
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
                activePlayerLabel.setText("Current Player: " + (event.value % 2 == 1 ? game.getPlayer1().getName() : game.getPlayer2().getName()));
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

    private void setupDebugKey() {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("F12"), "debugDump");
        getActionMap().put("debugDump", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dumpSizes(PlayGUI.this, 0);
                saveReferenceImage();
            }
        });
    }

    private void dumpSizes(Component c, int depth) {
        if (c instanceof Box.Filler) return;   // skip glue/struts

        // position relative to the whole window, not just the parent
        Rectangle r = SwingUtilities.convertRectangle(c.getParent(), c.getBounds(), this);

        String name = c.getClass().getSimpleName();
        if (c instanceof AbstractButton) name += " \"" + ((AbstractButton) c).getText() + "\"";
        if (c instanceof JLabel)         name += " \"" + ((JLabel) c).getText() + "\"";

        System.out.printf("%s%s  x=%d y=%d  %dx%d%n",
                "  ".repeat(depth), name, r.x, r.y, r.width, r.height);

        if (c instanceof JScrollBar) return;   // don't list the scrollbar's own little parts
        if (c instanceof Container) {
            for (Component child : ((Container) c).getComponents()) {
                dumpSizes(child, depth + 1);
            }
        }
    }

    private void saveReferenceImage() {
        BufferedImage img = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        paint(g);
        g.dispose();
        try {
            ImageIO.write(img, "png", new File("layout_ref.png"));
            System.out.println("Saved layout_ref.png");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}