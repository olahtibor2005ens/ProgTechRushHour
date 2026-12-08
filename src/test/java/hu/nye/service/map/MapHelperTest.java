package hu.nye.service.map;

import hu.nye.TestMaps;
import hu.nye.model.CarVO;
import hu.nye.model.MapVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

public class MapHelperTest {
    private MapVO mapObject;

    @BeforeEach
    void getMap(){
        mapObject = TestMaps.defaultMap();
    }

    @Test
    void testGetCarEmpty() {
        CarVO result = MapHelper.getCar(mapObject, 1, 1);

        assertNull(result);
    }


}
