package hu.nye.model;

import java.util.List;

public final class MapVO {
    private final int numberOfColumns;
    private final int numberOfRows;
    private final int[][] map;
    List<CarVO> carList;

    public MapVO(Builder builder) {
        this.numberOfRows = builder.numberOfRows;
        this.numberOfColumns = builder.numberOfColumns;
        this.map = deepCopy(builder.map);
        this.carList = builder.carList;
    }

    public int[][] deepCopy(int[][] map){
        int[][] copy = new int[numberOfRows][];

        for (int i = 0; i < numberOfRows; i++) {
            copy[i] = new int[numberOfColumns];

            for (int j = 0; j < numberOfColumns; j++) {
                copy[i][j] = map[i][j];
            }
        }

        return copy;
    }

    public int getNumberOfRows() {
        return numberOfRows;
    }

    public int getNumberOfColumns() {
        return numberOfColumns;
    }

    public int[][] getMap() {
        return deepCopy(map);
    }


    public List<CarVO> getCarList() {
        return carList;
    }

    public static Builder builder(){
        return new Builder();
    }

    public void bakeMap(){
        for(CarVO c: carList){
            int[][] occupiedSpaces = c.getOccupiedSpaces();

            for (int i = 0; i < occupiedSpaces.length; i++) {
                map[occupiedSpaces[i][0]][occupiedSpaces[i][1]] = c.getTileID().getId();
            }
        }
    }

    public static final class Builder {
        private int numberOfColumns;
        private int numberOfRows;
        private int[][] map;
        private List<CarVO> carList;

        public Builder withNumberOfColumns(int numberOfColumns){
            this.numberOfColumns = numberOfColumns;
            return this;
        }

        public Builder withNumberOfRows(int numberOfRows){
            this.numberOfRows = numberOfRows;
            return this;
        }


        public Builder withMap(int[][] map){
            this.map = map;
            return this;
        }

        public Builder withCarList(List<CarVO> carList){
            this.carList = carList;
            return this;
        }


        public MapVO build(){
            if (numberOfRows <= 0 || numberOfColumns <= 0){
                throw new IllegalStateException("The dimensions of the board cannot be lower than 0.");
            }

            return new MapVO(this);
        }
    }
}
