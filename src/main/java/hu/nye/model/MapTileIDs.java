package hu.nye.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public enum MapTileIDs {
    EMPTY(0, "."),     //0
    WALL(1, "⍁"),      //1
    PLAYER(2, "P"),    //2
    AI(3, "A"),        //3
    EXIT(4, "#"),      //4
    HORIZONTAL(5, "H"),//5
    VERTICAL(6, "V");  //6

    private final int id;
    private final String display;

    private MapTileIDs(int id, String display)
    {
        this.id = id;
        this.display = display;
    }

    public int getId() {
        return id;
    }

    public String getDisplay() {
        return display;
    }

    /**
     *  Returns a list of MapTileID objects that are moveable by either the player or the AI.
     */
    public static MapTileIDs[] getCars(){
        List<MapTileIDs> result = new ArrayList<>();

        for (MapTileIDs m: MapTileIDs.values()){
            if(!m.equals(MapTileIDs.EXIT) && !m.equals(MapTileIDs.EMPTY) && !m.equals(MapTileIDs.WALL)){
                result.add(m);
            }
        }

        return result.toArray(new MapTileIDs[0]);
    }
}
