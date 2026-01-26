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

    /** The name of the Tarot card (e.g., "The Fool", "The Magician") */
    private final String name;

    /** ASCII art representation of the card. */
    private final String image;

    /** Current orientation of the card (upright or reversed). */
    private CardOrientation cardOrientation;

    /** Single meaning of the card, displayed when drawn. */
    private final String meaning;

    /** Single meaning of the card when it is reversed */
    private final String reversedMeaning;

    /**
     * Constructs a new Card with the specified name and image.
     * The card orientation is initially {@code null} and must be set
     * by calling {@link #setOrientation()} before use.
     *
     * @param name  the name of the Tarot card, must not be {@code null}
     * @param image the ASCII art representation of the card, must not be {@code null}
     */

    public Card(String name, String image, String meaning, String reversedMeaning) {
        this.name = name;
        this.image = image;
        this.meaning = meaning;
        this.reversedMeaning = reversedMeaning;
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
     *
     */

    public void setOrientation() {
       cardOrientation = CardOrientation.getRandomOrientation();

    }

    /**Returns the meaning of the card. */
    public String getMeaning() {
        return meaning;
    }

    /**Returns the reversed meaning of the card. */
    public String getReversedMeaning() {
        return reversedMeaning;
    }
}