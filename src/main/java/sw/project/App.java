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
        List<Card> pulledCards =  testDeck.pullNRandomCards(20); // pull 3 cards
        for (Card card : pulledCards){
            System.out.println(card.getName() + " " +card.getOrientation() + "\n" + card.getImage());
            System.out.println("Meaning: " + card.getMeaning());
            System.out.println("--------------------------------------------------\n");
        }


    }
}
