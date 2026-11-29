import javax.swing.*;
import java.awt.*;

public class CardGUI extends JPanel {
    private Card card;
    private JLabel health;
    private JLabel power;

    public CardGUI(Card c) {
        card = c;

        setPreferredSize(new Dimension(110, 150));
        setLayout(null);
        setOpaque(false);

        JLabel name = new JLabel(card.getName());
        name.setForeground(Color.WHITE);
        health = new JLabel(Integer.toString(card.getHealth()));
        health.setForeground(Color.WHITE);
        power = new JLabel(Integer.toString(card.getPower()));
        power.setForeground(Color.CYAN);

        name.setBounds(8, 6, 102, 16);      // top strip
        health.setBounds(8, 128, 50, 16);   // bottom strip
        power.setBounds(88, 128, 50, 16);

        add(name);
        add(health);
        add(power);

        ImageIcon icon = AssetManager.cardArt(card.getType());
        JLabel art = new JLabel(icon);
        art.setBounds(0, 0, 110, 150);
        add(art);
    }

    public Card getCard() {
        return card;
    }

    public void setHealth(int newHealth) {
        health.setText(Integer.toString(newHealth));
    }
}
