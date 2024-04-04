package main.java;

import com.badlogic.gdx.graphics.Color;

public class BotPlayer extends Player {
    public BotPlayer(int initialX, int initialY, double speed) {
        super(initialX, initialY, speed);
    }

    @Override
    public void move(double angle, double distance) {
        double randomAngle = Math.random() * 360;
        double randomDistance = Math.random() * 1;

        System.out.println("Moving bot to angle: " + randomAngle + ", distance: " + randomDistance);

        super.move(randomAngle, randomDistance);
    }
}


