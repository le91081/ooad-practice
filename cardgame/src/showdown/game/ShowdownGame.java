package showdown.game;

import common.CardGame;
import showdown.card.ShowdownCard;
import showdown.player.ShowdownAiPlayer;
import showdown.player.ShowdownHand;
import showdown.player.ShowdownHumanPlayer;
import showdown.player.ShowdownPlayer;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ShowdownGame extends CardGame<ShowdownCard, ShowdownHand, ShowdownPlayer, ShowdownDeck> {

    private static final int MAX_PLAYERS = 4;
    private static final int MAX_ROUNDS = 13;
    private static final int MAX_HAND = 13;

    @Override
    protected void announceStart() {
        System.out.println("\n=== Showdown 遊戲開始 ===");
    }

    @Override
    protected ShowdownDeck createDeck() {
        return new ShowdownDeck();
    }

    @Override
    protected int getMaxPlayers() {
        return MAX_PLAYERS;
    }

    @Override
    protected int getMaxHandsCount() {
        return MAX_HAND;
    }

    @Override
    protected ShowdownHumanPlayer createHumanPlayer(Scanner scanner) {
        return new ShowdownHumanPlayer(scanner);
    }

    @Override
    protected ShowdownAiPlayer createAiPlayer() {
        return new ShowdownAiPlayer();
    }

    @Override
    protected void playGame() {

        // 13 輪遊戲，每輪玩家輪流執行回合
        for (int i = 0; i < MAX_ROUNDS; i++) {
            System.out.println("\n=== 第 " + (i + 1) + " 回合 ===");
            Map<ShowdownPlayer, ShowdownCard> table = new LinkedHashMap<>();
            // 每位玩家執行回合，並收集他們出的牌
            for (ShowdownPlayer player : players) {
                ShowdownCard card = player.takeTurn(players);
                if (card != null) {
                    table.put(player, card);
                } else {
                    System.out.println(player.getName() + " 沒有牌可出，跳過回合。");
                }
            }

            // 顯示本輪玩家出的牌
            showCards(table);

            // 比較牌的大小
            ShowdownPlayer winner = compareCards(table);

            if (winner != null) {
                System.out.println("\n本輪贏家是 " + winner.getName() + "，獲得 1 分！");
                winner.gainPoint();
            } else {
                System.out.println("\n本輪沒有贏家，沒有人獲得分數。");
            }

            // 交換特權倒數
            for (ShowdownPlayer player : players) {
                player.getExchangePrivilege().countdown();
            }
        }

        // 最終比較分數，宣布最終贏家
        announceWinner();
    }

    @Override
    protected void announceWinner() {
        ShowdownPlayer winner = players.getFirst();
        System.out.println("\n=== 遊戲結束，最終分數 ===");
        for (ShowdownPlayer player : players) {
            if (player.getPoint() > winner.getPoint()) {
                winner = player;
            }
            System.out.println(player.getName() + " 的分數：" + player.getPoint());
        }
        System.out.println("\n最終獲勝者是：" + winner.getName());
    }

    private void showCards(Map<ShowdownPlayer, ShowdownCard> cards) {
        System.out.println("\n本輪玩家出的牌：");
        for (Map.Entry<ShowdownPlayer, ShowdownCard> entry : cards.entrySet()) {
            System.out.println(entry.getKey().getName() + " 出了 " + entry.getValue());
        }
    }

    private ShowdownPlayer compareCards(Map<ShowdownPlayer, ShowdownCard> cards) {
        ShowdownPlayer winner = null;
        ShowdownCard maxCard = null;
        for (Map.Entry<ShowdownPlayer, ShowdownCard> entry : cards.entrySet()) {
            if (maxCard == null || entry.getValue().compareTo(maxCard) > 0) {
                maxCard = entry.getValue();
                winner = entry.getKey();
            }
        }
        return winner;
    }


}
