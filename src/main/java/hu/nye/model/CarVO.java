package hu.nye.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CarVO {

    private static final Logger LOGGER = LoggerFactory.getLogger(CarVO.class.getName());

    private int posR;
    private int posC;
    private final int length;
    private final boolean vertical;
    /**
     * 1 - neutral
     * 2 - player
     * 3 - AI
     */
    private final int type;

    public CarVO(Builder builder) {
        this.posR = builder.posR;
        this.posC = builder.posC;
        this.length = builder.length;
        this.vertical = builder.vertical;
        this.type = builder.type;
    }

    public int getPosR() {
        return posR;
    }

    public void setPosR(int posR) {
        this.posR = posR;
    }

    public int getPosC() {
        return posC;
    }

    public void setPosC(int posC) {
        this.posC = posC;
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
            result[i][0] = posR + (vertical ? 1 : 0) * i;
            result[i][1] = posC + (vertical ? 0 : 1) * i;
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
        LOGGER.warn("Invalid MapTileID for Car object: ", this);
        return MapTileIDs.EMPTY;
    }

    public int getEndPosR() {
        return posR + (vertical ? 1 : 0) * (length - 1);
    }

    public int getEndPosC() {
        return posC + (vertical ? 0 : 1) * (length - 1);
    }

    /**
     *  1 - Neutral
     *  2 - Player
     *  3 - AI
     */
    public int getType() {
        return type;
    }

    @Override
    public String toString() {
        return "CarVO{" +
                "posR=" + posR +
                ", posC=" + posC +
                ", length=" + length +
                ", vertical=" + vertical +
                ", type=" + type +
                '}';
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private int posR;
        private int posC;
        private int length;
        private boolean vertical;
        private int type;


        public Builder withPosR(int posR) {
            this.posR = posR;
            return this;
        }

        public Builder withPosC(int posC) {
            this.posC = posC;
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
