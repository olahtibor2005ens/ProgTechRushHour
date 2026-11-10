package hu.nye.model;

public enum MapTileIDs {
    EMPTY("."),     //0
    WALL("⍁"),      //1
    PLAYER("P"),    //2
    AI("A"),        //3
    EXIT("#"),      //4
    HORIZONTAL("H"),//5
    VERTICAL("V");  //6

    private final String display;

    private MapTileIDs(String display){
        this.display = display;
    }

    public String getDisplay() {
        return display;
    }
}
