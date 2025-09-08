package org.junit.jupiter;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Game game = new Game();

        System.out.println("****** 3-Player Game ******");
        while (game.addPlayerPrompt(sc)) {
            // Keep asking/looping until we have 3 unique players
        }
        game.startGame();
    }
}
