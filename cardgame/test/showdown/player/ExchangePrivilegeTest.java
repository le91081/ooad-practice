package showdown.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import showdown.card.Rank;
import showdown.card.ShowdownCard;
import showdown.card.Suit;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ExchangePrivilege 測試")
class ExchangePrivilegeTest {

    private ShowdownAiPlayer player1;
    private ShowdownAiPlayer player2;

    @BeforeEach
    void setUp() {
        player1 = new ShowdownAiPlayer();
        player1.nameHimself(1);
        player2 = new ShowdownAiPlayer();
        player2.nameHimself(2);
    }

    // ========== 初始狀態 ==========

    @Nested
    @DisplayName("初始狀態")
    class InitialStateTest {

        @Test
        @DisplayName("初始狀態應為未使用")
        void initiallyNotUsed() {
            ExchangePrivilege privilege = new ExchangePrivilege();
            assertFalse(privilege.isUsed());
        }
    }

    // ========== exchange 交換手牌 ==========

    @Nested
    @DisplayName("exchange — 交換手牌")
    class ExchangeTest {

        @Test
        @DisplayName("交換後兩位玩家的手牌互換")
        void exchangeSwapsHands() {
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);

            player1.gainCard(card1);
            player2.gainCard(card2);

            ShowdownHand originalHand1 = player1.getHand();
            ShowdownHand originalHand2 = player2.getHand();

            player1.getExchangePrivilege().exchange(player1, player2);

            assertSame(originalHand2, player1.getHand(), "player1 應該持有 player2 的手牌");
            assertSame(originalHand1, player2.getHand(), "player2 應該持有 player1 的手牌");
        }

        @Test
        @DisplayName("交換後 isUsed 應為 true")
        void exchangeSetsUsed() {
            player1.getExchangePrivilege().exchange(player1, player2);
            assertTrue(player1.getExchangePrivilege().isUsed());
        }

        @Test
        @DisplayName("已使用過的交換特權不能再次使用")
        void cannotExchangeTwice() {
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);
            player1.gainCard(card1);
            player2.gainCard(card2);

            ExchangePrivilege privilege = player1.getExchangePrivilege();
            privilege.exchange(player1, player2);

            // 第二次交換 — 手牌不應該再次互換
            ShowdownHand handAfterFirstExchange1 = player1.getHand();
            ShowdownHand handAfterFirstExchange2 = player2.getHand();

            privilege.exchange(player1, player2);

            assertSame(handAfterFirstExchange1, player1.getHand(), "第二次交換不應生效");
            assertSame(handAfterFirstExchange2, player2.getHand(), "第二次交換不應生效");
        }
    }

    // ========== countdown 倒數 ==========

    @Nested
    @DisplayName("countdown — 倒數與自動恢復")
    class CountdownTest {

        @Test
        @DisplayName("3 輪倒數後手牌應恢復原狀")
        void afterThreeCountdowns_handsRestored() {
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);
            player1.gainCard(card1);
            player2.gainCard(card2);

            ShowdownHand originalHand1 = player1.getHand();
            ShowdownHand originalHand2 = player2.getHand();

            ExchangePrivilege privilege = player1.getExchangePrivilege();
            privilege.exchange(player1, player2);

            // 交換後確認手牌互換
            assertSame(originalHand2, player1.getHand());
            assertSame(originalHand1, player2.getHand());

            // 倒數 3 次
            privilege.countdown(); // roundsLeft: 3 → 2
            privilege.countdown(); // roundsLeft: 2 → 1
            privilege.countdown(); // roundsLeft: 1 → 0 → 恢復

            // 應該恢復原狀
            assertSame(originalHand1, player1.getHand(), "3 輪後 player1 應拿回原本的手牌");
            assertSame(originalHand2, player2.getHand(), "3 輪後 player2 應拿回原本的手牌");
        }

        @Test
        @DisplayName("倒數不到 3 輪時手牌不應恢復")
        void beforeThreeCountdowns_handsNotRestored() {
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);
            player1.gainCard(card1);
            player2.gainCard(card2);

            ShowdownHand originalHand1 = player1.getHand();
            ShowdownHand originalHand2 = player2.getHand();

            ExchangePrivilege privilege = player1.getExchangePrivilege();
            privilege.exchange(player1, player2);

            privilege.countdown(); // 1 次
            privilege.countdown(); // 2 次

            // 還沒到 3 次，不應恢復
            assertSame(originalHand2, player1.getHand(), "2 輪後還不應恢復");
            assertSame(originalHand1, player2.getHand(), "2 輪後還不應恢復");
        }

        @Test
        @DisplayName("未使用交換特權時 countdown 無效果")
        void countdownWithoutExchange_noEffect() {
            ExchangePrivilege privilege = new ExchangePrivilege();
            assertDoesNotThrow(privilege::countdown);
            assertFalse(privilege.isUsed());
        }

        @Test
        @DisplayName("恢復後繼續 countdown 不會再次交換")
        void extraCountdownsAfterRestore_noEffect() {
            player1.gainCard(new ShowdownCard(Suit.SPADE, Rank.ACE));
            player2.gainCard(new ShowdownCard(Suit.HEART, Rank.KING));

            ShowdownHand originalHand1 = player1.getHand();

            ExchangePrivilege privilege = player1.getExchangePrivilege();
            privilege.exchange(player1, player2);

            privilege.countdown();
            privilege.countdown();
            privilege.countdown(); // 恢復

            assertSame(originalHand1, player1.getHand());

            // 繼續倒數不應有任何效果
            privilege.countdown();
            privilege.countdown();
            assertSame(originalHand1, player1.getHand());
        }
    }
}

