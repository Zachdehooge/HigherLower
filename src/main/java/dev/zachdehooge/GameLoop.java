package dev.zachdehooge;
import java.util.Random;
import java.util.Scanner;

public class GameLoop {

    private final JsonHandler jh;

    public GameLoop(JsonHandler jh) {
        this.jh = jh;
    }

    private final Scanner buf = new Scanner(System.in);

    public void gameLogic() {
        Random r = new Random();

        String playerChoice = "";

        IO.println("Start (s) or Quit (q)");
        playerChoice = buf.nextLine();

        int r1 = r.nextInt(100);
        int r2;

        IO.println("Current Number: " + r1);

        while (!playerChoice.equalsIgnoreCase("q")) {

            do {
                r2 = r.nextInt(100);
            } while (r2 == r1);

            IO.println("Higher (1) | Lower (2) | Quit (q)");
            playerChoice = buf.nextLine();

            if (playerChoice.equalsIgnoreCase("q")) break;

            if (playerChoice.equals("1") && r2 > r1) {
                IO.println("Correct!");
                IO.println("Current Number: " + r2);

                jh.incrementWins();
                jh.incrementStreak();

                r1 = r2;

            } else if (playerChoice.equals("2") && r2 < r1) {
                IO.println("Correct!");
                IO.println("Current Number: " + r2);

                jh.incrementWins();
                jh.incrementStreak();

                r1 = r2;

            } else {
                IO.println("You Lose");
                IO.println("Current Number: " + r2);

                jh.incrementLosses();
            }
        }
    }

    public void gameLoop() {
        IO.println();
        IO.println(String.format("Welcome %s", jh.getPlayerName()));
        IO.println("Previous Wins: " + jh.getWins());
        IO.println("Previous Losses: " + jh.getLosses());
        IO.println("Best Streak: " + jh.getStreak());

        jh.resetWins();
        jh.resetLosses();

        IO.println();

        gameLogic();

        IO.println();
        IO.println("Wins this game: " + jh.getWins());
        IO.println("Losses this game: " + jh.getLosses());
        IO.println("Best Streak this game: " + jh.getStreak());
    }
}
