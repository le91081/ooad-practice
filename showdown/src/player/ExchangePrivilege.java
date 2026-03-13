package player;

import card.Card;

import java.util.List;

public class ExchangePrivilege {

    private boolean isUsed = false;
    private int roundsLeft = 0;
    private Player targetPlayer;
    private Player originalPlayer;


    public boolean isUsed() {
        return isUsed;
    }

    public void exchange(Player currentPlayer, Player targetPlayer) {
        if (isUsed) {
            System.out.println(currentPlayer.name + " 已經使用過交換特權了，無法再使用。");
            return;
        }
        this.originalPlayer = currentPlayer;
        this.targetPlayer = targetPlayer;
        this.isUsed = true;
        this.roundsLeft = 3;
        swapHands(currentPlayer, targetPlayer);
        System.out.println(currentPlayer.name + " 使用了交換特權，將與 " + targetPlayer.name + " 交換手牌。");
    }

    public void countdown() {
        if (!isUsed || roundsLeft <= 0) {
            return;
        }
        roundsLeft--;
        if (roundsLeft <= 0) {
            // 交換特權結束，恢復原來的手牌
            swapHands(originalPlayer, targetPlayer);
            System.out.println(originalPlayer.name + " 的交換特權已經結束，與 " + targetPlayer.name + " 的手牌已經恢復。");
        }
    }


    private void swapHands(Player player1, Player player2) {
        List<Card> tempHand = player1.getHand();
        player1.setHand(player2.getHand());
        player2.setHand(tempHand);
    }

}
