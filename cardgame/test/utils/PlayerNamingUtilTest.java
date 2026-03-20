package utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PlayerNamingUtil 測試")
class PlayerNamingUtilTest {

    @Nested
    @DisplayName("namingForAI — AI 命名")
    class NamingForAITest {

        @Test
        @DisplayName("AI 玩家名稱應包含 index")
        void aiNameContainsIndex() {
            String name = PlayerNamingUtil.namingForAI(1);
            assertEquals("AI Player - P1", name);
        }

        @Test
        @DisplayName("不同 index 產生不同名稱")
        void differentIndexesDifferentNames() {
            String name1 = PlayerNamingUtil.namingForAI(1);
            String name2 = PlayerNamingUtil.namingForAI(2);
            assertNotEquals(name1, name2);
        }

        @Test
        @DisplayName("格式正確: AI Player - Pn")
        void formatIsCorrect() {
            assertEquals("AI Player - P3", PlayerNamingUtil.namingForAI(3));
            assertEquals("AI Player - P10", PlayerNamingUtil.namingForAI(10));
        }
    }

    @Nested
    @DisplayName("namingForHuman — 人類玩家命名")
    class NamingForHumanTest {

        @Test
        @DisplayName("正常輸入名稱")
        void normalInput() {
            Scanner scanner = new Scanner(new ByteArrayInputStream("Alice\n".getBytes()));
            String name = PlayerNamingUtil.namingForHuman(1, scanner);
            assertEquals("Alice", name);
        }

        @Test
        @DisplayName("去除前後空白")
        void trimWhitespace() {
            Scanner scanner = new Scanner(new ByteArrayInputStream("  Bob  \n".getBytes()));
            String name = PlayerNamingUtil.namingForHuman(1, scanner);
            assertEquals("Bob", name);
        }

        @Test
        @DisplayName("空輸入會要求重新輸入")
        void emptyInput_asksAgain() {
            // 第一行空白 → 重新輸入 → 第二行有名稱
            Scanner scanner = new Scanner(new ByteArrayInputStream("\nCharlie\n".getBytes()));
            String name = PlayerNamingUtil.namingForHuman(1, scanner);
            assertEquals("Charlie", name);
        }

        @Test
        @DisplayName("多個空白輸入後最終輸入正確名稱")
        void multipleEmptyInputs_eventuallySucceeds() {
            Scanner scanner = new Scanner(new ByteArrayInputStream("   \n\nDave\n".getBytes()));
            String name = PlayerNamingUtil.namingForHuman(1, scanner);
            assertEquals("Dave", name);
        }
    }
}

