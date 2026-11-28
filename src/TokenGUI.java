import javax.swing.*;
import java.awt.*;

public class TokenGUI extends JPanel {
    private boolean filled = false;

    public TokenGUI() {
        setPreferredSize(new Dimension(40, 40));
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