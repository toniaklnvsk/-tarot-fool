package sw.project;

import java.util.Random;

/**
 * Represents the orientation of a Tarot card (upright or reversed).
 * The orientation affects the interpretation of the card's meaning.
 */
public enum CardOrientation {
    /** Upright position, representing standard card meaning. */
    UP,

    /** Reversed position, representing inverted or blocked energy. */
    DOWN;



    /**
     * Randomly returns the orientation of this card to either upright or reversed.
     * Each orientation has a 50% probability of being selected.
     *
     * <p>This method uses {@link Random#nextInt(int)} with a bound of 2 to
     * generate a random integer (0 or 1), where 0 represents {@link CardOrientation#UP}
     * and 1 represents {@link CardOrientation#DOWN}.</p>
     *
     */
    public static CardOrientation getRandomOrientation(){
        Random r = new Random();
        int orientation = r.nextInt(2); // Generates 0 or 1

        if (orientation == 0) {
            return CardOrientation.UP;
        } else {
            return CardOrientation.DOWN;
        }
    }
}
