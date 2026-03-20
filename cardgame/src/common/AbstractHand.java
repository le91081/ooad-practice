package common;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractHand<C extends AbstractCard<C>> {

    protected List<C> cards = new ArrayList<>();

    public void addCard(C card) {
        cards.add(card);
    }

    public void removeCard(C card) {
        cards.remove(card);
    }

    public void sortCard() {
        cards.sort(AbstractCard::compareTo);
    }

    public C getCard(int index) {
        if (index < 0 || index >= cards.size()) {
            throw new IndexOutOfBoundsException("索引超出範圍");
        }
        return cards.get(index);
    }

    public List<C> getCards() {
        return cards;
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public int size() {
        return cards.size();
    }
}
