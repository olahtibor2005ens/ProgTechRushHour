package hu.nye.service;


import hu.nye.config.GameConfig;
import hu.nye.model.CarVO;
import hu.nye.model.MapVO;
import hu.nye.service.map.MapHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class CarMover {

    private static final Logger LOGGER = LoggerFactory.getLogger(CarMover.class.getName());
    private static final GameConfig CONFIG = GameConfig.getInstance();

    /**
     *  Checks is selected path is blocked, is diagonal, or the wrong direction
     */
    public static boolean validMove(MapVO map, int startR, int startC, int distance) {

        CarVO selectedCar = MapHelper.getCar(map, startR, startC);

        if (selectedCar == null) {
            System.out.println("No car selected!");
            LOGGER.info("Attempted to select empty tile");
            return false;
        }


        if (!selectedCar.isVertical()) {

            if (selectedCar.getPosC() + distance < 0 ||
                    selectedCar.getPosC() + distance >= map.getNumberOfColumns() - 1) {
                System.out.println(CONFIG.getWrongColorCode() +
                        "Attempted to move car out of bounds!"
                        + CONFIG.getResetColorCode());
                LOGGER.info("Attempted to move car out of bounds!");
                return false;
            }

            int endC = selectedCar.getPosC() + distance;
            for (int i = Math.min(selectedCar.getPosC(), endC);
                 i <= Math.max(selectedCar.getPosC(), endC); i++) {
                if (MapHelper.getCar(map, startR, i) != null && MapHelper.getCar(map, startR, i) != selectedCar) {
                    System.out.printf("%sPath blocked at: (%d;%d)%s\n",
                            CONFIG.getWrongColorCode(), startR, i, CONFIG.getResetColorCode());
                    LOGGER.info("Path blocked at: ({};{})\n", startR, i);
                    return false;
                }
            }
        } else {

            if (selectedCar.getPosR() + distance < 0 ||
                    selectedCar.getPosR() + distance >= map.getNumberOfRows() - 1) {
                System.out.println(CONFIG.getWrongColorCode() +
                        "Attempted to move car out of bounds!"
                        + CONFIG.getResetColorCode());
                LOGGER.info("Attempted to move car out of bounds!");
                return false;
            }

            int endR = selectedCar.getPosR() + distance;
            for (int i = Math.min(selectedCar.getPosR(), endR);
                 i <= Math.max(selectedCar.getPosR(), endR); i++) {
                if (MapHelper.getCar(map, i, startC) != null && MapHelper.getCar(map, i, startC) != selectedCar) {
                    System.out.printf("%sPath blocked at: (%d;%d)%s\n",
                            CONFIG.getWrongColorCode(), i, startC, CONFIG.getResetColorCode());
                    LOGGER.info("Path blocked at: ({};{})\n", i, startC);
                    return false;
                }
            }
        }
        return true;
    }

    public static void moveCar(MapVO map, int startR, int startC, int distance) {
        if (validMove(map, startR, startC, distance)) {
            CarVO selectedCar = MapHelper.getCar(map, startR, startC);

            assert selectedCar != null;
            if (selectedCar.isVertical()) {
                selectedCar.setPosR(selectedCar.getPosR() + distance);
            } else {
                selectedCar.setPosC(selectedCar.getPosC() + distance);
            }

            MapHelper.bakeMap(map);
        }
    }
}
