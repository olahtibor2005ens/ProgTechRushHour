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
    public static boolean validMove(MapVO map, int startR, int startC, int distance, boolean isAI) {

        CarVO selectedCar = MapHelper.getCar(map, startR, startC);

        if (distance == 0) {
            if (!isAI) System.out.println(CONFIG.getWrongColorCode() +
                    "Distance cannot be 0!"
                    + CONFIG.getResetColorCode());
            LOGGER.info("{} attempted to idle", (isAI) ? "AI" : "Player");
            return false;
        }

        if (selectedCar == null) {
            if (!isAI) System.out.println(CONFIG.getWrongColorCode() + "No car selected!" + CONFIG.getResetColorCode());
            LOGGER.info("{} attempted to select empty tile", (isAI) ? "AI" : "Player");
            return false;
        }

        if ((selectedCar.getType() == 2 && isAI) || (selectedCar.getType() == 3 && !isAI)) {
            if (!isAI) System.out.println(CONFIG.getWrongColorCode() +
                    "Cannot move the opponent's car!"
                    + CONFIG.getResetColorCode());
            LOGGER.info("{} attempted to move the opponent's car", (isAI) ? "AI" : "Player");
            return false;
        }


        if (!selectedCar.isVertical()) {

            int endC = (distance > 0) ? selectedCar.getEndPosC() + distance : selectedCar.getPosC() + distance;

            if (endC < 1 ||
                    endC >= map.getNumberOfColumns() - 1) {
                if (!isAI) System.out.println(CONFIG.getWrongColorCode() +
                        "Attempted to move car out of bounds!"
                        + CONFIG.getResetColorCode());
                LOGGER.info("{} attempted to move car out of bounds!", (isAI) ? "AI" : "Player");
                return false;
            }


            for (int i = Math.min(selectedCar.getPosC(), endC);
                 i <= Math.max(selectedCar.getPosC(), endC); i++) {
                if (MapHelper.getCar(map, startR, i) != null && MapHelper.getCar(map, startR, i) != selectedCar) {
                    if (!isAI) System.out.printf("%sPath blocked at: (%d;%d)%s\n",
                            CONFIG.getWrongColorCode(), startR, i, CONFIG.getResetColorCode());
                    LOGGER.info("{} path blocked at: ({};{})", (isAI) ? "AI's" : "Player's", startR, i);
                    return false;
                }
            }
        } else {

            int endR = (distance > 0) ? selectedCar.getEndPosR() + distance : selectedCar.getPosR() + distance;

            if (endR < 1 ||
                    endR >= map.getNumberOfRows() - 1) {
                if (!isAI) System.out.println(CONFIG.getWrongColorCode() +
                        "Attempted to move car out of bounds!"
                        + CONFIG.getResetColorCode());
                LOGGER.info("{} attempted to move car out of bounds!", (isAI) ? "AI" : "Player");
                return false;
            }


            for (int i = Math.min(selectedCar.getPosR(), endR);
                 i <= Math.max(selectedCar.getPosR(), endR); i++) {
                if (MapHelper.getCar(map, i, startC) != null && MapHelper.getCar(map, i, startC) != selectedCar) {
                    if (!isAI) System.out.printf("%sPath blocked at: (%d;%d)%s\n",
                            CONFIG.getWrongColorCode(), i, startC, CONFIG.getResetColorCode());
                    LOGGER.info("{} path blocked at: ({};{})", (isAI) ? "AI's" : "Player's", i, startC);
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean moveCar(MapVO map, int startR, int startC, int distance, boolean isAI) {
        boolean isValidMove = validMove(map, startR, startC, distance, isAI);
        if (isValidMove) {
            CarVO selectedCar = MapHelper.getCar(map, startR, startC);

            assert selectedCar != null;
            if (selectedCar.isVertical()) {
                selectedCar.setPosR(selectedCar.getPosR() + distance);
            } else {
                selectedCar.setPosC(selectedCar.getPosC() + distance);
            }

            MapHelper.bakeMap(map);
        }

        return isValidMove;
    }
}
