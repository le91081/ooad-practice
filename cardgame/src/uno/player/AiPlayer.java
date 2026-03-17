package uno.player;

import uno.card.Card;

import java.util.List;

public class AiPlayer extends Player {

    @Override
    public void nameHimself(int index) {
        System.out.println("AI 玩家名稱自動命名為 AI player.Player - P" + index);
        name = "AI player.Player - P" + index;
    }

    @Override
    public Card takeTurn(Card topCard) {
        System.out.println("輪到 " + name + " 的回合...");

        List<Card> playableCards = hand.getPlayableCards(topCard);
        if (playableCards.isEmpty()) {
            return null;
        }

        // 隨機出牌
        int cardIdx = (int) (Math.random() * playableCards.size());
        Card chosenCard = playableCards.get(cardIdx);
        hand.removeCard(chosenCard);
        return chosenCard;
    }
}
