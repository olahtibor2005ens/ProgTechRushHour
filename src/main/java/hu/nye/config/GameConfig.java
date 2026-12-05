package hu.nye.config;

public final class GameConfig {
    private static class Holder {
        private static final GameConfig INSTANCE = new GameConfig();
    }

    private final int numberOfRows = 10;
    private final int numberOfColumns = 10;

    private final String WRONG_MOVE_ANSI = "\u001B[31m";
    private final String RESET_ANSI = "\u001B[0m";

    private final int characterOffset = 9;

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
}
