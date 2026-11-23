import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class CardGUI extends JPanel {
    private Card card;

    public CardGUI(Card c) {
        card = c;

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(110, 150));
        setBorder(new LineBorder(Color.BLACK));

        add(new JLabel(c.getName()), BorderLayout.NORTH);
        JPanel numbers = new JPanel();
        numbers.setLayout(new BorderLayout());
        numbers.add(new JLabel(Integer.toString(c.getHealth())), BorderLayout.CENTER);
        numbers.add(new JLabel(Integer.toString(c.getPower())), BorderLayout.EAST);
        add(numbers, BorderLayout.SOUTH);
    }

    public void refresh() {

    }
}
