package dev.zachdehooge;

// Implementation of a POJO
public class Player {
    String name;
    Integer wins;
    Integer losses;
    Integer bestStreak;

    public Player(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getLosses() {
        return losses;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    public int getStreak() {
        return bestStreak;
    }

    public void setStreak(int bestStreak) {
        this.bestStreak = bestStreak;
    }
}
