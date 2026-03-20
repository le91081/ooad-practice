package showdown.card;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ShowdownCard 測試")
class ShowdownCardTest {

    // ========== compareTo 測試 ==========

    @Nested
    @DisplayName("compareTo — 比較牌的大小")
    class CompareToTest {

        @Test
        @DisplayName("不同 Rank：較大 Rank 的牌應該比較大")
        void differentRank_higherRankWins() {
            ShowdownCard aceOfSpades = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard twoOfSpades = new ShowdownCard(Suit.SPADE, Rank.TWO);

            assertTrue(aceOfSpades.compareTo(twoOfSpades) > 0);
            assertTrue(twoOfSpades.compareTo(aceOfSpades) < 0);
        }

        @Test
        @DisplayName("不同 Rank：King > Queen > Jack > 10 > ... > 2")
        void rankOrderIsCorrect() {
            ShowdownCard two = new ShowdownCard(Suit.CLUB, Rank.TWO);
            ShowdownCard five = new ShowdownCard(Suit.CLUB, Rank.FIVE);
            ShowdownCard ten = new ShowdownCard(Suit.CLUB, Rank.TEN);
            ShowdownCard jack = new ShowdownCard(Suit.CLUB, Rank.JACK);
            ShowdownCard queen = new ShowdownCard(Suit.CLUB, Rank.QUEEN);
            ShowdownCard king = new ShowdownCard(Suit.CLUB, Rank.KING);
            ShowdownCard ace = new ShowdownCard(Suit.CLUB, Rank.ACE);

            assertTrue(ace.compareTo(king) > 0);
            assertTrue(king.compareTo(queen) > 0);
            assertTrue(queen.compareTo(jack) > 0);
            assertTrue(jack.compareTo(ten) > 0);
            assertTrue(ten.compareTo(five) > 0);
            assertTrue(five.compareTo(two) > 0);
        }

        @Test
        @DisplayName("相同 Rank 不同 Suit：花色順序 CLUB < DIAMOND < HEART < SPADE")
        void sameRank_suitBreaksTie() {
            ShowdownCard clubAce = new ShowdownCard(Suit.CLUB, Rank.ACE);
            ShowdownCard diamondAce = new ShowdownCard(Suit.DIAMOND, Rank.ACE);
            ShowdownCard heartAce = new ShowdownCard(Suit.HEART, Rank.ACE);
            ShowdownCard spadeAce = new ShowdownCard(Suit.SPADE, Rank.ACE);

            assertTrue(spadeAce.compareTo(heartAce) > 0);
            assertTrue(heartAce.compareTo(diamondAce) > 0);
            assertTrue(diamondAce.compareTo(clubAce) > 0);
        }

        @Test
        @DisplayName("完全相同的牌，compareTo 應該回傳 0")
        void sameSuitAndRank_returnsZero() {
            ShowdownCard card1 = new ShowdownCard(Suit.HEART, Rank.KING);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);

            assertEquals(0, card1.compareTo(card2));
        }

        @Test
        @DisplayName("Rank 優先於 Suit：低 Suit 的高 Rank 牌 > 高 Suit 的低 Rank 牌")
        void rankTakesPrecedenceOverSuit() {
            ShowdownCard clubAce = new ShowdownCard(Suit.CLUB, Rank.ACE);      // 低花色，高點
            ShowdownCard spadeTwo = new ShowdownCard(Suit.SPADE, Rank.TWO);    // 高花色，低點

            assertTrue(clubAce.compareTo(spadeTwo) > 0, "ACE of CLUB 應大於 TWO of SPADE");
        }
    }

    // ========== toString 測試 ==========

    @Nested
    @DisplayName("toString — 卡牌字串表示")
    class ToStringTest {

        @Test
        @DisplayName("toString 應包含花色符號和點數")
        void toStringContainsSuitAndRank() {
            ShowdownCard card = new ShowdownCard(Suit.SPADE, Rank.ACE);
            assertEquals("♠ A", card.toString());
        }

        @Test
        @DisplayName("各種卡牌的 toString 格式正確")
        void variousCardsFormattedCorrectly() {
            assertEquals("♣ 2", new ShowdownCard(Suit.CLUB, Rank.TWO).toString());
            assertEquals("♦ 10", new ShowdownCard(Suit.DIAMOND, Rank.TEN).toString());
            assertEquals("♥ J", new ShowdownCard(Suit.HEART, Rank.JACK).toString());
            assertEquals("♠ K", new ShowdownCard(Suit.SPADE, Rank.KING).toString());
        }
    }

    // ========== Rank enum 測試 ==========

    @Nested
    @DisplayName("Rank enum 測試")
    class RankTest {

        @Test
        @DisplayName("Rank 應有 13 個值（2 到 A）")
        void rankHas13Values() {
            assertEquals(13, Rank.values().length);
        }

        @Test
        @DisplayName("Rank displayName 正確")
        void rankDisplayNames() {
            assertEquals("2", Rank.TWO.getDisplayName());
            assertEquals("J", Rank.JACK.getDisplayName());
            assertEquals("Q", Rank.QUEEN.getDisplayName());
            assertEquals("K", Rank.KING.getDisplayName());
            assertEquals("A", Rank.ACE.getDisplayName());
        }
    }

    // ========== Suit enum 測試 ==========

    @Nested
    @DisplayName("Suit enum 測試")
    class SuitTest {

        @Test
        @DisplayName("Suit 應有 4 個值")
        void suitHas4Values() {
            assertEquals(4, Suit.values().length);
        }

        @Test
        @DisplayName("Suit displayName 正確")
        void suitDisplayNames() {
            assertEquals("♣", Suit.CLUB.getDisplayName());
            assertEquals("♦", Suit.DIAMOND.getDisplayName());
            assertEquals("♥", Suit.HEART.getDisplayName());
            assertEquals("♠", Suit.SPADE.getDisplayName());
        }
    }
}

