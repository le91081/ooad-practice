package uno.player;

import uno.card.Card;

import java.util.List;
import java.util.Scanner;

public class HumanPlayer extends Player {

    private final Scanner scanner;

    public HumanPlayer(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void nameHimself(int index) {
        System.out.print("請輸入 P" + index + " 玩家的名字：");
        name = scanner.nextLine().trim();
        System.out.println();
    }

    @Override
    public Card takeTurn(Card topCard) {

        System.out.println("輪到 " + name + " 的回合...");

        List<Card> playableCards = hand.getPlayableCards(topCard);
        showHands(playableCards);

        if (playableCards.isEmpty()) {
            return null;
        }

        int cardIndex;
        System.out.print("請選擇要出的牌 (輸入牌的編號)：");
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                cardIndex = Integer.parseInt(input);
                if (cardIndex >= 1 && cardIndex <= playableCards.size()) {
                    break;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("輸入無效，請重新輸入：");
        }

        Card chosenCard = playableCards.get(cardIndex - 1);
        hand.removeCard(chosenCard);
        return chosenCard;
    }


    // 顯示玩家的手與可以出的牌
    private void showHands(List<Card> playableCards) {
        System.out.println("你的手牌：");
        List<Card> allCards = hand.getCards();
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
