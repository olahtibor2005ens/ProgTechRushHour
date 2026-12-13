package hu.nye.service;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LeaderboardPrinterTest {

    static TreeMap<String, Integer> leaderboard;

    @BeforeAll
    static void createLeaderboard() {
        leaderboard = new TreeMap<>();
        leaderboard.put("Ensil", 500);
        leaderboard.put("Hunter", 40);
        leaderboard.put("Kris", 3);
    }

    @Test
    void testPrintLeaderboard() {
        String[] result = LeaderboardPrinter.printLeaderboard(leaderboard).split("\n");

        assertEquals("+---------Leaderboards---------+---+", result[0]);
        assertEquals("|Ensil                         |500|", result[1]);
        assertEquals("+------------------------------+---+", result[2]);
        assertEquals("|Hunter                        | 40|", result[3]);
        assertEquals("+------------------------------+---+", result[4]);
        assertEquals("|Kris                          |  3|", result[5]);
        assertEquals("+------------------------------+---+", result[6]);
    }
}
