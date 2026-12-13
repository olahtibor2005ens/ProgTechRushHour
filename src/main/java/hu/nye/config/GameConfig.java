package hu.nye.config;

import java.util.Arrays;
import java.util.List;

public final class GameConfig {
    private static class Holder {
        private static final GameConfig INSTANCE = new GameConfig();
    }

    private final int numberOfRows = 10;
    private final int numberOfColumns = 10;

    private final String WRONG_MOVE_ANSI = "\u001B[31m";
    private final String RESET_ANSI = "\u001B[0m";

    private final int characterOffset = 9;

    private final String DB_URL = "jdbc:mysql://localhost:3306/rushhour";
    private final String DB_USER = "jdbc";
    private final String DB_PASS = "123";

    private final String defaultMap =
            "10x10\n" +
            "1 1 1 1 1 1 1 1 1 1\n" +
            "1 0 0 0 0 0 V 0 V 1\n" +
            "1 0 P 2 0 0 3 0 2 E\n" +
            "1 0 H 2 0 0 0 0 0 1\n" +
            "1 0 0 0 0 H 3 0 0 1\n" +
            "1 0 0 V 0 0 0 0 0 1\n" +
            "1 0 0 3 0 H 3 0 0 1\n" +
            "E 0 0 0 0 0 A 2 V 1\n" +
            "1 0 H 3 0 0 0 0 2 1\n" +
            "1 1 1 1 1 1 1 1 1 1";

    private GameConfig() { }

    public static GameConfig getInstance() {
        return Holder.INSTANCE;
    }

    public int getNumberOfRows() {
        return numberOfRows;
    }

    public int getNumberOfColumns() {
        return numberOfColumns;
    }

    public String getWrongColorCode() {
        return WRONG_MOVE_ANSI;
    }

    public String getResetColorCode() {
        return RESET_ANSI;
    }

    public int getCharacterOffset() {
        return characterOffset;
    }

    public List<String> getDefaultMap() {
        return Arrays.asList(defaultMap.split("\n"));
    }

    public String getDB_URL() {
        return DB_URL;
    }

    public String getDB_USER() {
        return DB_USER;
    }

    public String getDB_PASS() {
        return DB_PASS;
    }
}
