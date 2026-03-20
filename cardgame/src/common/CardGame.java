package common;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class CardGame<
        C extends AbstractCard<C>,
        H extends AbstractHand<C>,
        P extends AbstractPlayer<C, H>,
        D extends AbstractDeck<C>> {

    protected final List<P> players = new ArrayList<>();
    protected final Scanner scanner = new Scanner(System.in);
    protected D deck;

    public void startGame() {

        // 宣布遊戲開始
        announceStart();

        // 設定玩家類型
        setupPlayers();

        // 為每位玩家命名
        setupPlayerNames();

        // 洗牌
        deck = createDeck();
        deck.shuffle();

        // 玩家輪流抽牌
        dealCards();

        // 為每位玩家的手牌排序
        sortPlayersHand();

        // 玩家輪流執行回合
        playGame();

        // 宣布獲勝者
        announceWinner();

    }


    protected void setupPlayers() {
        for (int i = 0; i < getMaxPlayers(); i++) {
            System.out.print("請輸入 P" + (i + 1) + " 玩家類型 (1: 人類玩家, 2: AI 玩家) : ");
            String input = scanner.nextLine().trim();
            while (!input.equals("1") && !input.equals("2")) {
                System.out.print("輸入無效，請重新輸入 (1: 人類玩家, 2: AI 玩家) : ");
                input = scanner.nextLine().trim();
            }
            if (input.equals("1")) {
                players.add(createHumanPlayer(scanner));
            } else {
                players.add(createAiPlayer());
            }
        }
    }

    protected void setupPlayerNames() {
        for (int i = 0; i < players.size(); i++) {
            players.get(i).nameHimself(i + 1);
        }
    }

    protected void dealCards() {
        for (int i = 0; i < getMaxHandsCount(); i++) {
            for (P player : players) {
                C card = deck.drawCard();
                if (card != null) {
                    player.gainCard(card);
                }
            }
        }
    }

    protected void sortPlayersHand() {
        for (P player : players) {
            player.sortHand();
        }
    }

    protected abstract void announceStart();

    protected abstract D createDeck();

    protected abstract int getMaxPlayers();

    protected abstract int getMaxHandsCount();

    protected abstract P createHumanPlayer(Scanner scanner);

    protected abstract P createAiPlayer();

    protected abstract void playGame();

    protected abstract void announceWinner();
}
