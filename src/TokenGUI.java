import javax.swing.*;
import java.awt.*;

public class TokenGUI extends JLabel {
    private boolean filled = false;

    public TokenGUI() {
        super(AssetManager.TOKEN_EMPTY);
        Dimension size = new Dimension(30, 30);
        setPreferredSize(size);
        setMaximumSize(size);
        setMinimumSize(size);
    }

    public boolean isFilled() {
        return filled;
    }

    public void fill() {
        filled = true;
        setIcon(AssetManager.TOKEN_FILLED);
    }
}