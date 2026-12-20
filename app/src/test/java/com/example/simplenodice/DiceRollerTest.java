package com.example.simplenodice;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class DiceRollerTest {

    @Test
    public void rollsStayBetweenOneAndSix() {
        DiceRoller roller = new DiceRoller(new Random(42));
        for (int i = 0; i < 10_000; i++) {
            int value = roller.roll();
            assertTrue("rolled " + value, value >= 1 && value <= 6);
        }
    }

    @Test
    public void everyFaceComesUpRoughlyEvenly() {
        DiceRoller roller = new DiceRoller(new Random(7));
        int[] counts = new int[7];
        int rolls = 60_000;
        for (int i = 0; i < rolls; i++) {
            counts[roller.roll()]++;
        }
        for (int face = 1; face <= 6; face++) {
            // Expected 10,000 each; allow 5% drift.
            assertTrue("face " + face + " came up " + counts[face], Math.abs(counts[face] - rolls / 6) < 500);
        }
    }

    @Test
    public void eachFaceHasItsOwnArtwork() {
        Set<Integer> drawables = new HashSet<>();
        for (int face = 1; face <= 6; face++) {
            drawables.add(DiceRoller.drawableFor(face));
        }
        assertEquals(6, drawables.size());
        assertEquals(R.drawable.dice1, DiceRoller.drawableFor(1));
        assertEquals(R.drawable.dice6, DiceRoller.drawableFor(6));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsImpossibleFaces() {
        DiceRoller.drawableFor(7);
    }
}
