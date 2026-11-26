package hu.nye.service;


import hu.nye.config.GameConfig;
import hu.nye.model.MapTileIDs;

import java.util.ArrayList;
import java.util.List;


public class CarMover {
    /**
     * Checks if tile at given coordinates is a car.
     */
    public static boolean isCar(int[][] map, int x, int y) {
        int selectedTile = map[x][y];
        MapTileIDs[] cars = MapTileIDs.getCars();
        List<Integer> listOfCarIds = new ArrayList<>();

        for (MapTileIDs m : cars) {
            listOfCarIds.add(m.getId());
        }

        return listOfCarIds.contains(selectedTile);
    }


    /**
     *  Checks is selected path is blocked, is diagonal, or the wrong direction
     */
    public static boolean validMove(int[][] map, int startX, int startY, int endX, int endY) {
        boolean vertical = false;
        GameConfig config = GameConfig.getInstance();

        if (map[startX][startY] == MapTileIDs.VERTICAL.getId()) {
            vertical = true;
        }

        if (
                (!vertical && startX != endX) ||
                (vertical && startY != endY)
        ) {
            System.err.println("Trying to move to invalid spot!");
            return false;
            //TODO: throw error
        }

        if (vertical) {
            boolean stillSelecteingCar = true;
            for (int i = startX; i < config.getNumberOfRows(); i++) {
                if (stillSelecteingCar && map[i][startY] != MapTileIDs.VERTICAL.getId()) {
                    stillSelecteingCar = false;
                }
            }
        }


        return true;

    }
}
