package hu.nye.config;

public final class GameConfig {
    private static class Holder {
        private static final GameConfig INSTANCE = new GameConfig();
    }

    private final int numberOfRows = 10;
    private final int numberOfColumns = 10;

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

}
