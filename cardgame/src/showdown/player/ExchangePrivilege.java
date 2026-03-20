package showdown.player;


public class ExchangePrivilege {

    private boolean isUsed = false;
    private int roundsLeft = 0;
    private ShowdownPlayer targetPlayer;
    private ShowdownPlayer originalPlayer;


    public boolean isUsed() {
        return isUsed;
    }

    public void exchange(ShowdownPlayer currentPlayer, ShowdownPlayer targetPlayer) {
        if (isUsed) {
            System.out.println(currentPlayer.getName() + " 已經使用過交換特權了，無法再使用。");
            return;
        }
        this.originalPlayer = currentPlayer;
        this.targetPlayer = targetPlayer;
        this.isUsed = true;
        this.roundsLeft = 3;
        swapHands(currentPlayer, targetPlayer);
        System.out.println(currentPlayer.getName() + " 使用了交換特權，將與 " + targetPlayer.getName() + " 交換手牌。");
    }

    public void countdown() {
        if (!isUsed || roundsLeft <= 0) {
            return;
        }
        roundsLeft--;
        if (roundsLeft <= 0) {
            // 交換特權結束，恢復原來的手牌
            swapHands(originalPlayer, targetPlayer);
            System.out.println(originalPlayer.getName() + " 的交換特權已經結束，與 " + targetPlayer.getName() + " 的手牌已經恢復。");
        }
    }


    private void swapHands(ShowdownPlayer player1, ShowdownPlayer player2) {
        ShowdownHand tempHand = player1.getHand();
        player1.setHand(player2.getHand());
        player2.setHand(tempHand);
    }

}
