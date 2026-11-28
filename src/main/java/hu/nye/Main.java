package hu.nye;

import hu.nye.model.MapVO;
import hu.nye.service.CarMover;
import hu.nye.service.map.MapPrinter;
import hu.nye.service.map.MapReader;

public class Main {
    public static void main(String[] args) {

        MapVO map1 = MapReader.readMap("testMap.txt");

        System.out.println(MapPrinter.printMap(map1.getMap()));

        CarMover.moveCar(map1, 5, 3, 4, 3);

        System.out.println(MapPrinter.printMap(map1.getMap()));

    }
}