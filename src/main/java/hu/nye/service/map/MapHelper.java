package hu.nye.service.map;

import hu.nye.model.CarVO;
import hu.nye.model.MapTileIDs;
import hu.nye.model.MapVO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Contains static methods for manipulating maps.
 */
public class MapHelper {

    /**
     * Makes a copy of a map with a new memory address.
     */
    public static int[][] deepCopy(int[][] map, int numberOfRows, int numberOfColumns) {
        int[][] copy = new int[numberOfRows][];

        for (int i = 0; i < numberOfRows; i++) {
            copy[i] = new int[numberOfColumns];

            for (int j = 0; j < numberOfColumns; j++) {
                copy[i][j] = map[i][j];
            }
        }

        return copy;
    }

    /**
     * Updates MapVO's map to include cars.
     */
    public static void bakeMap(MapVO map) {
        int[][] newMap = deepCopy(map.getStaticMap(), map.getNumberOfRows(), map.getNumberOfColumns());
        for (CarVO c: map.getCarList()) {
            int[][] occupiedSpaces = c.getOccupiedSpaces();

            for (int i = 0; i < occupiedSpaces.length; i++) {
                newMap[occupiedSpaces[i][0]][occupiedSpaces[i][1]] = c.getTileID().getId();
            }
        }
        map.setMap(newMap);
    }

    /**
     * Returns true if there are overlapping cars on the map, returns false otherwise.
     */
    public static boolean doCarsOverlap(MapVO map) {
        List<int[]> occupiedSpaces = new ArrayList<>();

        for (CarVO c : map.getCarList()) {
            occupiedSpaces.addAll(Arrays.asList(c.getOccupiedSpaces()));
        }

        List<String> coordinates = new ArrayList<>();

        for (int[] v : occupiedSpaces) {
            String readableCoords = v[0] + ";" + v[1];
            for (String s: coordinates) {
                if (readableCoords.equals(s)) {
                    return true;
                }
            }
            coordinates.add(readableCoords);
        }

        return false;
    }

    /**
     *  Returns CarVO object at given position
     */
    public static CarVO getCar(MapVO map, int posR, int posC) {

        if (posR < 0 || posR >= map.getNumberOfRows() || posC < 0 || posC >= map.getNumberOfColumns()) {
            return null;
        }

        for (CarVO c : map.getCarList()) {
            if (posR >= c.getPosR() && posR <= c.getEndPosR()
            && posC >= c.getPosC() && posC <= c.getEndPosC()) {
                return c;
            }
        }

        return null;
    }

    /**
     *  Checks if either the player or the AI has won.
     *  1 - Player win
     *  0 - No win
     *  -1 - AI win
     */
    public static int checkWin(MapVO map) {
        int result = 0;

        int[][] mapMatrix = map.getMap();

        for (CarVO c : map.getCarList()) {
            if (c.getType() == 2) {
                if (mapMatrix[c.getPosR()][c.getPosC() - 1] == MapTileIDs.EXIT.getId() ||
                        mapMatrix[c.getPosR()][c.getEndPosC() + 1] == MapTileIDs.EXIT.getId()) {
                    result = 1;
                }
            } else if (c.getType() == 3) {
                if (mapMatrix[c.getPosR()][c.getPosC() - 1] == MapTileIDs.EXIT.getId() ||
                        mapMatrix[c.getPosR()][c.getEndPosC() + 1] == MapTileIDs.EXIT.getId()) {
                    result = -1;
                }
            }
        }
        return result;
    }
}
