package uno.game;

import uno.card.Card;
import uno.card.Color;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

public class Deck {

    private final LinkedList<Card> cards = new LinkedList<>();

    public Deck() {
        for (Color col : Color.values()) {
            for (int i = 0; i <= 9; i++) {
                cards.add(new Card(col, i));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card drawCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.pop();
    }

    public void addCardsAndShuffle(Collection<Card> newCards) {
        cards.addAll(newCards);
        shuffle();
    }


}
