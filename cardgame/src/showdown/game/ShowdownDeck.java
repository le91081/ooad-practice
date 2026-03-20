package showdown.game;


import common.AbstractDeck;
import showdown.card.Rank;
import showdown.card.ShowdownCard;
import showdown.card.Suit;

public class ShowdownDeck extends AbstractDeck<ShowdownCard> {

    @Override
    public void initializeDeck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new ShowdownCard(suit, rank));
            }
        }
    }
}
