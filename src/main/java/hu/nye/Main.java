package hu.nye;

import hu.nye.model.MapVO;
import hu.nye.service.CarMover;
import hu.nye.service.map.MapPrinter;
import hu.nye.service.map.MapReader;

public class Main {
    public static void main(String[] args) {

        // TODO load map and start game loop

        MapVO map1 = MapReader.readMap("testMap.txt");

        System.out.println(MapPrinter.printMap(map1.getMap()));

        CarMover.moveCar(map1, 8, 8, 2);

        System.out.println(MapPrinter.printMap(map1.getMap()));

    }
}