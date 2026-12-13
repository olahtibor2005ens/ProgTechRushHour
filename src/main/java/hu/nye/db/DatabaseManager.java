package hu.nye.db;

import hu.nye.config.GameConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.sql.*;
import java.util.TreeMap;

public class DatabaseManager {
    private String url = System.getenv("DB_URL");
    private String user = System.getenv("DB_USER");
    private String password = System.getenv("DB_PASSWORD");

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseManager.class.getName());

    private static GameConfig CONFIG = GameConfig.getInstance();

    private static Connection connect() {

        String url = CONFIG.getDB_URL();
        String user = CONFIG.getDB_USER();
        String password = CONFIG.getDB_PASS();

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            LOGGER.info("Connected to database");
            return connection;
        } catch (SQLException e) {
            System.out.println(CONFIG.getWrongColorCode() +
                    "Error connecting to score database!" +
                    CONFIG.getResetColorCode());
            LOGGER.error("Couldn't connect to database");
        }
        return null;

    }

    private static boolean doesNameExistInDatabase(String name) {
        try {
            Connection connection = connect();

            boolean result = false;

            String sql = "SELECT EXISTS(SELECT playerName FROM scores WHERE playerName = ?)";

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, name);
                try (ResultSet rs = ps.executeQuery()) {

                    rs.next();

                    int thing = rs.getInt(1);

                    result = thing == 1;

                }
            }

            connection.close();
            return result;
        } catch (Exception e) {
            System.out.println(CONFIG.getWrongColorCode() +
                    "Error querying score database!" +
                    CONFIG.getResetColorCode());
            LOGGER.error("Couldn't query database in doesNameExistInDatabase");
        }
        return false;
    }

    public static void saveScore(String name) {
            try {
                Connection connection = connect();

                String sql = (doesNameExistInDatabase(name)) ?
                        "UPDATE scores SET score = score + 1 WHERE playerName = ?" :
                        "INSERT INTO scores (playerName, score) VALUES (?, 1)";

                try (PreparedStatement ps = connection.prepareStatement(sql)) {
                    ps.setString(1, name);
                    ps.executeUpdate();
                }

                connection.close();
                LOGGER.info("Updated player score for {}", name);
            } catch (Exception e) {
                System.out.println(CONFIG.getWrongColorCode() +
                        "Error updating score database!" +
                        CONFIG.getResetColorCode());
                LOGGER.error("Couldn't update database");
            }
    }

    public static TreeMap<String, Integer> getLeaderboard() {
        TreeMap<String, Integer> result = new TreeMap<>();
        try {
            Connection connection = connect();


            String sql = "SELECT playerName, score FROM scores ORDER BY score DESC LIMIT 5";

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()){
                        String name = rs.getString("playerName");
                        int score = rs.getInt("score");
                        result.put(name, score);
                    }

                }
            }

            connection.close();
            return result;
        } catch (Exception e) {
            System.out.println(CONFIG.getWrongColorCode() +
                    "Error querying score database!" +
                    CONFIG.getResetColorCode());
            LOGGER.error("Couldn't query database in getLeaderboard");
        }
        return result;
    }
}
