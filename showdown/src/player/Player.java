package player;

import card.Card;

import java.util.ArrayList;
import java.util.List;

public abstract class Player {

    protected String name;
    protected int point = 0;
    protected List<Card> hand = new ArrayList<>();
    protected ExchangePrivilege exchangePrivilege = new ExchangePrivilege();

    public abstract void nameHimself(int index);

    public abstract Card takeTurn(List<Player> allPlayers);

    public void gainCard(Card card) {
        hand.add(card);
    }

    public void gainPoint() {
        point++;
    }

    public List<Card> getHand() {
        return this.hand;
    }

    public void setHand(List<Card> hand) {
        this.hand = hand;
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

    // 排序手牌
    public void sortHand() {
        hand.sort(Card::compareTo);
    }


}
