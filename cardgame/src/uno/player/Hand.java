package uno.player;

import uno.card.Card;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public void removeCard(Card card) {
        cards.remove(card);
    }

    public void sortCard() {
        cards.sort(Card::compareTo);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public List<Card> getCards() {
        return cards;
    }

    public List<Card> getPlayableCards(Card topCard) {
        List<Card> playableCards = new ArrayList<>();
        for (Card card : cards) {
            if (card.isPlayableOn(topCard)) {
                playableCards.add(card);
            }
        }
        return playableCards;
    }
}
