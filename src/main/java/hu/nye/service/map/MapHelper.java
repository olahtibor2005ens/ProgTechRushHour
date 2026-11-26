package hu.nye.service.map;

import hu.nye.model.CarVO;
import hu.nye.model.MapVO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Contains static methods for manipulating maps.
 */
public class MapHelper {
    /**
     * Updates MapVO's map to include cars.
     */
    public static void bakeMap(MapVO map) {
        int[][] newMap = map.getMap();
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
}
