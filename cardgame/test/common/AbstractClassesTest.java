package common;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import showdown.card.Rank;
import showdown.card.ShowdownCard;
import showdown.card.Suit;
import showdown.game.ShowdownDeck;
import showdown.player.ShowdownAiPlayer;
import showdown.player.ShowdownHand;
import uno.card.Color;
import uno.card.UnoCard;
import uno.game.UnoDeck;
import uno.player.UnoAiPlayer;
import uno.player.UnoHand;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Common 抽象類別測試 — 透過具體子類驗證")
class AbstractClassesTest {

    // ========== AbstractCard 泛型 ==========

    @Nested
    @DisplayName("AbstractCard 泛型正確性")
    class AbstractCardTest {

        @Test
        @DisplayName("ShowdownCard 的 compareTo 參數是 ShowdownCard 而非 AbstractCard")
        void showdownCard_compareToTypeSafe() {
            ShowdownCard card1 = new ShowdownCard(Suit.SPADE, Rank.ACE);
            ShowdownCard card2 = new ShowdownCard(Suit.HEART, Rank.KING);

            // 編譯期就能確認參數型別，不需要轉型
            int result = card1.compareTo(card2);
            assertTrue(result > 0);
        }

        @Test
        @DisplayName("UnoCard 的 compareTo 參數是 UnoCard 而非 AbstractCard")
        void unoCard_compareToTypeSafe() {
            UnoCard card1 = new UnoCard(Color.RED, 5);
            UnoCard card2 = new UnoCard(Color.BLUE, 3);

            int result = card1.compareTo(card2);
            assertTrue(result > 0); // RED > BLUE in enum order
        }

        @Test
        @DisplayName("Comparable 介面的泛型綁定正確")
        void comparableInterfaceGenericBinding() {
            ShowdownCard card = new ShowdownCard(Suit.SPADE, Rank.ACE);
            assertInstanceOf(Comparable.class, card);

            UnoCard unoCard = new UnoCard(Color.RED, 5);
            assertInstanceOf(Comparable.class, unoCard);
        }
    }

    // ========== AbstractDeck 泛型 ==========

    @Nested
    @DisplayName("AbstractDeck 泛型正確性")
    class AbstractDeckTest {

        @Test
        @DisplayName("ShowdownDeck.drawCard() 直接回傳 ShowdownCard，不需轉型")
        void showdownDeck_drawCardReturnsShowdownCard() {
            ShowdownDeck deck = new ShowdownDeck();
            ShowdownCard card = deck.drawCard(); // 編譯期就是 ShowdownCard
            assertNotNull(card);
            assertInstanceOf(ShowdownCard.class, card);
        }

        @Test
        @DisplayName("UnoDeck.drawCard() 直接回傳 UnoCard，不需轉型")
        void unoDeck_drawCardReturnsUnoCard() {
            UnoDeck deck = new UnoDeck();
            UnoCard card = deck.drawCard(); // 編譯期就是 UnoCard
            assertNotNull(card);
            assertInstanceOf(UnoCard.class, card);
        }
    }

    // ========== AbstractHand 泛型 ==========

    @Nested
    @DisplayName("AbstractHand 泛型正確性")
    class AbstractHandTest {

        @Test
        @DisplayName("ShowdownHand.getCard() 直接回傳 ShowdownCard，不需轉型")
        void showdownHand_getCardReturnsShowdownCard() {
            ShowdownHand hand = new ShowdownHand();
            ShowdownCard card = new ShowdownCard(Suit.SPADE, Rank.ACE);
            hand.addCard(card);

            ShowdownCard retrieved = hand.getCard(0); // 編譯期就是 ShowdownCard
            assertEquals(card, retrieved);
        }

        @Test
        @DisplayName("UnoHand.getCard() 直接回傳 UnoCard，不需轉型")
        void unoHand_getCardReturnsUnoCard() {
            UnoHand hand = new UnoHand();
            UnoCard card = new UnoCard(Color.RED, 5);
            hand.addCard(card);

            UnoCard retrieved = hand.getCard(0); // 編譯期就是 UnoCard
            assertEquals(card, retrieved);
        }

        @Test
        @DisplayName("getCards() 回傳正確泛型的 List")
        void getCardsReturnsTypedList() {
            ShowdownHand hand = new ShowdownHand();
            hand.addCard(new ShowdownCard(Suit.SPADE, Rank.ACE));

            java.util.List<ShowdownCard> cards = hand.getCards(); // 不需轉型
            assertEquals(1, cards.size());
        }
    }

    // ========== AbstractPlayer 泛型 ==========

    @Nested
    @DisplayName("AbstractPlayer 泛型正確性")
    class AbstractPlayerTest {

        @Test
        @DisplayName("ShowdownAiPlayer.getHand() 直接回傳 ShowdownHand，不需轉型")
        void showdownPlayer_getHandReturnsShowdownHand() {
            ShowdownAiPlayer player = new ShowdownAiPlayer();
            ShowdownHand hand = player.getHand(); // 編譯期就是 ShowdownHand
            assertNotNull(hand);
        }

        @Test
        @DisplayName("UnoAiPlayer.getHand() 直接回傳 UnoHand，不需轉型")
        void unoPlayer_getHandReturnsUnoHand() {
            UnoAiPlayer player = new UnoAiPlayer();
            UnoHand hand = player.getHand(); // 編譯期就是 UnoHand
            assertNotNull(hand);
        }

        @Test
        @DisplayName("ShowdownPlayer.gainCard() 參數是 ShowdownCard，型別安全")
        void showdownPlayer_gainCardTypeSafe() {
            ShowdownAiPlayer player = new ShowdownAiPlayer();
            ShowdownCard card = new ShowdownCard(Suit.SPADE, Rank.ACE);
            player.gainCard(card); // 編譯期就確認參數型別
            assertEquals(1, player.getHand().size());
        }

        @Test
        @DisplayName("UnoPlayer.gainCard() 參數是 UnoCard，型別安全")
        void unoPlayer_gainCardTypeSafe() {
            UnoAiPlayer player = new UnoAiPlayer();
            UnoCard card = new UnoCard(Color.RED, 5);
            player.gainCard(card); // 編譯期就確認參數型別
            assertEquals(1, player.getHand().size());
        }

        @Test
        @DisplayName("setHand 接受正確泛型的 Hand")
        void setHandAcceptsCorrectType() {
            ShowdownAiPlayer player = new ShowdownAiPlayer();
            ShowdownHand newHand = new ShowdownHand();
            newHand.addCard(new ShowdownCard(Suit.HEART, Rank.QUEEN));

            player.setHand(newHand); // 編譯期確認型別
            assertSame(newHand, player.getHand());
            assertEquals(1, player.getHand().size());
        }
    }

    // ========== readIntInput 共用方法 ==========

    @Nested
    @DisplayName("readIntInput 共用方法")
    class ReadIntInputTest {

        @Test
        @DisplayName("合法輸入直接回傳")
        void validInput_returnsValue() {
            java.util.Scanner scanner = new java.util.Scanner(new java.io.ByteArrayInputStream("3\n".getBytes()));
            int result = AbstractPlayer.readIntInput(scanner, 1, 5);
            assertEquals(3, result);
        }

        @Test
        @DisplayName("輸入等於 min 時回傳 min")
        void inputEqualsMin() {
            java.util.Scanner scanner = new java.util.Scanner(new java.io.ByteArrayInputStream("1\n".getBytes()));
            int result = AbstractPlayer.readIntInput(scanner, 1, 10);
            assertEquals(1, result);
        }

        @Test
        @DisplayName("輸入等於 max 時回傳 max")
        void inputEqualsMax() {
            java.util.Scanner scanner = new java.util.Scanner(new java.io.ByteArrayInputStream("10\n".getBytes()));
            int result = AbstractPlayer.readIntInput(scanner, 1, 10);
            assertEquals(10, result);
        }

        @Test
        @DisplayName("無效輸入後再輸入合法值")
        void invalidThenValid() {
            java.util.Scanner scanner = new java.util.Scanner(
                    new java.io.ByteArrayInputStream("abc\n0\n3\n".getBytes()));
            int result = AbstractPlayer.readIntInput(scanner, 1, 5);
            assertEquals(3, result);
        }

        @Test
        @DisplayName("超出範圍後再輸入合法值")
        void outOfRangeThenValid() {
            java.util.Scanner scanner = new java.util.Scanner(
                    new java.io.ByteArrayInputStream("99\n-1\n5\n".getBytes()));
            int result = AbstractPlayer.readIntInput(scanner, 1, 5);
            assertEquals(5, result);
        }
    }

    // ========== nameHimself 共用命名 ==========

    @Nested
    @DisplayName("nameHimself 共用命名邏輯")
    class NameHimselfTest {

        @Test
        @DisplayName("AI 玩家（無 scanner）使用 AI 命名")
        void aiPlayer_usesAiNaming() {
            ShowdownAiPlayer aiPlayer = new ShowdownAiPlayer();
            aiPlayer.nameHimself(3);
            assertEquals("AI Player - P3", aiPlayer.getName());
        }

        @Test
        @DisplayName("UNO AI 玩家也使用相同的 AI 命名邏輯")
        void unoAiPlayer_usesAiNaming() {
            UnoAiPlayer aiPlayer = new UnoAiPlayer();
            aiPlayer.nameHimself(2);
            assertEquals("AI Player - P2", aiPlayer.getName());
        }

        @Test
        @DisplayName("不同遊戲的 AI 玩家命名格式一致")
        void aiNamingConsistentAcrossGames() {
            ShowdownAiPlayer showdownAi = new ShowdownAiPlayer();
            UnoAiPlayer unoAi = new UnoAiPlayer();

            showdownAi.nameHimself(1);
            unoAi.nameHimself(1);

            assertEquals(showdownAi.getName(), unoAi.getName());
        }
    }
}



