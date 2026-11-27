package hu.nye.service;


import hu.nye.model.CarVO;
import hu.nye.model.MapVO;
import hu.nye.service.map.MapHelper;



public class CarMover {

    /**
     *  Checks is selected path is blocked, is diagonal, or the wrong direction
     */
    public static boolean validMove(MapVO map, int startR, int startC, int endR, int endC) {

        CarVO selectedCar = MapHelper.getCar(map, startR, startC);

        if (selectedCar == null) {
            System.err.println("No car selected!");
            return false;
            //TODO: throw error
            //LOG
        }

        if (
                (!selectedCar.isVertical() && startR != endR) ||
                (selectedCar.isVertical() && startC != endC)
        ) {
            System.err.println("Trying to move to invalid spot!");
            return false;
            //TODO: throw error
            //LOG
        }

        if (!selectedCar.isVertical()) {
            for (int i = Math.min(selectedCar.getPosC(), endC);
                 i <= Math.max(selectedCar.getPosC(), endC); i++) {
                if (MapHelper.getCar(map, startR, i) != null && MapHelper.getCar(map, startR, i) != selectedCar) {
                    System.err.printf("Path blocked at: (%d;%d)\n", startR, i);
                    return false;
                    //TODO: throw error
                    //LOG
                }
            }
        } else {
            for (int i = Math.min(selectedCar.getPosR(), endR);
                 i <= Math.max(selectedCar.getPosR(), endR); i++) {
                if (MapHelper.getCar(map, i, startC) != null && MapHelper.getCar(map, i, startC) != selectedCar) {
                    System.err.printf("Path blocked at: (%d;%d)\n", i, startC);
                    return false;
                    //TODO: throw error
                    //LOG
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
