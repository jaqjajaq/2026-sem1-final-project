public class GameEvent {
    public String type;
    public Player player;
    public Card card;
    public Card card2;
    public int value;
    public String message;

    private GameEvent(String t) {
        type = t;
    }

    public static GameEvent deal(Player p, Card c, String m) {
        GameEvent e = new GameEvent("deal");
        e.player = p;
        e.card = c;
        e.message = m;
        return e;
    }

    public static GameEvent turn(int number) {
        GameEvent e = new GameEvent("turn");
        e.value = number;
        return e;
    }

    public static GameEvent attack(String m) {
        GameEvent e = new GameEvent("attack");
        e.message = m;
        return e;
    }

    public static GameEvent damage(Player targetPlayer, Card targetCard, int newHealth, String m) {
        GameEvent e = new GameEvent("damage");
        e.player = targetPlayer;
        e.card = targetCard;
        e.value = newHealth;
        e.message = m;
        return e;
    }

    public static GameEvent swap(Player activePlayer, Card oldFront, Card newFront, String m) {
        GameEvent e = new GameEvent("swap");
        e.player = activePlayer;
        e.card = oldFront;
        e.card2 = newFront;
        e.message = m;
        return e;
    }

    public static GameEvent discard(Player targetPlayer, Card targetCard, String m) {
        GameEvent e = new GameEvent("discard");
        e.player = targetPlayer;
        e.card = targetCard;
        e.message = m;
        return e;
    }

    public static GameEvent draw(Player targetPlayer, Card drawnCard, String m) {
        GameEvent e = new GameEvent("draw");
        e.player = targetPlayer;
        e.card = drawnCard;
        e.message = m;
        return e;
    }


    public static GameEvent token(Player activePlayer, String m) {
        GameEvent e = new GameEvent("token");
        e.player = activePlayer;
        e.message = m;
        return e;
    }

    public static GameEvent win(Player activePlayer, String m) {
        GameEvent e = new GameEvent("win");
        e.player = activePlayer;
        e.message = m;
        return e;
    }
}