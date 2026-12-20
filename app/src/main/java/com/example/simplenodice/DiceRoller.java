package com.example.simplenodice;

import androidx.annotation.DrawableRes;

import java.util.Random;

/** Rolls a fair six-sided die and maps each face to its artwork. */
public final class DiceRoller {
    public static final int SIDES = 6;

    private static final int[] FACES = {
            R.drawable.dice1, R.drawable.dice2, R.drawable.dice3,
            R.drawable.dice4, R.drawable.dice5, R.drawable.dice6,
    };

    private final Random rng;

    public DiceRoller() {
        this(new Random());
    }

    public DiceRoller(Random rng) {
        this.rng = rng;
    }

    /** Returns a value from 1 to 6, each with equal probability. */
    public int roll() {
        return rng.nextInt(SIDES) + 1;
    }

    /** Drawable for a face value from 1 to 6. */
    @DrawableRes
    public static int drawableFor(int value) {
        if (value < 1 || value > SIDES) {
            throw new IllegalArgumentException("Dice value must be 1-" + SIDES + ", got " + value);
        }
        return FACES[value - 1];
    }
}
