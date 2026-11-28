public class Player {
    private final String name;
    private boolean hasFullHand;
    private int tokens;
    private Card[] cards = new Card[5];
    private int cardCount = 0;

    public Player(String n) {
        name = n;
        hasFullHand = false;
        tokens = 0;
    }

    public String getName() {
        return name;
    }

    public int getTokens() {
        return tokens;
    }

    public boolean handIsFull() {
        return hasFullHand;
    }

    public Card getActiveCard() {
        return cards[0];
    }

    public Card[] getHand() {
        return cards;
    }

    public void claimToken() {
        tokens++;
    }

    public void drawCard(Card c) {
        cards[cardCount] = c;
        cardCount++;

        if (cardCount == 5)
            hasFullHand = true;
    }

    public void discard() {
        for (int i = 0; i < cardCount - 1; i++) {
            cards[i] = cards[i + 1];
        }
        cards[cardCount - 1] = null;
        cardCount--;

        hasFullHand = false;
    }

    private int findCard() {
        int found = 0;
        for (int i = 1; i < cardCount; i++) {
            Card currentCard = cards[found];
            Card newCard = cards[i];

            int determiningProduct = newCard.getHealth() * newCard.getPower();

            if (determiningProduct > (currentCard.getHealth() * currentCard.getPower()))
                found = i;
        }

        return found;
    }

    public String swap() {
        if (cardCount == 1)
            return String.format("    %s has no other card to swap with. Turn forfeited.", name);

        Card activeCard = getActiveCard();
        int newCardIndex = findCard();
        Card newCard = cards[newCardIndex];

        cards[0] = newCard;
        cards[newCardIndex] = activeCard;

        return String.format("    %s is now active with %d health.", newCard.getName(), newCard.getHealth());
    }

    public String statusReport() {
        String report = name.toUpperCase();

        String longestName = "";
        String longestHealth = "";
        for (int i = 0; i < cardCount; i++) {
            Card c = cards[i];
            if (c != null) {
                if (c.getName().length() > longestName.length()) {
                    longestName = c.getName();
                }

                String healthString = Integer.toString(c.getHealth());
                if (healthString.length() > longestHealth.length()) {
                    longestHealth = healthString;
                }
            }
        }

        for (int i = 0; i < cardCount; i++) {
            Card c = cards[i];
            String name = c.getName();
            String health = Integer.toString(c.getHealth());
            String padName = " ".repeat(longestName.length() - name.length());
            String padHealth = " ".repeat(longestHealth.length() - health.length());
            report += "\n    " + padName + name + " : " + padHealth + health;
        }

        return report;
    }
}