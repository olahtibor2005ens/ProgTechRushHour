package hu.nye.service.map;

import hu.nye.Main;

import java.io.*;
import java.util.Arrays;

public class MapReader {
    public static int[][] readMap(String path){
        try{
            InputStream file = MapReader.class.getClassLoader().getResourceAsStream(path);
            BufferedReader br = new BufferedReader(new InputStreamReader(file));
            String size = br.readLine();
            String[] sizeSplit = size.split("x");
            int numberOfRows = Integer.parseInt(sizeSplit[0]);
            int numberOfColumns = Integer.parseInt(sizeSplit[1]);

            int[][] map = new int[numberOfRows][numberOfColumns];

            String line;
            int rowIndex = 0;
            while((line = br.readLine()) != null){
                String[] lineSplit = line.split(" ");
                for (int i = 0; i < lineSplit.length; i++) {
                    map[rowIndex][i] = Integer.parseInt(lineSplit[i]);
                }
                rowIndex++;
            }

            return map;
        }catch (IOException | NullPointerException e){
            System.err.println("File not found!");
            return MapCreator.createMap(10,10);
        }catch (Exception e){
            System.err.println("Invalid File!");
            System.err.println(e);
            return MapCreator.createMap(10,10);
        }
    }
}
