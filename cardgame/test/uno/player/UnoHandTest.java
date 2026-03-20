package uno.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import uno.card.Color;
import uno.card.UnoCard;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UnoHand 測試")
class UnoHandTest {

    private UnoHand hand;

    @BeforeEach
    void setUp() {
        hand = new UnoHand();
    }

    // ========== 基本操作（繼承自 AbstractHand） ==========

    @Nested
    @DisplayName("基本操作")
    class BasicOperationsTest {

        @Test
        @DisplayName("新建的手牌應該是空的")
        void newHandIsEmpty() {
            assertTrue(hand.isEmpty());
            assertEquals(0, hand.size());
        }

        @Test
        @DisplayName("加入一張牌後大小變為 1")
        void addOneCard() {
            hand.addCard(new UnoCard(Color.RED, 5));
            assertFalse(hand.isEmpty());
            assertEquals(1, hand.size());
        }

        @Test
        @DisplayName("移除牌後大小正確")
        void removeCard() {
            UnoCard card = new UnoCard(Color.RED, 5);
            hand.addCard(card);
            hand.removeCard(card);
            assertTrue(hand.isEmpty());
        }

        @Test
        @DisplayName("超出範圍的索引應拋出 IndexOutOfBoundsException")
        void invalidIndex_throwsException() {
            assertThrows(IndexOutOfBoundsException.class, () -> hand.getCard(0));
        }
    }

    // ========== getPlayableCards ==========

    @Nested
    @DisplayName("getPlayableCards — 取得可出的牌")
    class GetPlayableCardsTest {

        @Test
        @DisplayName("手牌中有顏色相同的牌可以出")
        void sameColorCards_arePlayable() {
            UnoCard topCard = new UnoCard(Color.RED, 5);

            hand.addCard(new UnoCard(Color.RED, 1));    // 同色 → 可出
            hand.addCard(new UnoCard(Color.RED, 9));    // 同色 → 可出
            hand.addCard(new UnoCard(Color.BLUE, 3));   // 不可出

            List<UnoCard> playable = hand.getPlayableCards(topCard);
            assertEquals(2, playable.size());
        }

        @Test
        @DisplayName("手牌中有數字相同的牌可以出")
        void sameNumberCards_arePlayable() {
            UnoCard topCard = new UnoCard(Color.RED, 5);

            hand.addCard(new UnoCard(Color.BLUE, 5));    // 同數字 → 可出
            hand.addCard(new UnoCard(Color.GREEN, 5));   // 同數字 → 可出
            hand.addCard(new UnoCard(Color.BLUE, 3));    // 不可出

            List<UnoCard> playable = hand.getPlayableCards(topCard);
            assertEquals(2, playable.size());
        }

        @Test
        @DisplayName("同時滿足顏色和數字的牌也在可出牌清單中")
        void sameColorAndNumber_isPlayable() {
            UnoCard topCard = new UnoCard(Color.RED, 5);

            hand.addCard(new UnoCard(Color.RED, 5));  // 同色同數 → 可出

            List<UnoCard> playable = hand.getPlayableCards(topCard);
            assertEquals(1, playable.size());
        }

        @Test
        @DisplayName("沒有可出的牌時回傳空列表")
        void noPlayableCards_returnsEmpty() {
            UnoCard topCard = new UnoCard(Color.RED, 5);

            hand.addCard(new UnoCard(Color.BLUE, 3));
            hand.addCard(new UnoCard(Color.GREEN, 7));
            hand.addCard(new UnoCard(Color.YELLOW, 9));

            List<UnoCard> playable = hand.getPlayableCards(topCard);
            assertTrue(playable.isEmpty());
        }

        @Test
        @DisplayName("空手牌時回傳空列表")
        void emptyHand_returnsEmpty() {
            UnoCard topCard = new UnoCard(Color.RED, 5);
            List<UnoCard> playable = hand.getPlayableCards(topCard);
            assertTrue(playable.isEmpty());
        }

        @Test
        @DisplayName("所有牌都可出時全部回傳")
        void allPlayable_returnsAll() {
            UnoCard topCard = new UnoCard(Color.RED, 5);

            hand.addCard(new UnoCard(Color.RED, 0));    // 同色
            hand.addCard(new UnoCard(Color.RED, 9));    // 同色
            hand.addCard(new UnoCard(Color.BLUE, 5));   // 同數字

            List<UnoCard> playable = hand.getPlayableCards(topCard);
            assertEquals(3, playable.size());
        }
    }

    // ========== sortCard ==========

    @Nested
    @DisplayName("sortCard — 排序手牌")
    class SortCardTest {

        @Test
        @DisplayName("排序後依顏色再依數字排列")
        void sortByColorThenNumber() {
            UnoCard green5 = new UnoCard(Color.GREEN, 5);
            UnoCard blue1 = new UnoCard(Color.BLUE, 1);
            UnoCard red3 = new UnoCard(Color.RED, 3);
            UnoCard blue9 = new UnoCard(Color.BLUE, 9);

            hand.addCard(green5);
            hand.addCard(blue1);
            hand.addCard(red3);
            hand.addCard(blue9);
            hand.sortCard();

            List<UnoCard> sorted = hand.getCards();
            // Color enum 順序: BLUE, RED, YELLOW, GREEN
            assertEquals(blue1, sorted.get(0));
            assertEquals(blue9, sorted.get(1));
            assertEquals(red3, sorted.get(2));
            assertEquals(green5, sorted.get(3));
        }

        @Test
        @DisplayName("排序空手牌不拋出例外")
        void sortEmptyHand_noException() {
            assertDoesNotThrow(() -> hand.sortCard());
        }
    }
}

