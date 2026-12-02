package hu.nye.game;

import hu.nye.config.GameConfig;
import hu.nye.model.MapVO;
import hu.nye.service.map.MapPrinter;

import java.util.Scanner;

public class GameLoop {

    private boolean isRunning = true;
    private MapVO map;

    public GameLoop(MapVO map) {
        this.map = map;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        GameConfig CONFIG = GameConfig.getInstance();
        while (isRunning) {
            //Player's turn

            MapPrinter.printMap(map.getMap());

            System.out.println("What would you like to do?");
            System.out.println("(1) Move a car | (2) Load a new map | (3) Exit");
            String input = String.valueOf(sc.next().charAt(0));

            String wrongCommand = CONFIG.getWrongColorCode() + "Invalid command!" + CONFIG.getResetColorCode();
            try {
                int trueInput = Integer.parseInt(input);
                switch (trueInput) {
                    case 1:
                        // TODO player move
                        break;
                    case 2:
                        // TODO load new map
                        break;
                    case 3:
                        isRunning = false;
                        break;
                    default:
                        System.out.println(wrongCommand);
                }
            } catch (NumberFormatException e) {
                System.out.println(wrongCommand);
            }


            //TODO AI's turn
        }
    }
}
