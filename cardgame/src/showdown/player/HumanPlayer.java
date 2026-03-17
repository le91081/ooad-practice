package showdown.player;


import showdown.card.Card;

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
    public Card takeTurn(List<Player> allPlayers) {
        System.out.println("輪到 " + name + " 的回合...");

        List<Player> targets = allPlayers.stream().filter(p -> p != this).toList();
        showHands();

        // 決定是否使用交換特權
        if (!exchangePrivilege.isUsed()) {
            System.out.print("是否要使用交換特權 ? (y/n) : ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                System.out.println("請選擇要交換的玩家：");
                for (int i = 0; i < targets.size(); i++) {
                    System.out.println((i + 1) + ". " + targets.get(i).name);
                }

                while (true) {
                    String targetInput = scanner.nextLine().trim();
                    try {
                        int targetIndex = Integer.parseInt(targetInput);
                        if (targetIndex >= 1 && targetIndex <= targets.size()) {
                            exchangePrivilege.exchange(this, targets.get(targetIndex - 1));
                            break;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                    System.out.print("輸入無效，請重新輸入：");
                }
                showHands();
            }
        }


        // 出牌
        if (hand.isEmpty()) {
            System.out.println(name + " 沒有牌可出，跳過回合。");
            return null;
        }


        int cardIndex;
        System.out.print("請選擇要出的牌 (輸入牌的編號)：");

        while (true) {
            String input = scanner.nextLine().trim();
            try {
                cardIndex = Integer.parseInt(input);
                if (cardIndex >= 1 && cardIndex <= hand.size()) {
                    break; // 輸入合法，跳出迴圈
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("輸入無效，請重新輸入：");
        }


        return hand.removeCard(cardIndex - 1);
    }

    private void showHands() {
        System.out.println("你的手牌：");
        for (int i = 0; i < hand.size(); i++) {
            System.out.println((i + 1) + ". " + hand.getCard(i));
        }
    }

}
