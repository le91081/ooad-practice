package showdown.card;


public class Card implements Comparable<Card> {

    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    @Override
    public int compareTo(Card o) {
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
