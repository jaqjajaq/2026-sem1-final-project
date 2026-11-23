import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PlayGUI extends JPanel {
    public PlayGUI(GameGUI gui, GameMaster game) {
        setLayout(new BorderLayout(0, 15));
        int padding = 15;
        setBorder(new EmptyBorder(padding,padding,padding,padding));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JPanel topbar = new JPanel();
        topbar.setPreferredSize(new Dimension(800, 35));
        topbar.setLayout(new BoxLayout(topbar, BoxLayout.X_AXIS));
        topbar.add(new JLabel("Turns: 1"));
        topbar.add(Box.createHorizontalGlue());
        topbar.add(new JButton("Exit Game"));

        JPanel actions = new JPanel();
        actions.setPreferredSize(new Dimension(800, 130));
        actions.setLayout(new BorderLayout(15, 0));

        JPanel status = new JPanel();
        status.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JPanel buttons = new JPanel();
        buttons.setLayout(new GridLayout(2, 1, 0, 15));
        buttons.setPreferredSize(new Dimension(250, 130));
        buttons.add(new JButton("Attack"));
        buttons.add(new JButton("Swap"));

        actions.add(status, BorderLayout.CENTER);
        actions.add(buttons, BorderLayout.EAST);

        header.add(topbar);
        header.add(actions);

        //topbar.setBackground(Color.PINK);
        //status.setBackground(Color.CYAN);

        JPanel cardsArea = new JPanel(new GridLayout(2, 1, 0, 15));
        JPanel p1Cards = new JPanel();
        JPanel p2Cards = new JPanel();

        //p1Cards.setBackground(Color.ORANGE);
        p1Cards.setBorder(BorderFactory.createTitledBorder(game.getPlayer1().getName()));
        p1Cards.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 5));

        for (Card c: game.getPlayer1().getHand()) {
            p1Cards.add(new CardGUI(c));
        }

        //p2Cards.setBackground(Color.GREEN);
        p2Cards.setBorder(BorderFactory.createTitledBorder(game.getPlayer2().getName()));

        cardsArea.add(p1Cards);
        cardsArea.add(p2Cards);

        add(header, BorderLayout.NORTH);
        add(cardsArea, BorderLayout.CENTER);
    }
}