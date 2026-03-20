package showdown.player;

import common.AbstractPlayer;
import showdown.card.ShowdownCard;

import java.util.List;

public abstract class ShowdownPlayer extends AbstractPlayer<ShowdownCard, ShowdownHand> {

    protected int point = 0;
    protected ExchangePrivilege exchangePrivilege = new ExchangePrivilege();

    @Override
    protected ShowdownHand createHand() {
        return new ShowdownHand();
    }

    public void gainPoint() {
        point++;
    }

    public int getPoint() {
        return point;
    }

    public ExchangePrivilege getExchangePrivilege() {
        return exchangePrivilege;
    }

    public abstract ShowdownCard takeTurn(List<ShowdownPlayer> allPlayers);
}
