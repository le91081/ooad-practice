package showdown.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import showdown.card.Rank;
import showdown.card.ShowdownCard;
import showdown.card.Suit;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ShowdownDeck 測試")
class ShowdownDeckTest {

    @Nested
    @DisplayName("initializeDeck — 初始化牌堆")
    class InitializeDeckTest {

        @Test
        @DisplayName("牌堆應有 52 張牌 (4 花色 x 13 點數)")
        void deckShouldHave52Cards() {
            ShowdownDeck deck = new ShowdownDeck();
            int count = 0;
            while (deck.drawCard() != null) {
                count++;
            }
            assertEquals(52, count);
        }

        @Test
        @DisplayName("牌堆應包含所有不同的牌（無重複）")
        void deckShouldContainAllUniqueCards() {
            ShowdownDeck deck = new ShowdownDeck();
            Set<String> cardSet = new HashSet<>();
            ShowdownCard card;
            while ((card = deck.drawCard()) != null) {
                cardSet.add(card.toString());
            }
            assertEquals(52, cardSet.size(), "應有 52 張不同的牌");
        }

        @Test
        @DisplayName("牌堆應包含每種花色的每種點數")
        void deckContainsAllSuitRankCombinations() {
            ShowdownDeck deck = new ShowdownDeck();
            Set<String> cardSet = new HashSet<>();
            ShowdownCard card;
            while ((card = deck.drawCard()) != null) {
                cardSet.add(card.toString());
            }

            for (Suit suit : Suit.values()) {
                for (Rank rank : Rank.values()) {
                    String expected = suit.getDisplayName() + " " + rank.getDisplayName();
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
            ShowdownDeck deck = new ShowdownDeck();
            for (int i = 0; i < 52; i++) {
                assertNotNull(deck.drawCard());
            }
            assertNull(deck.drawCard(), "牌堆空了應該回傳 null");
        }

        @Test
        @DisplayName("每次 drawCard 都會減少一張牌")
        void drawCardReducesCount() {
            ShowdownDeck deck = new ShowdownDeck();
            deck.drawCard();
            int remaining = 0;
            while (deck.drawCard() != null) {
                remaining++;
            }
            assertEquals(51, remaining, "抽一張後應剩 51 張");
        }
    }

    @Nested
    @DisplayName("shuffle — 洗牌")
    class ShuffleTest {

        @Test
        @DisplayName("洗牌後牌的數量不變")
        void shufflePreservesCardCount() {
            ShowdownDeck deck = new ShowdownDeck();
            deck.shuffle();
            int count = 0;
            while (deck.drawCard() != null) {
                count++;
            }
            assertEquals(52, count);
        }

        @Test
        @DisplayName("洗牌後所有牌仍然存在（內容不變）")
        void shufflePreservesAllCards() {
            ShowdownDeck deck = new ShowdownDeck();
            deck.shuffle();
            Set<String> cardSet = new HashSet<>();
            ShowdownCard card;
            while ((card = deck.drawCard()) != null) {
                cardSet.add(card.toString());
            }
            assertEquals(52, cardSet.size());
        }
    }
}

