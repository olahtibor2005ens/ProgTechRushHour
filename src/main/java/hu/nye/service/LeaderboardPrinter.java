package hu.nye.service;


import java.util.Map;
import java.util.TreeMap;

public class LeaderboardPrinter {
    public static String printLeaderboard(TreeMap<String, Integer> leaderboard) {
        String result = "";

        result = result.concat("+---------Leaderboards---------+---+\n");
        for (Map.Entry<String, Integer> e : leaderboard.entrySet()) {
            result = result.concat("|");

            result = result.concat(e.getKey());

            for (int i = e.getKey().length(); i < 30; i++) {
                result = result.concat(" ");
            }
            result = result.concat("|");

            String score = String.valueOf(e.getValue());

            for (int i = score.length(); i < 3; i++) {
                result = result.concat(" ");
            }

            result = result.concat(score);

            result = result.concat("|\n");

            result = result.concat("+------------------------------+---+\n");
        }

        return result;
    }
}
