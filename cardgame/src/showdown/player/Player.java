package showdown.player;

import showdown.card.Card;

import java.util.List;

public abstract class Player {

    protected String name;
    protected int point = 0;
    protected Hand hand = new Hand();
    protected ExchangePrivilege exchangePrivilege = new ExchangePrivilege();

    public abstract void nameHimself(int index);

    public abstract Card takeTurn(List<Player> allPlayers);

    public void gainCard(Card card) {
        hand.addCard(card);
    }

    public void gainPoint() {
        point++;
    }

    public Hand getHand() {
        return this.hand;
    }

    public void setHand(Hand hand) {
        this.hand = hand;
    }

    public void sortHand() {
        this.hand.sortCard();
    }

    public String getName() {
        return name;
    }

    public int getPoint() {
        return point;
    }

    public ExchangePrivilege getExchangePrivilege() {
        return exchangePrivilege;
    }


}
