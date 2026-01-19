package sw.project;
import java.util.Random;

/**
 * Represents a Tarot card with a name, ASCII art image, and orientation.
 * Each card can be oriented either upright or reversed, which may affect
 * its interpretation in a Tarot reading.
 *
 * <p>The card orientation is randomly determined when set using the
 * {@link #setOrientation()} method, with equal probability for upright
 * and reversed positions.</p>
 *
 */

public class Card {

    /** The name of the Tarot card (e.g., "The Fool", "The Magician"). */
    private final String name;

    /** ASCII art representation of the card. */
    private final String image;

    /** Current orientation of the card (upright or reversed). */
    private CardOrientation cardOrientation;

    /**
     * Constructs a new Card with the specified name and image.
     * The card orientation is initially {@code null} and must be set
     * by calling {@link #setOrientation()} before use.
     *
     * @param name  the name of the Tarot card, must not be {@code null}
     * @param image the ASCII art representation of the card, must not be {@code null}
     */

    public Card(String name, String image) {
        this.name = name;
        this.image = image;
    }

    /**
     * Returns the name of this card.
     *
     * @return the card name, never {@code null}
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the ASCII art image of this card.
     *
     * @return the card image, never {@code null}
     */
    public String getImage() {
        return image;
    }

    /**
     * Returns the current orientation of this card.
     *
     * @return the card orientation, or {@code null} if orientation hasn't been set
     * @see #setOrientation()
     */
    public CardOrientation getOrientation() {
        return cardOrientation;
    }

    /**
     * Randomly sets the orientation of this card to either upright or reversed.
     * Each orientation has a 50% probability of being selected.
     *
     * <p>This method uses {@link Random#nextInt(int)} with a bound of 2 to
     * generate a random integer (0 or 1), where 0 represents {@link CardOrientation#UP}
     * and 1 represents {@link CardOrientation#DOWN}.</p>
     *
     * <p><b>Note:</b> If called multiple times, the orientation will be overwritten
     * each time with a new random value.</p>
     *
     */

    public void setOrientation() {
        Random r = new Random();
        int orientation = r.nextInt(2); // Generates 0 or 1

        if (orientation == 0) {
            cardOrientation = CardOrientation.UP;
        } else {
            cardOrientation = CardOrientation.DOWN;
        }
    }

}