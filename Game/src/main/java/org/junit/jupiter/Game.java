package org.junit.jupiter;


import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private ArrayList<Player> players = new ArrayList<>();

    // Interactive method used by Main.java
    public boolean addPlayerPrompt(Scanner sc) {
        if (players.size() >= 3) return false; // already full

        System.out.print("Enter username for Player " + (players.size() + 1) + ": ");
        String username = sc.nextLine();

        // Check duplicates(players usernames)
        for (Player p : players) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                System.out.println(" Sorry username already taken. Please try again!");
                return true; // keep asking
            }
        }

        players.add(new GamePlayer(username)); // use of inheritance
        return players.size() < 3; // keep looping until we have 3 players
    }

    // Non-interactive helper for unit tests
    public boolean addPlayer(String username) {
        if (players.size() >= 3) return false;

        for (Player p : players) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                return false; // reject duplicate
            }
        }

        players.add(new GamePlayer(username)); // use of inheritance
        return true;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void startGame() {
        if (players.size() < 3) {
            System.out.println("Cannot start game. Need 3 unique players.");
            return;
        }

        System.out.println("\n Game started!");
        System.out.println("Players:");
        for (Player p : players) {
            System.out.println("- " + p.getUsername());
        }
    }
}
