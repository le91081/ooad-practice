package uno.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import uno.card.Color;
import uno.card.UnoCard;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Table 測試")
class TableTest {

    @Nested
    @DisplayName("addCard / getTopCard — 新增與取得頂牌")
    class BasicOperationsTest {

        @Test
        @DisplayName("加入一張牌後，getTopCard 應回傳該牌")
        void addOneCard_getTopCard() {
            Table table = new Table();
            UnoCard card = new UnoCard(Color.RED, 5);
            table.addCard(card);

            assertEquals(card, table.getTopCard());
        }

        @Test
        @DisplayName("連續加入多張牌，getTopCard 回傳最後加入的牌")
        void addMultipleCards_getTopCardReturnsLast() {
            Table table = new Table();
            UnoCard card1 = new UnoCard(Color.RED, 1);
            UnoCard card2 = new UnoCard(Color.BLUE, 2);
            UnoCard card3 = new UnoCard(Color.GREEN, 3);

            table.addCard(card1);
            table.addCard(card2);
            table.addCard(card3);

            assertEquals(card3, table.getTopCard());
        }

        @Test
        @DisplayName("空桌面呼叫 getTopCard 應拋出例外")
        void emptyTable_getTopCardThrows() {
            Table table = new Table();
            assertThrows(NoSuchElementException.class, table::getTopCard);
        }
    }

    @Nested
    @DisplayName("getAllExceptTopCard — 取得頂牌以外的所有牌")
    class GetAllExceptTopCardTest {

        @Test
        @DisplayName("三張牌時，getAllExceptTopCard 應回傳前兩張")
        void threeCards_returnFirstTwo() {
            Table table = new Table();
            UnoCard card1 = new UnoCard(Color.RED, 1);
            UnoCard card2 = new UnoCard(Color.BLUE, 2);
            UnoCard card3 = new UnoCard(Color.GREEN, 3);

            table.addCard(card1);
            table.addCard(card2);
            table.addCard(card3);

            List<UnoCard> result = table.getAllExceptTopCard();
            assertEquals(2, result.size());
            assertTrue(result.contains(card1));
            assertTrue(result.contains(card2));
            assertFalse(result.contains(card3));
        }

        @Test
        @DisplayName("只有一張牌時，getAllExceptTopCard 應回傳空列表")
        void oneCard_returnsEmptyList() {
            Table table = new Table();
            table.addCard(new UnoCard(Color.RED, 1));

            List<UnoCard> result = table.getAllExceptTopCard();
            assertTrue(result.isEmpty());
        }
    }
}

