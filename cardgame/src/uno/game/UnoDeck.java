package uno.game;

import common.AbstractDeck;
import uno.card.Color;
import uno.card.UnoCard;

import java.util.Collection;

public class UnoDeck extends AbstractDeck<UnoCard> {

    @Override
    public void initializeDeck() {
        for (Color col : Color.values()) {
            for (int i = 0; i <= 9; i++) {
                cards.add(new UnoCard(col, i));
            }
        }
    }

    public void addCardsAndShuffle(Collection<UnoCard> newCards) {
        cards.addAll(newCards);
        shuffle();
    }


}
