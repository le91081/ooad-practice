package uno.card;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UnoCard 測試")
class UnoCardTest {

    // ========== isPlayableOn 測試 ==========

    @Nested
    @DisplayName("isPlayableOn — 是否可以出牌")
    class IsPlayableOnTest {

        @Test
        @DisplayName("相同顏色可以出牌")
        void sameColor_canPlay() {
            UnoCard card = new UnoCard(Color.RED, 3);
            UnoCard topCard = new UnoCard(Color.RED, 7);

            assertTrue(card.isPlayableOn(topCard));
        }

        @Test
        @DisplayName("相同數字可以出牌")
        void sameNumber_canPlay() {
            UnoCard card = new UnoCard(Color.RED, 5);
            UnoCard topCard = new UnoCard(Color.BLUE, 5);

            assertTrue(card.isPlayableOn(topCard));
        }

        @Test
        @DisplayName("顏色和數字都相同可以出牌")
        void sameColorAndNumber_canPlay() {
            UnoCard card = new UnoCard(Color.GREEN, 8);
            UnoCard topCard = new UnoCard(Color.GREEN, 8);

            assertTrue(card.isPlayableOn(topCard));
        }

        @Test
        @DisplayName("顏色和數字都不同不可以出牌")
        void differentColorAndNumber_cannotPlay() {
            UnoCard card = new UnoCard(Color.RED, 3);
            UnoCard topCard = new UnoCard(Color.BLUE, 7);

            assertFalse(card.isPlayableOn(topCard));
        }

        @Test
        @DisplayName("數字 0 也能正確匹配")
        void zeroNumber_canMatchByNumber() {
            UnoCard card = new UnoCard(Color.RED, 0);
            UnoCard topCard = new UnoCard(Color.BLUE, 0);

            assertTrue(card.isPlayableOn(topCard));
        }

        @Test
        @DisplayName("數字 9 也能正確匹配")
        void nineNumber_canMatchByColor() {
            UnoCard card = new UnoCard(Color.YELLOW, 9);
            UnoCard topCard = new UnoCard(Color.YELLOW, 1);

            assertTrue(card.isPlayableOn(topCard));
        }
    }

    // ========== compareTo 測試 ==========

    @Nested
    @DisplayName("compareTo — 排序比較")
    class CompareToTest {

        @Test
        @DisplayName("不同顏色：依 Color enum 順序排序")
        void differentColor_orderByColorEnum() {
            UnoCard blue = new UnoCard(Color.BLUE, 1);
            UnoCard red = new UnoCard(Color.RED, 1);
            UnoCard yellow = new UnoCard(Color.YELLOW, 1);
            UnoCard green = new UnoCard(Color.GREEN, 1);

            // Color enum 順序: BLUE, RED, YELLOW, GREEN
            assertTrue(blue.compareTo(red) < 0);
            assertTrue(red.compareTo(yellow) < 0);
            assertTrue(yellow.compareTo(green) < 0);
        }

        @Test
        @DisplayName("相同顏色：依數字大小排序")
        void sameColor_orderByNumber() {
            UnoCard red0 = new UnoCard(Color.RED, 0);
            UnoCard red5 = new UnoCard(Color.RED, 5);
            UnoCard red9 = new UnoCard(Color.RED, 9);

            assertTrue(red0.compareTo(red5) < 0);
            assertTrue(red5.compareTo(red9) < 0);
        }

        @Test
        @DisplayName("完全相同的牌 compareTo 回傳 0")
        void sameCard_returnsZero() {
            UnoCard card1 = new UnoCard(Color.GREEN, 7);
            UnoCard card2 = new UnoCard(Color.GREEN, 7);

            assertEquals(0, card1.compareTo(card2));
        }

        @Test
        @DisplayName("顏色優先於數字：低數字的不同顏色仍依顏色排序")
        void colorTakesPrecedenceOverNumber() {
            UnoCard blue9 = new UnoCard(Color.BLUE, 9);
            UnoCard red0 = new UnoCard(Color.RED, 0);

            assertTrue(blue9.compareTo(red0) < 0, "BLUE-9 應排在 RED-0 之前");
        }
    }

    // ========== toString 測試 ==========

    @Nested
    @DisplayName("toString — 卡牌字串表示")
    class ToStringTest {

        @Test
        @DisplayName("toString 格式為 Color-Number")
        void formatIsColorDashNumber() {
            UnoCard card = new UnoCard(Color.RED, 3);
            assertEquals("Red-3", card.toString());
        }

        @Test
        @DisplayName("各種卡牌 toString 正確")
        void variousCardsFormatted() {
            assertEquals("Blue-0", new UnoCard(Color.BLUE, 0).toString());
            assertEquals("Yellow-9", new UnoCard(Color.YELLOW, 9).toString());
            assertEquals("Green-5", new UnoCard(Color.GREEN, 5).toString());
        }
    }

    // ========== Color enum 測試 ==========

    @Nested
    @DisplayName("Color enum 測試")
    class ColorTest {

        @Test
        @DisplayName("Color 應有 4 個值")
        void colorHas4Values() {
            assertEquals(4, Color.values().length);
        }

        @Test
        @DisplayName("Color displayName 正確")
        void colorDisplayNames() {
            assertEquals("Blue", Color.BLUE.getDisplayName());
            assertEquals("Red", Color.RED.getDisplayName());
            assertEquals("Yellow", Color.YELLOW.getDisplayName());
            assertEquals("Green", Color.GREEN.getDisplayName());
        }
    }
}

