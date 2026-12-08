package hu.nye.model;

import hu.nye.service.map.MapHelper;

import java.util.List;

public final class MapVO {
    private final int numberOfColumns;
    private final int numberOfRows;
    private final int[][] map;
    private final int[][] staticMap;
    List<CarVO> carList;

    public MapVO(Builder builder) {
        this.numberOfRows = builder.numberOfRows;
        this.numberOfColumns = builder.numberOfColumns;
        this.map = MapHelper.deepCopy(builder.map, numberOfRows, numberOfColumns);
        this.staticMap = MapHelper.deepCopy(builder.map, numberOfRows, numberOfColumns);
        this.carList = builder.carList;
    }



    public int getNumberOfRows() {
        return numberOfRows;
    }

    public int getNumberOfColumns() {
        return numberOfColumns;
    }

    public int[][] getMap() {
        return MapHelper.deepCopy(map, numberOfRows, numberOfColumns);
    }

    public void setMap(int[][] map) {

        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j < numberOfColumns; j++) {
                this.map[i][j] = map[i][j];
            }
        }
    }


    public List<CarVO> getCarList() {
        return carList;
    }

    public int[][] getStaticMap() {
        return staticMap;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private int numberOfColumns;
        private int numberOfRows;
        private int[][] map;
        private List<CarVO> carList;

        public Builder withNumberOfColumns(int numberOfColumns) {
            this.numberOfColumns = numberOfColumns;
            return this;
        }

        public Builder withNumberOfRows(int numberOfRows) {
            this.numberOfRows = numberOfRows;
            return this;
        }


        public Builder withMap(int[][] map) {
            this.map = map;
            return this;
        }

        public Builder withCarList(List<CarVO> carList) {
            this.carList = carList;
            return this;
        }


        public MapVO build() {
            if (numberOfRows <= 0 || numberOfColumns <= 0) {
                throw new IllegalStateException("The dimensions of the board cannot be lower than 0.");
            }

            return new MapVO(this);
        }
    }
}
