package dev.zachdehooge;

import tools.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final File file = new File("player.json");

    private Player player;

    public void loadPlayer() {
        try {
            if (file.exists()) {
                player = objectMapper.readValue(file, Player.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createFile(String playerName) {
        try {
            if (file.exists()) {
                loadPlayer();
                return;
            }

            player = new Player();
            player.setName(playerName);
            player.setWins(0);
            player.setLosses(0);
            player.setStreak(0);

            savePlayer();

            System.out.println("Created: " + file.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void savePlayer() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, player);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getPlayerName() {
        return player.getName();
    }

    public int getWins() {
        return player.getWins();
    }

    public int getLosses() {
        return player.getLosses();
    }

    public int getStreak() {
        return player.getStreak();
    }

    public void incrementWins() {
        player.setWins(player.getWins() + 1);
        savePlayer();
    }

    public void incrementLosses() {
        player.setLosses(player.getLosses() + 1);
        savePlayer();
    }

    public void incrementStreak() {
        player.setStreak(player.getStreak() + 1);
        savePlayer();
    }

    public void resetWins() {
        player.setWins(0);
        savePlayer();
    }

    public void resetLosses() {
        player.setLosses(0);
        savePlayer();
    }

    public void printWelcome() {
        System.out.println("Welcome back, " + player.getName() + "!");
    }
}