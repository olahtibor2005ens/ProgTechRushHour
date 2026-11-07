package hu.nye.model;

public enum MapTileIDs {
    EMPTY("."),
    WALL("⍁");

    private final String display;

    private MapTileIDs(String display){
        this.display = display;
    }

    public String getDisplay() {
        return display;
    }
}
