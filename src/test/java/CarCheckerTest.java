import hu.nye.config.GameConfig;
import hu.nye.model.MapVO;
import hu.nye.service.CarMover;
import hu.nye.service.map.MapReader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarCheckerTest {

    static MapVO map;

    @BeforeAll
    public static void readMap(){
        GameConfig config = GameConfig.getInstance();
        int numberOfColumns = config.getNumberOfColumns();
        int numberOfRows = config.getNumberOfRows();

        map = new MapVO(
                MapVO.builder()
                        .withNumberOfColumns(numberOfColumns)
                        .withNumberOfRows(numberOfRows)
                        .withMap(MapReader.readMap("testMap.txt"))
        );
    }

    @Test
    void isCarOnTileThatIsCar() {
        boolean result = CarMover.isCar(map.getMap(), 2,2);

        assertTrue(result);
    }

    @Test
    void isCarOnTileThatIsNotCar() {
        boolean result = CarMover.isCar(map.getMap(), 1,2);

        assertFalse(result);
    }
}
