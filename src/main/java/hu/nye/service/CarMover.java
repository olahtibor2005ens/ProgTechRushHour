package hu.nye.service;


import hu.nye.model.MapTileIDs;

import java.util.*;

public class CarMover {
    /**
     * Checks if tile at given coordinates is a car.
     */
    public static boolean isCar(int[][] map, int x, int y){
        int selectedTile = map[x][y];
        MapTileIDs[] cars = MapTileIDs.getCars();
        List<Integer> listOfCarIds = new ArrayList<>();

        for (MapTileIDs m : cars){
            listOfCarIds.add(m.getId());
        }

        return listOfCarIds.contains(selectedTile);
    }
}
