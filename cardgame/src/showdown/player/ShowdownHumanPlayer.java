package showdown.player;

import showdown.card.ShowdownCard;

import java.util.List;
import java.util.Scanner;

public class ShowdownHumanPlayer extends ShowdownPlayer {

    public ShowdownHumanPlayer(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public ShowdownCard takeTurn(List<ShowdownPlayer> allPlayers) {
        System.out.println("輪到 " + name + " 的回合...");

        List<ShowdownPlayer> targets = allPlayers.stream().filter(p -> p != this).toList();
        showHands();

        // 決定是否使用交換特權
        if (!exchangePrivilege.isUsed()) {
            System.out.print("是否要使用交換特權 ? (y/n) : ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                System.out.println("請選擇要交換的玩家：");
                for (int i = 0; i < targets.size(); i++) {
                    System.out.println((i + 1) + ". " + targets.get(i).getName());
                }

                int targetIndex = readIntInput(scanner, 1, targets.size());
                exchangePrivilege.exchange(this, targets.get(targetIndex - 1));
                showHands();
            }
        }

        // 出牌
        if (hand.isEmpty()) {
            System.out.println(name + " 沒有牌可出，跳過回合。");
            return null;
        }

        System.out.print("請選擇要出的牌 (輸入牌的編號)：");
        int cardIndex = readIntInput(scanner, 1, hand.size());

        ShowdownCard chosenCard = hand.getCard(cardIndex - 1);
        hand.removeCard(chosenCard);
        return chosenCard;
    }

    private void showHands() {
        System.out.println("你的手牌：");
        List<ShowdownCard> allCards = hand.getCards();
        for (int i = 0; i < allCards.size(); i++) {
            System.out.println((i + 1) + ". " + allCards.get(i));
        }
    }
}
