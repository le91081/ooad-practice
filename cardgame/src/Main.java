import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("歡迎來到牌遊戲！請選擇遊戲類型：");
        System.out.println("1. Uno");
        System.out.println("2. Showdown");
        System.out.print("請輸入遊戲類型 (1 或 2)：");

        String input = scanner.nextLine().trim();
        while (!input.equals("1") && !input.equals("2")) {
            System.out.print("輸入無效，請重新輸入 (1 或 2)：");
            input = scanner.nextLine().trim();
        }

        if (input.equals("1")) {
            uno.game.Game unoGame = new uno.game.Game();
            unoGame.startGame();
        } else {
            showdown.game.Game showdownGame = new showdown.game.Game();
            showdownGame.startGame();
        }
    }
}