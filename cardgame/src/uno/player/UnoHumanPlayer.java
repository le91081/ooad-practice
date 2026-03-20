package uno.player;

import uno.card.UnoCard;

import java.util.List;
import java.util.Scanner;

public class UnoHumanPlayer extends UnoPlayer {

    public UnoHumanPlayer(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public UnoCard takeTurn(UnoCard topCard) {

        System.out.println("輪到 " + name + " 的回合...");

        List<UnoCard> playableCards = hand.getPlayableCards(topCard);
        showHands(playableCards);

        if (playableCards.isEmpty()) {
            return null;
        }

        System.out.print("請選擇要出的牌 (輸入牌的編號)：");
        int cardIndex = readIntInput(scanner, 1, playableCards.size());

        UnoCard chosenCard = playableCards.get(cardIndex - 1);
        hand.removeCard(chosenCard);
        return chosenCard;
    }

    // 顯示玩家的手與可以出的牌
    private void showHands(List<UnoCard> playableCards) {
        System.out.println("你的手牌：");
        List<UnoCard> allCards = hand.getCards();
        for (int i = 0; i < allCards.size(); i++) {
            System.out.print((i + 1) + ". " + allCards.get(i) + "    ");
        }
        System.out.println("\n你可以出的牌：");
        for (int i = 0; i < playableCards.size(); i++) {
            System.out.print((i + 1) + ". " + playableCards.get(i) + "    ");
        }
        System.out.println();
    }
}
