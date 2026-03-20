package uno.game;

import uno.card.UnoCard;

import java.util.LinkedList;
import java.util.List;

public class Table {

    private final LinkedList<UnoCard> cards = new LinkedList<>();

    public void addCard(UnoCard card) {
        cards.add(card);
    }

    public UnoCard getTopCard() {
        return cards.getLast();
    }

    public List<UnoCard> getAllExceptTopCard() {
        return cards.subList(0, cards.size() - 1);
    }


}
