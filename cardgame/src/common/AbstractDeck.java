package common;

import java.util.Collections;
import java.util.LinkedList;

public abstract class AbstractDeck<C extends AbstractCard<C>> {

    protected final LinkedList<C> cards = new LinkedList<>();

    public AbstractDeck() {
        initializeDeck();
    }

    protected abstract void initializeDeck();

    public C drawCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.pop();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }
}
