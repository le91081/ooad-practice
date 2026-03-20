package common;

import utils.PlayerNamingUtil;

import java.util.Scanner;

public abstract class AbstractPlayer<C extends AbstractCard<C>, H extends AbstractHand<C>> {

    protected H hand;
    protected String name;
    protected Scanner scanner;

    public AbstractPlayer() {
        this.hand = createHand();
    }

    /**
     * 共用的整數輸入驗證工具方法：讀取使用者輸入，直到輸入的整數在 [min, max] 範圍內
     */
    protected static int readIntInput(Scanner scanner, int min, int max) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("輸入無效，請重新輸入：");
        }
    }

    protected abstract H createHand();

    public void gainCard(C card) {
        hand.addCard(card);
    }

    public void nameHimself(int i) {
        if (scanner != null) {
            name = PlayerNamingUtil.namingForHuman(i, scanner);
        } else {
            name = PlayerNamingUtil.namingForAI(i);
        }
    }

    public H getHand() {
        return this.hand;
    }

    public void setHand(H hand) {
        this.hand = hand;
    }

    public void sortHand() {
        this.hand.sortCard();
    }

    public String getName() {
        return name;
    }
}
