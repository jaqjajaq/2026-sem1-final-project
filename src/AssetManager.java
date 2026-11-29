import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
import java.net.URL;
import java.util.Collections;

public class AssetManager {
    public static final ImageIcon PLAY_BG  = load("play_bg.png");

    public static final ImageIcon CARD_EMPTY   = load("card_empty.png");
    public static final ImageIcon CARD_DRAGON  = load("card_dragon.png");
    public static final ImageIcon CARD_GHOST   = load("card_ghost.png");
    public static final ImageIcon CARD_FAIRY   = load("card_fairy.png");

    public static final ImageIcon TOKEN_EMPTY  = load("token_empty.png");
    public static final ImageIcon TOKEN_FILLED = load("token_filled.png");
    public static final ImageIcon ATTACK       = load("attack.png");
    public static final ImageIcon ATTACK_HOVER = load("attack_hover.png");

    public static ImageIcon cardArt(String type) {
        switch (type) {
            case "Dragon": return load("card_dragon.png");
            case "Ghost":  return load("card_ghost.png");
            case "Human":  return load ("card_human.png");
            default:       return load("card_fairy.png");
        }
    }

    private static ImageIcon load(String name) {
        URL url = AssetManager.class.getResource("/assets/gui/" + name);
        if (url == null) {
            System.out.println("Missing asset: " + name);
            return new ImageIcon();   // empty, so a missing file doesn't crash the game
        }
        return new ImageIcon(url);
    }

    public static Font loadFont(String name, float size) {
        try {
            return Font.createFont(Font.TRUETYPE_FONT,
                    AssetManager.class.getResourceAsStream("/assets/" + name)).deriveFont(size);
        } catch (Exception e) {
            return new Font("Monospaced", Font.PLAIN, (int) size);
        }
    }

    public static void setDefaultFont(Font font) {
        FontUIResource f = new FontUIResource(font);
        for (Object key : Collections.list(UIManager.getDefaults().keys())) {
            if (UIManager.get(key) instanceof FontUIResource) {
                UIManager.put(key, f);
            }
        }
    }
}