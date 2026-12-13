package hu.nye.game;

import hu.nye.config.GameConfig;
import hu.nye.db.DatabaseManager;
import hu.nye.model.MapVO;
import hu.nye.service.CarMover;
import hu.nye.service.LeaderboardPrinter;
import hu.nye.service.map.MapHelper;
import hu.nye.service.map.MapPrinter;
import hu.nye.service.map.MapReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;
import java.util.Scanner;

public class GameLoop {

    private boolean isRunning = true;
    private MapVO map;
    private Scanner sc;
    private String name;
    private static final Logger LOGGER = LoggerFactory.getLogger(GameLoop.class.getName());

    public GameLoop() {
        sc = new Scanner(System.in);
    }

    private void loadMap() {
        System.out.println(LeaderboardPrinter.printLeaderboard(DatabaseManager.getLeaderboard()));
        System.out.println("Enter your name!");
        name = sc.nextLine();
        System.out.println("Enter map file path!");
        String input = sc.nextLine();
        map = MapReader.readMap(input);
    }



    public void start() {
        loadMap();
        GameConfig CONFIG = GameConfig.getInstance();
        while (isRunning) {
            //Player's turn

            System.out.println(MapPrinter.printMap(map));
            System.out.println("What would you like to do?");
            System.out.println("(1) Move a car | (2) New Game | (3) Exit");
            String input = String.valueOf(sc.next().charAt(0));
            sc.nextLine();
            String wrongCommand = CONFIG.getWrongColorCode() + "Invalid command!" + CONFIG.getResetColorCode();
            boolean playerTookTurn = false;
            try {
                switch (input) {
                    case "1": // Move Command
                        System.out.println("Enter move command! (ROW COLUMN DISTANCE)");
                        input = sc.nextLine();
                        String[] split = input.split(" ");
                        if (split.length == 3) {
                            int row = Integer.parseInt(split[0]);
                            int col = Character.getNumericValue(split[1].charAt(0)) - CONFIG.getCharacterOffset();
                            int dist = Integer.parseInt(split[2]);

                            if (CarMover.moveCar(map, row, col, dist, false)) {
                                playerTookTurn = true;
                            }
                        } else {
                            System.out.println(wrongCommand);
                        }
                        break;
                    case "2": //Load Map Command
                        System.out.println("This will end the current game!");
                        System.out.println("Are you sure you want to continue? (Y/N)");
                        input = String.valueOf(sc.next().charAt(0));
                        sc.nextLine();
                        if (input.equals("Y")) {
                            loadMap();
                        }
                        break;
                    case "3": //Exit Command
                        System.out.println("This will end the current game!");
                        System.out.println("Are you sure you want to continue? (Y/N)");
                        input = String.valueOf(sc.next().charAt(0));
                        sc.nextLine();
                        if (input.equals("Y")) {
                            isRunning = false;
                            System.exit(0);
                        }
                        break;
                    default:
                        System.out.println(wrongCommand);
                }
            } catch (NumberFormatException e) {
                System.out.println(wrongCommand);
            }

            if (MapHelper.checkWin(map) == 1) {
                System.out.println(MapPrinter.printMap(map));
                System.out.println("Congratulations, " + name + ", you won!");
                DatabaseManager.saveScore(name);
                System.out.println(LeaderboardPrinter.printLeaderboard(DatabaseManager.getLeaderboard()));
                isRunning = false;
                System.exit(0);
            }

            //AI Turn

            if (playerTookTurn) {
                Random r = new Random();
                int col = r.nextInt(1, map.getNumberOfColumns() - 1);
                int row = r.nextInt(1, map.getNumberOfRows() - 1);
                int dist = r.nextInt(-5, 6);

                LOGGER.info("AI Movement Attempt: {} {} {}", col, row, dist);

                while (!CarMover.moveCar(map, col, row, dist, true)) {
                    col = r.nextInt(1, map.getNumberOfColumns() - 1);
                    row = r.nextInt(1, map.getNumberOfRows() - 1);
                    dist = r.nextInt(-5, 6);

                    LOGGER.info("AI Movement Attempt: {} {} {}", col, row, dist);
                }

            }

            if (MapHelper.checkWin(map) == -1) {
                System.out.println(MapPrinter.printMap(map));
                System.out.println("Too bad, you lost! Try again next time!");
                System.out.println(LeaderboardPrinter.printLeaderboard(DatabaseManager.getLeaderboard()));
                isRunning = false;
                System.exit(0);
            }

        }
    }
}
