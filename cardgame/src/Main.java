import showdown.game.ShowdownGame;
import uno.game.UnoGame;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n歡迎來到牌遊戲！請選擇遊戲類型：");
            System.out.println("1. Uno");
            System.out.println("2. Showdown");
            System.out.println("3. 離開");
            System.out.print("請輸入遊戲類型 (1 或 2) 或離開 (3)：");

            String input = scanner.nextLine().trim();
            while (!input.equals("1") && !input.equals("2") && !input.equals("3")) {
                System.out.print("輸入無效，請重新輸入：");
                input = scanner.nextLine().trim();
            }

            if (input.equals("1")) {
                UnoGame unoGame = new UnoGame();
                unoGame.startGame();
            } else if (input.equals("2")) {
                ShowdownGame showdownGame = new ShowdownGame();
                showdownGame.startGame();
            } else {
                System.out.println("感謝遊玩！再見！");
                break;
            }
        }

        scanner.close();

    }

}