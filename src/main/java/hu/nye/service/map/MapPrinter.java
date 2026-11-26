package hu.nye.service.map;

import hu.nye.config.GameConfig;
import hu.nye.model.MapTileIDs;

public class MapPrinter {

    public static String printMap(int[][] map) {
        String result = "\t   ";
        GameConfig config = GameConfig.getInstance();

        for (int i = 0; i < config.getNumberOfColumns() - 2; i++) {
            result = result.concat(" " + Character.toString('a' + i) + " ");
        }

        result = result.concat("\n");

        for (int i = 0; i < config.getNumberOfRows(); i++) {
            if (i == 0 || i == config.getNumberOfRows() - 1) {
                result = result.concat("    ");
            } else {
                result = result.concat((i) + ".\t");
            }
            for (int j = 0; j < config.getNumberOfColumns(); j++) {
                result = switch (map[i][j]) {
                    case 0 -> result.concat(" " + MapTileIDs.EMPTY.getDisplay() + " ");
                    case 1 -> result.concat(" " + MapTileIDs.WALL.getDisplay() + " ");
                    case 2 -> result.concat(" " + MapTileIDs.PLAYER.getDisplay() + " ");
                    case 3 -> result.concat(" " + MapTileIDs.AI.getDisplay() + " ");
                    case 4 -> result.concat(" " + MapTileIDs.EXIT.getDisplay() + " ");
                    case 5 -> result.concat(" " + MapTileIDs.HORIZONTAL.getDisplay() + " ");
                    case 6 -> result.concat(" " + MapTileIDs.VERTICAL.getDisplay() + " ");
                    default -> result;
                };
            }
            result = result.concat("\n");
        }

        return result;
    }
}
