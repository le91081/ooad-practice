package uno.player;

import common.AbstractHand;
import uno.card.UnoCard;

import java.util.ArrayList;
import java.util.List;

public class UnoHand extends AbstractHand<UnoCard> {

    public List<UnoCard> getPlayableCards(UnoCard topCard) {
        List<UnoCard> playableCards = new ArrayList<>();
        for (UnoCard card : cards) {
            if (card.isPlayableOn(topCard)) {
                playableCards.add(card);
            }
        }
        return playableCards;
    }
}
