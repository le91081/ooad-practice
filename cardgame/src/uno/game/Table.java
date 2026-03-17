package uno.game;

import uno.card.Card;

import java.util.LinkedList;
import java.util.List;

public class Table {

    private final LinkedList<Card> cards = new LinkedList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public Card getTopCard() {
        return cards.getLast();
    }

    public List<Card> getAllExceptTopCard() {
        return cards.subList(0, cards.size() - 1);
    }


}
