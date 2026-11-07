package hu.nye.service.map;

public class MapCreator {
    public static int[][] createMap(int numberOfColumns, int numberOfRows){
        int[][] result = new int[numberOfRows][numberOfColumns];
        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j < numberOfColumns; j++) {
                if(i == 0 || i == numberOfRows-1 || j == 0 || j == numberOfColumns-1){
                    result[i][j] = 1;
                }else{
                    result[i][j] = 0;
                }
            }
        }
        return result;
    }
}
