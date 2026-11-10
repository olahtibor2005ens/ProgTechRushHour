package hu.nye.service.map;

import hu.nye.config.GameConfig;
import hu.nye.model.MapTileIDs;

public class MapPrinter {

    public static String printMap(int[][] map){
        String result = "\t";
        GameConfig config = GameConfig.getInstance();

        for (int i = 0; i < config.getNumberOfColumns(); i++) {
            result = result.concat(" " + Character.toString('a'+i) + " ");
        }

        result = result.concat("\n");

        for (int i = 0; i < config.getNumberOfRows(); i++) {
            result = result.concat((i+1) + ".\t");
            for (int j = 0; j < config.getNumberOfColumns(); j++) {
                switch (map[i][j]){
                    case 0:
                        result = result.concat(" " + MapTileIDs.EMPTY.getDisplay() + " ");
                        break;
                    case 1:
                        result = result.concat(" " + MapTileIDs.WALL.getDisplay() + " ");
                        break;
                    case 2:
                        result = result.concat(" " + MapTileIDs.PLAYER.getDisplay() + " ");
                        break;
                    case 3:
                        result = result.concat(" " + MapTileIDs.AI.getDisplay() + " ");
                        break;
                    case 4:
                        result = result.concat(" " + MapTileIDs.EXIT.getDisplay() + " ");
                        break;
                    case 5:
                        result = result.concat(" " + MapTileIDs.HORIZONTAL.getDisplay() + " ");
                        break;
                    case 6:
                        result = result.concat(" " + MapTileIDs.VERTICAL.getDisplay() + " ");
                        break;
                }
            }
            result = result.concat("\n");
        }

        return result;
    }
}
