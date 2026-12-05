package hu.nye.service.map;

import hu.nye.config.GameConfig;
import hu.nye.model.CarVO;
import hu.nye.model.MapTileIDs;
import hu.nye.model.MapVO;
import hu.nye.service.exceptions.MapFileContainsOverlappingCarsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MapReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(MapReader.class.getName());

    private static final GameConfig CONFIG = GameConfig.getInstance();

    public static MapVO readMap(String path) {
        try {
            InputStream file = MapReader.class.getClassLoader().getResourceAsStream(path);
            BufferedReader br = new BufferedReader(new InputStreamReader(file));
            String line = null;

            List<String> lines = new ArrayList<>();

            while ((line = br.readLine()) != null) {
                lines.add(line);
            }

            return constructMap(lines, path);

        } catch (IOException | NullPointerException e) {
            LOGGER.error("Map file {} does not exist!", path);
            System.out.println(CONFIG.getWrongColorCode() +
                    "File not found! (Loading default map!)" +
                    CONFIG.getResetColorCode());
            return constructMap(CONFIG.getDefaultMap(), "If you see this something went horribly wrong.");
        } catch (Exception e) {
            LOGGER.error("Map file {} is invalid!", path);
            System.out.println(CONFIG.getWrongColorCode() +
                    "Invalid File! (Loading default map!)" +
                    CONFIG.getResetColorCode());
            return constructMap(CONFIG.getDefaultMap(), "If you see this something went horribly wrong.");
        }
    }

    private static MapVO constructMap(List<String> inputMap, String path) {
        String[] sizeSplit = inputMap.getFirst().split("x");
        int numberOfRows = Integer.parseInt(sizeSplit[0]);
        int numberOfColumns = Integer.parseInt(sizeSplit[1]);

        int[][] map = new int[numberOfRows][numberOfColumns];
        List<CarVO> carList = new ArrayList<>();
        for (int i = 1; i < inputMap.size(); i++) {
            String currentLine = inputMap.get(i);
            String nextLine = (i + 1 == inputMap.size()) ? null : inputMap.get(i + 1);
            String[] currentLineSplit = currentLine.split(" ");
            for (int j = 0; j < currentLineSplit.length; j++) {
                if (currentLineSplit[j].equals("H")) {
                    carList.add(new CarVO(CarVO.builder()
                            .withPosR(i - 1)
                            .withPosC(j)
                            .withVertical(false)
                            .withLength(Integer.parseInt(currentLineSplit[j + 1]))
                            .withType(1))
                    );
                    currentLineSplit[j + 1] = String.valueOf(MapTileIDs.EMPTY.getId());
                } else if (currentLineSplit[j].equals("V")) {
                    String[] nextLineSplit = nextLine.split(" ");
                    carList.add(new CarVO(CarVO.builder()
                            .withPosR(i - 1)
                            .withPosC(j)
                            .withVertical(true)
                            .withLength(Integer.parseInt(nextLineSplit[j]))
                            .withType(1))
                    );
                    nextLineSplit[j] = String.valueOf(MapTileIDs.EMPTY.getId());
                } else if (currentLineSplit[j].equals("P")) {
                    carList.add(new CarVO(CarVO.builder()
                            .withPosR(i - 1)
                            .withPosC(j)
                            .withVertical(false)
                            .withLength(Integer.parseInt(currentLineSplit[j + 1]))
                            .withType(2))
                    );
                    currentLineSplit[j + 1] = String.valueOf(MapTileIDs.EMPTY.getId());
                } else if (currentLineSplit[j].equals("A")) {
                    carList.add(new CarVO(CarVO.builder()
                            .withPosR(i - 1)
                            .withPosC(j)
                            .withVertical(false)
                            .withLength(Integer.parseInt(currentLineSplit[j + 1]))
                            .withType(3))
                    );
                    currentLineSplit[j + 1] = String.valueOf(MapTileIDs.EMPTY.getId());
                } else if (currentLineSplit[j].equals("E")) {
                    map[i - 1][j] = MapTileIDs.EXIT.getId();
                } else if (Integer.parseInt(currentLineSplit[j]) <= 1) {
                    map[i - 1][j] = Integer.parseInt(currentLineSplit[j]);
                }
            }
        }

        MapVO result = new MapVO(MapVO.builder()
                .withNumberOfColumns(numberOfColumns)
                .withNumberOfRows(numberOfRows)
                .withMap(map)
                .withCarList(carList)
        );

        if (MapHelper.doCarsOverlap(result)) {
            LOGGER.error("Map file {} contains cars that overlap!", path);
            throw new MapFileContainsOverlappingCarsException("Invalid File! (Contains overlapping cars!)");
        }

        MapHelper.bakeMap(result);

        return result;
    }
}
