package uno.card;

public class Card {

    private final Color color;
    private final int number;


    public Card(Color color, int number) {
        this.color = color;
        this.number = number;
    }

    public boolean isPlayableOn(Card topCard) {
        return this.color == topCard.color || this.number == topCard.number;
    }

    public int compareTo(Card other) {
        if (this.color != other.color) {
            return this.color.compareTo(other.color);
        }
        return Integer.compare(this.number, other.number);
    }

    @Override
    public String toString() {
        return color.getDisplayName() + "-" + number;
    }
}
