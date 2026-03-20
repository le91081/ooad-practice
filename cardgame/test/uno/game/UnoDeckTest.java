package uno.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import uno.card.Color;
import uno.card.UnoCard;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UnoDeck 測試")
class UnoDeckTest {

    @Nested
    @DisplayName("initializeDeck — 初始化牌堆")
    class InitializeDeckTest {

        @Test
        @DisplayName("牌堆應有 40 張牌 (4 顏色 x 10 數字)")
        void deckShouldHave40Cards() {
            UnoDeck deck = new UnoDeck();
            int count = 0;
            while (deck.drawCard() != null) {
                count++;
            }
            assertEquals(40, count);
        }

        @Test
        @DisplayName("牌堆應包含所有不同的牌（無重複）")
        void deckShouldContainAllUniqueCards() {
            UnoDeck deck = new UnoDeck();
            Set<String> cardSet = new HashSet<>();
            UnoCard card;
            while ((card = deck.drawCard()) != null) {
                cardSet.add(card.toString());
            }
            assertEquals(40, cardSet.size());
        }

        @Test
        @DisplayName("牌堆應包含每種顏色的 0~9")
        void deckContainsAllColorNumberCombinations() {
            UnoDeck deck = new UnoDeck();
            Set<String> cardSet = new HashSet<>();
            UnoCard card;
            while ((card = deck.drawCard()) != null) {
                cardSet.add(card.toString());
            }

            for (Color color : Color.values()) {
                for (int i = 0; i <= 9; i++) {
                    String expected = color.getDisplayName() + "-" + i;
                    assertTrue(cardSet.contains(expected),
                            "應包含 " + expected);
                }
            }
        }
    }

    @Nested
    @DisplayName("drawCard — 抽牌")
    class DrawCardTest {

        @Test
        @DisplayName("抽完所有牌後再抽應回傳 null")
        void drawFromEmptyDeckReturnsNull() {
            UnoDeck deck = new UnoDeck();
            for (int i = 0; i < 40; i++) {
                assertNotNull(deck.drawCard());
            }
            assertNull(deck.drawCard());
        }
    }

    @Nested
    @DisplayName("addCardsAndShuffle — 回收牌並重新洗牌")
    class AddCardsAndShuffleTest {

        @Test
        @DisplayName("加入牌後牌堆數量增加")
        void addCardsIncreasesCount() {
            UnoDeck deck = new UnoDeck();
            // 先抽完所有牌
            for (int i = 0; i < 40; i++) {
                deck.drawCard();
            }
            assertNull(deck.drawCard(), "牌堆應該空了");

            // 加回一些牌
            java.util.List<UnoCard> newCards = java.util.List.of(
                    new UnoCard(Color.RED, 1),
                    new UnoCard(Color.BLUE, 2),
                    new UnoCard(Color.GREEN, 3)
            );
            deck.addCardsAndShuffle(newCards);

            // 應該能抽出 3 張
            int count = 0;
            while (deck.drawCard() != null) {
                count++;
            }
            assertEquals(3, count);
        }
    }

    @Nested
    @DisplayName("shuffle — 洗牌")
    class ShuffleTest {

        @Test
        @DisplayName("洗牌後牌的數量不變")
        void shufflePreservesCardCount() {
            UnoDeck deck = new UnoDeck();
            deck.shuffle();
            int count = 0;
            while (deck.drawCard() != null) {
                count++;
            }
            assertEquals(40, count);
        }
    }
}

