package uno.game;

import uno.card.Card;
import uno.player.AiPlayer;
import uno.player.HumanPlayer;
import uno.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {

    private static final int MAX_PLAYERS = 4;
    private static final int INIT_HAND = 5;

    private final List<Player> players = new ArrayList<>();

    public void startGame() {

        Scanner scanner = new Scanner(System.in);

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

        // 發牌給每位玩家直到每位玩家手牌數量達到 5 張
        for (int i = 0; i < INIT_HAND; i++) {
            for (Player player : players) {
                player.gainCard(deck.drawCard());
            }
        }

        // 為每位玩家的手牌排序
        for (Player player : players) {
            player.sortHand();
        }

        // 從牌堆中翻出第一張牌到檯面上
        Table table = new Table();
        table.addCard(deck.drawCard());

        // 遊戲主循環，直到有玩家獲勝
        Player winner = null;
        while (winner == null) {
            for (Player player : players) {

                Card topCard = table.getTopCard();
                System.out.println("\n目前檯面上最新的牌: " + topCard);

                // 玩家出牌
                Card card = player.takeTurn(topCard);
                if (card != null) {
                    table.addCard(card);
                    System.out.println(player.getName() + " 出了 " + card);
                    // 檢查玩家是否已經沒有牌了
                    if (player.getHand().isEmpty()) {
                        System.out.println(player.getName() + " 已經沒有牌了！");
                        winner = player;
                        break;
                    }
                    continue;
                }

                // 玩家無牌可出，從牌堆抽一張牌
                Card drawnCard = deck.drawCard();
                if (drawnCard != null) {
                    player.gainCard(drawnCard);
                    System.out.println(player.getName() + " 沒有牌可出，抽了一張牌");
                } else {
                    System.out.println(player.getName() + " 沒有牌可出，抽了一張牌");
                    System.out.println("牌堆已空，重新洗牌...");
                    deck.addCardsAndShuffle(table.getAllExceptTopCard());
                    player.gainCard(deck.drawCard());
                }
            }
        }

        System.out.println("\n遊戲結束！恭喜 " + winner.getName() + " 獲勝！");
    }

}
