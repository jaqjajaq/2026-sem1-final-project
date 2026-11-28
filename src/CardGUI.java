import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class CardGUI extends JPanel {
    private Card card;
    private JLabel health;
    private JLabel power;

    public CardGUI(Card c) {
        card = c;

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(110, 150));
        setBorder(new LineBorder(Color.BLACK));

        add(new JLabel(c.getName()), BorderLayout.NORTH);
        JPanel numbers = new JPanel();
        numbers.setLayout(new BorderLayout());
        health = new JLabel(Integer.toString(c.getHealth()));
        power = new JLabel(Integer.toString(c.getPower()));
        numbers.add(health, BorderLayout.CENTER);
        numbers.add(power, BorderLayout.EAST);
        add(numbers, BorderLayout.SOUTH);
    }

    public Card getCard() {
        return card;
    }

    public void setHealth(int newHealth) {
        health.setText(Integer.toString(newHealth));
    }
}
