package dev.zachdehooge;

import java.util.Scanner;

public class Main {

    private static final Scanner buf = new Scanner(System.in);

    public static void main(String[] args) {
        JsonHandler json = new JsonHandler();
        IO.println("Enter your name: ");
        String name = buf.nextLine();
        json.createFile(name);
        json.loadPlayer();

        GameLoop gl = new GameLoop(json);
        gl.gameLoop();

    }
}