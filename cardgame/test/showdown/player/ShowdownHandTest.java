package showdown.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import showdown.card.Rank;
import showdown.card.ShowdownCard;
import showdown.card.Suit;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ShowdownHand 測試")
class ShowdownHandTest {

    private ShowdownHand hand;

    @BeforeEach
    void setUp() {
        hand = new ShowdownHand();
    }

    // ========== 基本操作 ==========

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
            hand.addCard(new ShowdownCard(Suit.SPADE, Rank.ACE));
            assertFalse(hand.isEmpty());
            assertEquals(1, hand.size());
        }

        @Test
        @DisplayName("加入多張牌後大小正確")
        void addMultipleCards() {
            hand.addCard(new ShowdownCard(Suit.SPADE, Rank.ACE));
            hand.addCard(new ShowdownCard(Suit.HEART, Rank.KING));
            hand.addCard(new ShowdownCard(Suit.CLUB, Rank.TWO));
            assertEquals(3, hand.size());
        }

        @Test
        @DisplayName("移除牌後大小正確")
        void removeCard() {
            ShowdownCard card = new ShowdownCard(Suit.SPADE, Rank.ACE);
            hand.addCard(card);
            hand.removeCard(card);
            assertTrue(hand.isEmpty());
        }

        @Test
        @DisplayName("移除不存在的牌不影響手牌")
        void removeNonExistentCard() {
            hand.addCard(new ShowdownCard(Suit.SPADE, Rank.ACE));
            hand.removeCard(new ShowdownCard(Suit.HEART, Rank.KING));
            assertEquals(1, hand.size());
        }
    }

    // ========== getCard ==========

    @Nested
    @DisplayName("getCard — 依索引取牌")
    class GetCardTest {

        @Test
        @DisplayName("正確索引應回傳對應的牌")
        void validIndex() {
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);
            hand.addCard(card1);
            hand.addCard(card2);

            assertEquals(card1, hand.getCard(0));
            assertEquals(card2, hand.getCard(1));
        }

        @Test
        @DisplayName("超出範圍的索引應拋出 IndexOutOfBoundsException")
        void invalidIndex_throwsException() {
            hand.addCard(new ShowdownCard(Suit.SPADE, Rank.ACE));
            assertThrows(IndexOutOfBoundsException.class, () -> hand.getCard(1));
            assertThrows(IndexOutOfBoundsException.class, () -> hand.getCard(-1));
        }

        @Test
        @DisplayName("空手牌取牌應拋出例外")
        void emptyHand_throwsException() {
            assertThrows(IndexOutOfBoundsException.class, () -> hand.getCard(0));
        }
    }

    // ========== getCards ==========

    @Nested
    @DisplayName("getCards — 取得所有牌")
    class GetCardsTest {

        @Test
        @DisplayName("回傳的 List 包含所有加入的牌")
        void returnsAllCards() {
            ShowdownCard c1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard c2 = new ShowdownCard(Suit.HEART, Rank.KING);
            hand.addCard(c1);
            hand.addCard(c2);

            List<ShowdownCard> cards = hand.getCards();
            assertEquals(2, cards.size());
            assertTrue(cards.contains(c1));
            assertTrue(cards.contains(c2));
        }
    }

    // ========== sortCard ==========

    @Nested
    @DisplayName("sortCard — 排序手牌")
    class SortCardTest {

        @Test
        @DisplayName("排序後牌應依 Rank 由小到大排列")
        void sortByRank() {
            ShowdownCard ace = new ShowdownCard(Suit.CLUB, Rank.ACE);
            ShowdownCard two = new ShowdownCard(Suit.CLUB, Rank.TWO);
            ShowdownCard king = new ShowdownCard(Suit.CLUB, Rank.KING);

            hand.addCard(ace);
            hand.addCard(two);
            hand.addCard(king);
            hand.sortCard();

            List<ShowdownCard> sorted = hand.getCards();
            assertEquals(two, sorted.get(0));
            assertEquals(king, sorted.get(1));
            assertEquals(ace, sorted.get(2));
        }

        @Test
        @DisplayName("相同 Rank 排序後依 Suit 由小到大排列")
        void sortBySuitWhenSameRank() {
            ShowdownCard spade = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard club = new ShowdownCard(Suit.CLUB, Rank.ACE);
            ShowdownCard heart = new ShowdownCard(Suit.HEART, Rank.ACE);

            hand.addCard(spade);
            hand.addCard(club);
            hand.addCard(heart);
            hand.sortCard();

            List<ShowdownCard> sorted = hand.getCards();
            assertEquals(club, sorted.get(0));
            assertEquals(heart, sorted.get(1));
            assertEquals(spade, sorted.get(2));
        }

        @Test
        @DisplayName("排序空手牌不拋出例外")
        void sortEmptyHand_noException() {
            assertDoesNotThrow(() -> hand.sortCard());
        }
    }
}

