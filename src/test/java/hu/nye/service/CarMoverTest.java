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
        boolean result = CarMover.validMove(mapObject, 1,1,1,1);

        assertFalse(result);
    }

    @Test
    void testMoveValidatorMoveCarInInvalidDirection() {
        boolean result = CarMover.validMove(mapObject, 1,6,1,1);

        assertFalse(result);
    }

    @Test
    void testMoveValidatorMoveCarBlocked() {
        boolean result = CarMover.validMove(mapObject, 1,6,5,6);

        assertFalse(result);
    }

    @Test
    void testMoveValidatorValidMove() {
        boolean result = CarMover.validMove(mapObject, 1,8,5,8);

        assertTrue(result);
    }

    @Test
    void testUnsuccessfulMove() {
        int[][] beforeMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());
        
        CarMover.moveCar(mapObject, 1,6,5,6);

        int[][] afterMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());

        assertTrue(Arrays.deepEquals(beforeMap, afterMap));
    }

    @Test
    void testSuccessfulMove() {
        int[][] beforeMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());

        CarMover.moveCar(mapObject, 1,8,5,8);

        int[][] afterMap = MapHelper.deepCopy(mapObject.getMap(),
                mapObject.getNumberOfRows(), mapObject.getNumberOfColumns());

        assertFalse(Arrays.deepEquals(beforeMap, afterMap));
    }
}
