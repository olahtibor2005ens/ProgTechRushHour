package hu.nye.model;

public class CarVO {
    private int posX;
    private int posY;
    private final int length;
    private final boolean vertical;
    /**
     * 1 - neutral
     * 2 - player
     * 3 - AI
     */
    private final int type;

    public CarVO(Builder builder) {
        this.posX = builder.posX;
        this.posY = builder.posY;
        this.length = builder.length;
        this.vertical = builder.vertical;
        this.type = builder.type;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getLength() {
        return length;
    }

    public boolean isVertical() {
        return vertical;
    }

    public int[][] getOccupiedSpaces() {
        int[][] result = new int[length][2];

        for (int i = 0; i < length; i++) {
            result[i][0] = posX + (vertical ? 1 : 0) * i;
            result[i][1] = posY + (vertical ? 0 : 1) * i;
        }

        return result;
    }

    public MapTileIDs getTileID() {
        if (type == 1 && vertical) {
            return MapTileIDs.VERTICAL;
        } else if (type == 1 && !vertical) {
            return MapTileIDs.HORIZONTAL;
        } else if (type == 2) {
            return MapTileIDs.PLAYER;
        } else if (type == 3) {
            return MapTileIDs.AI;
        }
        //LOG
        return MapTileIDs.EMPTY;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private int posX;
        private int posY;
        private int length;
        private boolean vertical;
        private int type;


        public Builder withPosX(int posX) {
            this.posX = posX;
            return this;
        }

        public Builder withPosY(int posY) {
            this.posY = posY;
            return this;
        }

        public Builder withLength(int length) {
            this.length = length;
            return this;
        }

        public Builder withVertical(boolean vertical) {
            this.vertical = vertical;
            return this;
        }

        public Builder withType(int type) {
            this.type = Math.clamp(type, 1, 3);
            return this;
        }

        public CarVO build() {
            return new CarVO(this);
        }

    }
}
