package showdown.card;


import common.AbstractCard;

public class ShowdownCard extends AbstractCard<ShowdownCard> {

    private final Suit suit;
    private final Rank rank;

    public ShowdownCard(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    @Override
    public int compareTo(ShowdownCard o) {
        if (this.rank != o.rank) {
            return this.rank.compareTo(o.rank);
        }
        return this.suit.compareTo(o.suit);
    }


    @Override
    public String toString() {
        return suit.getDisplayName() + " " + rank.getDisplayName();
    }
}
