package uno.player;

import uno.card.Card;

public abstract class Player {

    protected String name;
    protected Hand hand = new Hand();

    public abstract void nameHimself(int index);

    public abstract Card takeTurn(Card topCard);

    public void gainCard(Card card) {
        this.hand.addCard(card);
    }

    public void sortHand() {
        this.hand.sortCard();
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }
}
