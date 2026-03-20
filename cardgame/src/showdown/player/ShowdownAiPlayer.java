package showdown.player;


import showdown.card.ShowdownCard;

import java.util.List;

public class ShowdownAiPlayer extends ShowdownPlayer {

    @Override
    public ShowdownCard takeTurn(List<ShowdownPlayer> allPlayers) {
        System.out.println("輪到 " + name + " 的回合...");

        if (!exchangePrivilege.isUsed() && Math.random() < 0.1) {
            List<ShowdownPlayer> targets = allPlayers.stream().filter(p -> p != this).toList();
            ShowdownPlayer targetPlayer = targets.get((int) (Math.random() * targets.size()));
            exchangePrivilege.exchange(this, targetPlayer);
        }

        if (hand.isEmpty()) {
            System.out.println(name + " 沒有牌可出，跳過回合。");
            return null;
        }

        int cardIdx = (int) (Math.random() * hand.size());
        ShowdownCard card = hand.getCard(cardIdx);
        hand.removeCard(card);
        return card;
    }
}
