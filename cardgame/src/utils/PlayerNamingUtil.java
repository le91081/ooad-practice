package utils;

import java.util.Scanner;

public class PlayerNamingUtil {

    private PlayerNamingUtil() {
    }

    public static String namingForAI(int index) {
        String name = "AI Player - P" + index;
        System.out.println("AI 玩家名稱自動命名為 " + name);
        return name;
    }

    public static String namingForHuman(int index, Scanner scanner) {
        System.out.print("請輸入 P" + index + " 玩家名稱: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("名稱不能為空，請重新輸入 P" + index + " 玩家名稱: ");
            name = scanner.nextLine().trim();
        }
        return name;
    }

}
