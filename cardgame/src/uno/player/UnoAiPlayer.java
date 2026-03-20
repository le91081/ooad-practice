package uno.player;

import uno.card.UnoCard;

import java.util.List;

public class UnoAiPlayer extends UnoPlayer {

    @Override
    public UnoCard takeTurn(UnoCard topCard) {
        System.out.println("輪到 " + name + " 的回合...");

        List<UnoCard> playableCards = hand.getPlayableCards(topCard);
        if (playableCards.isEmpty()) {
            return null;
        }

        // 隨機出牌
        int cardIdx = (int) (Math.random() * playableCards.size());
        UnoCard chosenCard = playableCards.get(cardIdx);
        hand.removeCard(chosenCard);
        return chosenCard;
    }
}
