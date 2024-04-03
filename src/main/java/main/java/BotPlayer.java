package main.java;

import com.badlogic.gdx.graphics.Color;

public class BotPlayer extends Player {
    public BotPlayer(int initialX, int initialY, double speed) {
        super(initialX, initialY, speed);
    }

    // Override the move method to provide automated logic instead of responding to user input
    @Override
    public void move(double angle, double distance) {
        // Simple AI that moves the bot randomly
        double randomAngle = Math.random() * 360; // Generate a random angle between 0 and 359
        double randomDistance = Math.random() * 1; // Generate a random distance within some range

        super.move(randomAngle, randomDistance); // Move the bot
        // You can add additional logic like detecting collisions or infections
    }
}


