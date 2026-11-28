package hu.nye.service.map;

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

    public static MapVO readMap(String path) {
        try {
            InputStream file = MapReader.class.getClassLoader().getResourceAsStream(path);
            BufferedReader br = new BufferedReader(new InputStreamReader(file));
            String size = br.readLine();
            String[] sizeSplit = size.split("x");
            int numberOfRows = Integer.parseInt(sizeSplit[0]);
            int numberOfColumns = Integer.parseInt(sizeSplit[1]);

            int[][] map = new int[numberOfRows][numberOfColumns];
            List<CarVO> carList = new ArrayList<>();

            String line1 = br.readLine();
            String line2 = br.readLine();
            int rowIndex = 0;
            while (line1 != null) {
                String[] line1Split = line1.split(" ");
                for (int i = 0; i < line1Split.length; i++) {
                    if (line1Split[i].equals("H")) {
                        carList.add(new CarVO(CarVO.builder()
                                .withPosR(rowIndex)
                                .withPosC(i)
                                .withVertical(false)
                                .withLength(Integer.parseInt(line1Split[i + 1]))
                                .withType(1))
                        );
                        line1Split[i + 1] = String.valueOf(MapTileIDs.EMPTY.getId());
                    } else if (line1Split[i].equals("V")) {
                        String[] line2Split = line2.split(" ");
                        carList.add(new CarVO(CarVO.builder()
                                .withPosR(rowIndex)
                                .withPosC(i)
                                .withVertical(true)
                                .withLength(Integer.parseInt(line2Split[i]))
                                .withType(1))
                        );
                        line2Split[i] = String.valueOf(MapTileIDs.EMPTY.getId());
                    } else if (line1Split[i].equals("P")) {
                        carList.add(new CarVO(CarVO.builder()
                                .withPosR(rowIndex)
                                .withPosC(i)
                                .withVertical(false)
                                .withLength(Integer.parseInt(line1Split[i + 1]))
                                .withType(2))
                        );
                        line1Split[i + 1] = String.valueOf(MapTileIDs.EMPTY.getId());
                    } else if (line1Split[i].equals("A")) {
                        carList.add(new CarVO(CarVO.builder()
                                .withPosR(rowIndex)
                                .withPosC(i)
                                .withVertical(false)
                                .withLength(Integer.parseInt(line1Split[i + 1]))
                                .withType(3))
                        );
                        line1Split[i + 1] = String.valueOf(MapTileIDs.EMPTY.getId());
                    } else if (line1Split[i].equals("E")) {
                        map[rowIndex][i] = MapTileIDs.EXIT.getId();
                    } else if (Integer.parseInt(line1Split[i]) <= 1) {
                        map[rowIndex][i] = Integer.parseInt(line1Split[i]);
                    }
                }
                rowIndex++;
                line1 = line2;
                line2 = br.readLine();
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
        } catch (IOException | NullPointerException e) {
            LOGGER.error("Map file {} does not exist!", path);
            System.err.println("File not found! (Loading default map!)");
            return MapReader.readMap("testMap.txt");
        } catch (Exception e) {
            LOGGER.error("Map file {} is invalid!", path);
            System.err.println("Invalid File! (Loading default map!)");
            return MapReader.readMap("testMap.txt");
        }
    }
}
