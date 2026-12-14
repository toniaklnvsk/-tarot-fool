package sw.project;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CardDeckTest {

    private CardDeck deck;

    @BeforeEach
    void setUp() {
        deck = new CardDeck();
    }

    @Test
    void deckShouldNotBeEmpty() {
        assertTrue(deck.getDeckSize() > 0, "Deck should contain cards");
    }

    @Test
    void getCardReturnsCorrectCard() {
        Card firstCard = deck.getCard(0);
        assertNotNull(firstCard, "Card at index 0 should not be null");
    }

    @Test
    void getDeckSizeMatchesActualNumberOfCards() {
        int size = deck.getDeckSize();
        assertEquals(size, deck.pullNRandomCards(size).size(),
                "Pulling deck size cards should return exactly that many cards");
    }

    @Test
    void pullZeroCardsReturnsEmptyList() {
        List<Card> cards = deck.pullNRandomCards(0);
        assertNotNull(cards);
        assertTrue(cards.isEmpty(), "Pulling 0 cards should return an empty list");
    }

    @Test
    void pullNegativeNumberThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> deck.pullNRandomCards(-1),
                "Negative card pulls should throw IllegalArgumentException");
    }

    @Test
    void pullDoesNotReturnDuplicates() {
        int n = Math.min(5, deck.getDeckSize());
        List<Card> cards = deck.pullNRandomCards(n);

        long distinctCount = cards.stream().distinct().count();
        assertEquals(cards.size(), distinctCount,
                "Pulled cards should not contain duplicates");
    }

    @Test
    void pullMoreCardsThanDeckSizeReturnsOnlyAvailableCards() {
        int deckSize = deck.getDeckSize();
        List<Card> cards = deck.pullNRandomCards(deckSize + 10);

        assertEquals(deckSize, cards.size(),
                "Pulling more cards than available should return only deck size");
    }

    @Test
    void pulledCardsAreFromDeck() {
        List<Card> pulled = deck.pullNRandomCards(3);

        for (Card card : pulled) {
            boolean found = false;
            for (int i = 0; i < deck.getDeckSize(); i++) {
                if (deck.getCard(i) == card) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "Pulled card must exist in the deck");
        }
    }
}
