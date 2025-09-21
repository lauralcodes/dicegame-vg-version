package se.jensen.charitha.DicegameVG;

import java.util.Random;

public class Dice {

    public int rollTheDice() {
        Random random = new Random();
        int roll = random.nextInt(1, 7);
        return roll;
    }
}
