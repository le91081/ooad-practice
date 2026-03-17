package showdown.game;


import showdown.card.Card;
import showdown.player.AiPlayer;
import showdown.player.HumanPlayer;
import showdown.player.Player;

import java.util.*;

public class Game {

    private static final int MAX_PLAYERS = 4;
    private static final int MAX_ROUNDS = 13;
    private static final int MAX_HAND = 13;

    private final List<Player> players = new ArrayList<>();

    public void startGame() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== 遊戲開始 ===");
        // 設定玩家類型
        for (int i = 0; i < MAX_PLAYERS; i++) {
            System.out.print("請輸入 P" + (i + 1) + " 玩家類型 (1: 人類玩家, 2: AI 玩家) : ");
            String input = scanner.nextLine().trim();
            while (!input.equals("1") && !input.equals("2")) {
                System.out.print("輸入無效，請重新輸入 (1: 人類玩家, 2: AI 玩家) : ");
                input = scanner.nextLine().trim();
            }
            if (input.equals("1")) {
                players.add(new HumanPlayer(scanner));
            } else {
                players.add(new AiPlayer());
            }
        }

        // 為每位玩家命名
        for (int i = 0; i < players.size(); i++) {
            players.get(i).nameHimself(i + 1);
        }

        // 洗牌
        Deck deck = new Deck();
        deck.shuffle();

        // 玩家輪流抽排，直到手牌有 13 張牌
        for (int i = 0; i < MAX_HAND; i++) {
            for (Player player : players) {
                Card card = deck.drawCard();
                if (card != null) {
                    player.gainCard(card);
                }
            }
        }

        // 為每位人類玩家的手牌排序
        for (Player player : players) {
            if (player instanceof HumanPlayer) {
                player.sortHand();
            }
        }

        // 13 輪遊戲，每輪玩家輪流執行回合
        for (int i = 0; i < MAX_ROUNDS; i++) {
            System.out.println("\n=== 第 " + (i + 1) + " 回合 ===");
            Map<Player, Card> table = new LinkedHashMap<>();
            // 每位玩家執行回合，並收集他們出的牌
            for (Player player : players) {
                Card card = player.takeTurn(players);
                if (card != null) {
                    table.put(player, card);
                } else {
                    System.out.println(player.getName() + " 沒有牌可出，跳過回合。");
                }
            }

            // 顯示本輪玩家出的牌
            showCards(table);

            // 比較牌的大小
            Player winner = compareCards(table);

            if (winner != null) {
                System.out.println("\n本輪贏家是 " + winner.getName() + "，獲得 1 分！");
                // 宣布本輪贏家
                winner.gainPoint();
            } else {
                System.out.println("\n本輪沒有贏家，沒有人獲得分數。");
            }

            // 交換特權倒數
            for (Player player : players) {
                player.getExchangePrivilege().countdown();
            }
        }

        // 最終比較分數，宣布最終贏家
        checkWinner();
        scanner.close();
    }

    private void showCards(Map<Player, Card> cards) {
        System.out.println("\n本輪玩家出的牌：");
        for (Map.Entry<Player, Card> entry : cards.entrySet()) {
            System.out.println(entry.getKey().getName() + " 出了 " + entry.getValue());
        }

    }

    private Player compareCards(Map<Player, Card> cards) {
        Player winner = null;
        Card maxCard = null;
        for (Map.Entry<Player, Card> entry : cards.entrySet()) {
            if (maxCard == null || entry.getValue().compareTo(maxCard) > 0) {
                maxCard = entry.getValue();
                winner = entry.getKey();
            }
        }
        return winner;
    }

    private void checkWinner() {
        Player winner = players.getFirst();
        System.out.println("\n=== 遊戲結束，最終分數 ===");
        for (Player player : players) {
            if (player.getPoint() > winner.getPoint()) {
                winner = player;
            }
            System.out.println(player.getName() + " 的分數：" + player.getPoint());
        }
        System.out.println("\n最終獲勝者是：" + winner.getName());
    }
}
