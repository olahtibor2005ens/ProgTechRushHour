package hu.nye.service.map;

import hu.nye.config.GameConfig;
import hu.nye.model.MapTileIDs;

public class MapPrinter {
    public static String printMap(int[][] map){
        String result = "";
        GameConfig config = GameConfig.getInstance();

        for (int i = 0; i < config.getNumberOfRows(); i++) {
            for (int j = 0; j < config.getNumberOfColumns(); j++) {
                switch (map[i][j]){
                    case 0:
                        result = result.concat(" " + MapTileIDs.EMPTY.getDisplay() + " ");
                        break;
                    case 1:
                        result = result.concat(" " + MapTileIDs.WALL.getDisplay() + " ");
                        break;
                }
            }
            result = result.concat("\n");
        }

        return result;
    }
}
