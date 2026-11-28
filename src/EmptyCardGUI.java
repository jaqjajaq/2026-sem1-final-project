import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class EmptyCardGUI extends JPanel {
    public EmptyCardGUI() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(110, 150));
        setBorder(BorderFactory.createDashedBorder(Color.BLACK));
    }
}
