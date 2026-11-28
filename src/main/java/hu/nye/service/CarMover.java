package hu.nye.service;


import hu.nye.model.CarVO;
import hu.nye.model.MapVO;
import hu.nye.service.map.MapHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class CarMover {

    private static final Logger LOGGER = LoggerFactory.getLogger(CarMover.class.getName());

    /**
     *  Checks is selected path is blocked, is diagonal, or the wrong direction
     */
    public static boolean validMove(MapVO map, int startR, int startC, int endR, int endC) {

        CarVO selectedCar = MapHelper.getCar(map, startR, startC);

        if (selectedCar == null) {
            System.err.println("No car selected!");
            LOGGER.info("Attempted to select empty tile");
            return false;
        }

        if (
                (!selectedCar.isVertical() && startR != endR) ||
                (selectedCar.isVertical() && startC != endC)
        ) {
            System.err.println("Trying to move to invalid spot!");
            LOGGER.info("Attempted to move in incorrect direction");
            return false;
        }

        if (!selectedCar.isVertical()) {
            for (int i = Math.min(selectedCar.getPosC(), endC);
                 i <= Math.max(selectedCar.getPosC(), endC); i++) {
                if (MapHelper.getCar(map, startR, i) != null && MapHelper.getCar(map, startR, i) != selectedCar) {
                    System.err.printf("Path blocked at: (%d;%d)\n", startR, i);
                    LOGGER.info("Path blocked at: ({};{})\n", startR, i);
                    return false;
                }
            }
        } else {
            for (int i = Math.min(selectedCar.getPosR(), endR);
                 i <= Math.max(selectedCar.getPosR(), endR); i++) {
                if (MapHelper.getCar(map, i, startC) != null && MapHelper.getCar(map, i, startC) != selectedCar) {
                    LOGGER.info("Path blocked at: ({};{})\n", i, startC);
                    return false;
                }
            }
        }
        return true;
    }

    public static void moveCar(MapVO map, int startR, int startC, int endR, int endC) {
        if (validMove(map, startR, startC, endR, endC)) {
            CarVO selectedCar = MapHelper.getCar(map, startR, startC);

            assert selectedCar != null;
            selectedCar.setPosC(endC);
            selectedCar.setPosR(endR);

            MapHelper.bakeMap(map);
        }
    }
}
