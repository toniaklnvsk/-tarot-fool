package sw.project;

import java.util.List;

/**
 * Hello world
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        CardDeck testDeck = new CardDeck();
        List<Card> pulledCards =  testDeck.pullNRandomCards(22); // pull 3 cards
        for (Card card : pulledCards){
            System.out.println(card.getName() + " " +card.getOrientation() + "\n" + card.getImage());
            System.out.println("Meaning: " + (card.getOrientation() == CardOrientation.UP ? card.getMeaning() : card.getReversedMeaning()));
            System.out.println("--------------------------------------------------\n");
        }


    }
}
