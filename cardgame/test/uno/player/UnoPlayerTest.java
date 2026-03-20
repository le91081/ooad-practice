package uno.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import uno.card.Color;
import uno.card.UnoCard;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UnoPlayer 測試")
class UnoPlayerTest {

    // ========== UnoAiPlayer ==========

    @Nested
    @DisplayName("UnoAiPlayer 測試")
    class AiPlayerTest {

        private UnoAiPlayer aiPlayer;

        @BeforeEach
        void setUp() {
            aiPlayer = new UnoAiPlayer();
        }

        @Test
        @DisplayName("AI 玩家建立後 hand 不為 null")
        void handIsInitialized() {
            assertNotNull(aiPlayer.getHand());
            assertTrue(aiPlayer.getHand().isEmpty());
        }

        @Test
        @DisplayName("AI 玩家建立後 hand 是 UnoHand 類型")
        void handIsUnoHand() {
            assertInstanceOf(UnoHand.class, aiPlayer.getHand());
        }

        @Test
        @DisplayName("nameHimself 應設定正確的名字格式")
        void nameHimself() {
            aiPlayer.nameHimself(2);
            assertEquals("AI Player - P2", aiPlayer.getName());
        }

        @Test
        @DisplayName("gainCard 應加入手牌")
        void gainCard() {
            UnoCard card = new UnoCard(Color.RED, 5);
            aiPlayer.gainCard(card);
            assertEquals(1, aiPlayer.getHand().size());
        }

        @Test
        @DisplayName("takeTurn 有可出的牌時應出一張")
        void takeTurn_withPlayable_playsCard() {
            aiPlayer.nameHimself(1);
            UnoCard topCard = new UnoCard(Color.RED, 5);
            aiPlayer.gainCard(new UnoCard(Color.RED, 3));  // 可出
            aiPlayer.gainCard(new UnoCard(Color.BLUE, 7)); // 不可出

            UnoCard played = aiPlayer.takeTurn(topCard);
            assertNotNull(played);
            assertTrue(played.isPlayableOn(topCard), "出的牌應該可以打在頂牌上");
        }

        @Test
        @DisplayName("takeTurn 出牌後手牌數量減少")
        void takeTurn_reducesHandSize() {
            aiPlayer.nameHimself(1);
            UnoCard topCard = new UnoCard(Color.RED, 5);
            aiPlayer.gainCard(new UnoCard(Color.RED, 3));
            aiPlayer.gainCard(new UnoCard(Color.RED, 7));

            aiPlayer.takeTurn(topCard);
            assertEquals(1, aiPlayer.getHand().size());
        }

        @Test
        @DisplayName("takeTurn 沒有可出的牌時回傳 null")
        void takeTurn_noPlayable_returnsNull() {
            aiPlayer.nameHimself(1);
            UnoCard topCard = new UnoCard(Color.RED, 5);
            aiPlayer.gainCard(new UnoCard(Color.BLUE, 3));   // 不可出
            aiPlayer.gainCard(new UnoCard(Color.GREEN, 7));  // 不可出

            UnoCard played = aiPlayer.takeTurn(topCard);
            assertNull(played);
        }

        @Test
        @DisplayName("takeTurn 手牌為空時回傳 null")
        void takeTurn_emptyHand_returnsNull() {
            aiPlayer.nameHimself(1);
            UnoCard topCard = new UnoCard(Color.RED, 5);
            UnoCard played = aiPlayer.takeTurn(topCard);
            assertNull(played);
        }

        @Test
        @DisplayName("takeTurn 出的牌不再存在手牌中")
        void takeTurn_removesPlayedCard() {
            aiPlayer.nameHimself(1);
            UnoCard topCard = new UnoCard(Color.RED, 5);
            UnoCard playable = new UnoCard(Color.RED, 3);
            aiPlayer.gainCard(playable);

            UnoCard played = aiPlayer.takeTurn(topCard);
            assertNotNull(played);
            assertFalse(aiPlayer.getHand().getCards().contains(played));
        }
    }

    // ========== createHand 工廠方法 ==========

    @Nested
    @DisplayName("createHand 工廠方法測試")
    class CreateHandTest {

        @Test
        @DisplayName("多個 AI 玩家各自有獨立的 hand")
        void eachPlayerHasOwnHand() {
            UnoAiPlayer p1 = new UnoAiPlayer();
            UnoAiPlayer p2 = new UnoAiPlayer();

            p1.gainCard(new UnoCard(Color.RED, 5));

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
            UnoAiPlayer player = new UnoAiPlayer();
            UnoHand newHand = new UnoHand();
            newHand.addCard(new UnoCard(Color.RED, 5));

            player.setHand(newHand);
            assertEquals(1, player.getHand().size());
            assertSame(newHand, player.getHand());
        }
    }

    // ========== sortHand ==========

    @Nested
    @DisplayName("sortHand 測試")
    class SortHandTest {

        @Test
        @DisplayName("sortHand 應正確排序手牌")
        void sortHand() {
            UnoAiPlayer player = new UnoAiPlayer();
            UnoCard green5 = new UnoCard(Color.GREEN, 5);
            UnoCard blue1 = new UnoCard(Color.BLUE, 1);
            player.gainCard(green5);
            player.gainCard(blue1);
            player.sortHand();

            assertEquals(blue1, player.getHand().getCard(0));
            assertEquals(green5, player.getHand().getCard(1));
        }
    }

    // ========== 完整的回合出牌流程 ==========

    @Nested
    @DisplayName("完整出牌流程測試")
    class FullTurnFlowTest {

        @Test
        @DisplayName("AI 玩家出完所有牌後手牌為空")
        void playAllCards() {
            UnoAiPlayer player = new UnoAiPlayer();
            player.nameHimself(1);

            // 加入多張同色的牌，確保都能出
            for (int i = 0; i <= 5; i++) {
                player.gainCard(new UnoCard(Color.RED, i));
            }

            UnoCard topCard = new UnoCard(Color.RED, 0);
            while (!player.getHand().isEmpty()) {
                UnoCard played = player.takeTurn(topCard);
                assertNotNull(played, "有同色牌時應該能出牌");
            }

            assertTrue(player.getHand().isEmpty());
        }
    }
}


