package uno.card;

import common.AbstractCard;

public class UnoCard extends AbstractCard<UnoCard> {

    private final Color color;
    private final int number;


    public UnoCard(Color color, int number) {
        this.color = color;
        this.number = number;
    }

    public boolean isPlayableOn(UnoCard topCard) {
        return this.color == topCard.color || this.number == topCard.number;
    }

    @Override
    public int compareTo(UnoCard other) {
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
