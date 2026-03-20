package uno.player;

import common.AbstractPlayer;
import uno.card.UnoCard;

public abstract class UnoPlayer extends AbstractPlayer<UnoCard, UnoHand> {

    @Override
    protected UnoHand createHand() {
        return new UnoHand();
    }

    public abstract UnoCard takeTurn(UnoCard topCard);
}
