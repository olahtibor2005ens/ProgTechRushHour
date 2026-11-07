package hu.nye;

import hu.nye.config.GameConfig;
import hu.nye.model.MapVO;
import hu.nye.service.map.MapCreator;
import hu.nye.service.map.MapPrinter;

public class Main {
    public static void main(String[] args) {
        GameConfig config = GameConfig.getInstance();
        int numberOfColumns = config.getNumberOfColumns();
        int numberOfRows = config.getNumberOfRows();

        MapVO map1 = new MapVO(
                MapVO.builder()
                        .withNumberOfColumns(numberOfColumns)
                        .withNumberOfRows(numberOfRows)
                        .withMap(MapCreator.createMap(numberOfColumns,numberOfRows)
                        )
        );


        System.out.println(MapPrinter.printMap(map1.getMap()));

    }
}