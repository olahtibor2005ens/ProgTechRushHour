package hu.nye;

import hu.nye.model.MapVO;
import hu.nye.service.map.MapReader;

public final class TestMaps {
    private TestMaps() {
    }

    public static MapVO defaultMap() {
        return MapReader.readMap("testMap.txt");
    }
}
