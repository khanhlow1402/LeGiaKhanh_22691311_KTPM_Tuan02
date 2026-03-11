package org.example;

public class Game {

    private static Game instance;

    private String difficulty;
    private int maxPlayers;

    private Game() {
        difficulty = "NORMAL";
        maxPlayers = 4;
    }

    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }
}