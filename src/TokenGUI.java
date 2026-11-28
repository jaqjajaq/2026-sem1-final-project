import javax.swing.*;
import java.awt.*;

public class TokenGUI extends JPanel {
    private boolean filled = false;

    public TokenGUI() {
        Dimension size = new Dimension(30, 30);
        setPreferredSize(size);
        setMaximumSize(size);
        setMinimumSize(size);

        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    public boolean isFilled() {
        return filled;
    }

    public void fill() {
        filled = true;
        setBackground(Color.ORANGE);
    }
}