package showdown.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import showdown.card.Rank;
import showdown.card.ShowdownCard;
import showdown.card.Suit;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ShowdownPlayer 測試")
class ShowdownPlayerTest {

    // ========== ShowdownAiPlayer ==========

    @Nested
    @DisplayName("ShowdownAiPlayer 測試")
    class AiPlayerTest {

        private ShowdownAiPlayer aiPlayer;

        @BeforeEach
        void setUp() {
            aiPlayer = new ShowdownAiPlayer();
        }

        @Test
        @DisplayName("AI 玩家建立後 hand 不為 null")
        void handIsInitialized() {
            assertNotNull(aiPlayer.getHand());
            assertTrue(aiPlayer.getHand().isEmpty());
        }

        @Test
        @DisplayName("AI 玩家建立後 hand 是 ShowdownHand 類型")
        void handIsShowdownHand() {
            assertInstanceOf(ShowdownHand.class, aiPlayer.getHand());
        }

        @Test
        @DisplayName("nameHimself 應設定正確的名字格式")
        void nameHimself() {
            aiPlayer.nameHimself(3);
            assertEquals("AI Player - P3", aiPlayer.getName());
        }

        @Test
        @DisplayName("gainPoint 應增加分數")
        void gainPoint() {
            assertEquals(0, aiPlayer.getPoint());
            aiPlayer.gainPoint();
            assertEquals(1, aiPlayer.getPoint());
            aiPlayer.gainPoint();
            assertEquals(2, aiPlayer.getPoint());
        }

        @Test
        @DisplayName("gainCard 應加入手牌")
        void gainCard() {
            ShowdownCard card = new ShowdownCard(Suit.SPADE, Rank.ACE);
            aiPlayer.gainCard(card);
            assertEquals(1, aiPlayer.getHand().size());
        }

        @Test
        @DisplayName("takeTurn 應出一張牌並從手牌移除")
        void takeTurn_playsAndRemovesCard() {
            aiPlayer.nameHimself(1);
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);
            aiPlayer.gainCard(card1);
            aiPlayer.gainCard(card2);

            ShowdownCard played = aiPlayer.takeTurn(List.of(aiPlayer));
            assertNotNull(played);
            assertEquals(1, aiPlayer.getHand().size());
        }

        @Test
        @DisplayName("takeTurn 手牌空時應回傳 null")
        void takeTurn_emptyHand_returnsNull() {
            aiPlayer.nameHimself(1);
            ShowdownCard played = aiPlayer.takeTurn(List.of(aiPlayer));
            assertNull(played);
        }

        @Test
        @DisplayName("takeTurn 出的牌應該來自手牌")
        void takeTurn_playedCardWasInHand() {
            aiPlayer.nameHimself(1);
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);
            ShowdownCard card3 = new ShowdownCard(Suit.CLUB, Rank.TWO);
            aiPlayer.gainCard(card1);
            aiPlayer.gainCard(card2);
            aiPlayer.gainCard(card3);

            List<ShowdownCard> originalCards = new ArrayList<>(aiPlayer.getHand().getCards());
            ShowdownCard played = aiPlayer.takeTurn(List.of(aiPlayer));

            assertTrue(originalCards.contains(played));
        }

        @Test
        @DisplayName("exchangePrivilege 初始狀態應為未使用")
        void exchangePrivilegeInitialState() {
            assertFalse(aiPlayer.getExchangePrivilege().isUsed());
        }

        @Test
        @DisplayName("sortHand 應正確排序手牌")
        void sortHand() {
            ShowdownCard ace = new ShowdownCard(Suit.CLUB, Rank.ACE);
            ShowdownCard two = new ShowdownCard(Suit.CLUB, Rank.TWO);
            aiPlayer.gainCard(ace);
            aiPlayer.gainCard(two);
            aiPlayer.sortHand();

            assertEquals(two, aiPlayer.getHand().getCard(0));
            assertEquals(ace, aiPlayer.getHand().getCard(1));
        }
    }

    // ========== createHand 工廠方法 ==========

    @Nested
    @DisplayName("createHand 工廠方法測試")
    class CreateHandTest {

        @Test
        @DisplayName("多個 AI 玩家各自有獨立的 hand")
        void eachPlayerHasOwnHand() {
            ShowdownAiPlayer p1 = new ShowdownAiPlayer();
            ShowdownAiPlayer p2 = new ShowdownAiPlayer();

            p1.gainCard(new ShowdownCard(Suit.SPADE, Rank.ACE));

            assertEquals(1, p1.getHand().size());
            assertEquals(0, p2.getHand().size(), "兩位玩家的手牌應該獨立");
        }
    }

    // ========== setHand / getHand ==========

    @Nested
    @DisplayName("setHand / getHand 測試")
    class SetHandTest {

        @Test
        @DisplayName("setHand 後 getHand 回傳新的 hand")
        void setHandReplacesHand() {
            ShowdownAiPlayer player = new ShowdownAiPlayer();
            ShowdownHand newHand = new ShowdownHand();
            newHand.addCard(new ShowdownCard(Suit.SPADE, Rank.ACE));

            player.setHand(newHand);
            assertEquals(1, player.getHand().size());
            assertEquals(newHand, player.getHand());
        }
    }
}

