package showdown.player;


import showdown.card.Card;

import java.util.List;

public class AiPlayer extends Player {

    @Override
    public void nameHimself(int index) {
        System.out.println("AI 玩家名稱自動命名為 AI player.Player - P" + index);
        name = "AI player.Player - P" + index;
    }

    @Override
    public Card takeTurn(List<Player> allPlayers) {
        System.out.println("輪到 " + name + " 的回合...");

        if (!exchangePrivilege.isUsed() && Math.random() < 0.1) { // 30% 機率使用交換特權
            List<Player> targets = allPlayers.stream().filter(p -> p != this).toList();
            Player targetPlayer = targets.get((int) (Math.random() * targets.size()));
            exchangePrivilege.exchange(this, targetPlayer);
        }

        if (hand.isEmpty()) {
            System.out.println(name + " 沒有牌可出，跳過回合。");
            return null;
        }

        int cardIdx = (int) (Math.random() * hand.size());
        return hand.removeCard(cardIdx);
    }
}
