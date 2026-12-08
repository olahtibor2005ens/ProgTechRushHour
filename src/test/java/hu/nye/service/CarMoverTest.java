package hu.nye.service;

import hu.nye.TestMaps;
import hu.nye.model.MapVO;
import hu.nye.service.map.MapHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarMoverTest {
    
    private MapVO mapObject;
    
    @BeforeEach
    void getMap(){
        mapObject = TestMaps.defaultMap();
    }

    @Test
    void testMoveValidatorSelectEmptyTile() {
        boolean result = CarMover.validMove(mapObject, 1,1,1, false);

        assertFalse(result);
    }


    @Test
    void testMoveValidatorMoveCarBlocked() {
        boolean result = CarMover.validMove(mapObject, 5,3,-2, false);

        assertFalse(result);
    }

    @Test
    void testMoveValidatorMoveCarOutOfBounds() {
        boolean result = CarMover.validMove(mapObject, 8,8,2, false);

        assertFalse(result);
    }

    @Test
    void testMoveValidatorValidMove() {
        boolean result = CarMover.validMove(mapObject, 4,5,-2, false);

        assertTrue(result);
    }

    @Test
    void testPlayerTryingToSelectAICar() {
        boolean result = CarMover.validMove(mapObject, 7,6,-2, false);

        assertFalse(result);
    }

    @Test
    void testAITryingToSelectPlayerCar() {
        boolean result = CarMover.validMove(mapObject, 2,2,2, true);

        assertFalse(result);
    }

    @Test
    void testUnsuccessfulMove() {
        int[][] beforeMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());
        
        CarMover.moveCar(mapObject, 5,3,-2, false);

        int[][] afterMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());

        assertTrue(Arrays.deepEquals(beforeMap, afterMap));
    }

    @Test
    void testSuccessfulMove() {
        int[][] beforeMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());

        CarMover.moveCar(mapObject, 4,5,-2, false);

        int[][] afterMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());

        assertFalse(Arrays.deepEquals(beforeMap, afterMap));
    }
}
