package uno.game;

import common.CardGame;
import uno.card.UnoCard;
import uno.player.UnoAiPlayer;
import uno.player.UnoHand;
import uno.player.UnoHumanPlayer;
import uno.player.UnoPlayer;

import java.util.Scanner;

public class UnoGame extends CardGame<UnoCard, UnoHand, UnoPlayer, UnoDeck> {

    private static final int MAX_PLAYERS = 4;
    private static final int MAX_HAND = 5;

    UnoPlayer winner;

    @Override
    protected void announceStart() {
        System.out.println("\n=== Uno 遊戲開始 ===");
    }

    @Override
    protected UnoDeck createDeck() {
        return new UnoDeck();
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
    protected UnoHumanPlayer createHumanPlayer(Scanner scanner) {
        return new UnoHumanPlayer(scanner);
    }

    @Override
    protected UnoAiPlayer createAiPlayer() {
        return new UnoAiPlayer();
    }

    @Override
    protected void playGame() {

        // 從牌堆中翻出第一張牌到檯面上
        Table table = new Table();
        table.addCard(deck.drawCard());

        // 遊戲主循環，直到有玩家獲勝
        while (winner == null) {
            for (UnoPlayer player : players) {

                UnoCard topCard = table.getTopCard();
                System.out.println("\n目前檯面上最新的牌: " + topCard);

                // 玩家出牌
                UnoCard card = player.takeTurn(topCard);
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
                UnoCard drawnCard = deck.drawCard();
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
    }

    @Override
    protected void announceWinner() {
        System.out.println("\n遊戲結束！恭喜 " + winner.getName() + " 獲勝！");
    }
}
