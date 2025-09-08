package org.junit.jupiter;

public class Player {
    private String username; // Information hiding

    public Player(String username) { // Constructor
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
