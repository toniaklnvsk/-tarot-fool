package sw.project;

import java.util.List;
import java.util.Scanner;

/**
 * Hello world
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        CardDeck testDeck = new CardDeck();

        boolean running = true;

        while (running) {

            System.out.println("=================================");
            System.out.println("      TAROT READING GAME");
            System.out.println("=================================");
            System.out.println("1) One-card reading (daily card)");
            System.out.println("2) Three-card spread (Past / Present / Future)");
            System.out.println("3) Custom draw (you choose how many)");
            System.out.println("4) Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();

            if (input.equals("1")) {

                List<Card> cards = testDeck.pullNRandomCards(1);
                printCards(cards);

            } else if (input.equals("2")) {

                List<Card> cards = testDeck.pullNRandomCards(3);
                String[] labels = {"Past", "Present", "Future"};

                for (int i = 0; i < cards.size(); i++) {
                    System.out.println(labels[i] + ":");
                    printSingleCard(cards.get(i));
                }

            } else if (input.equals("3")) {

                System.out.print("How many cards do you want to draw? ");
                int n;

                try {
                    n = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.\n");
                    continue;
                }

                List<Card> cards = testDeck.pullNRandomCards(n);
                printCards(cards);

            } else if (input.equals("4")) {

                System.out.println("Thank you for playing!");
                running = false;

            } else {
                System.out.println("Unknown option. Try again.\n");
            }
        }

        scanner.close();
    }

    private static void printCards(List<Card> cards) {
        for (Card card : cards) {
            printSingleCard(card);
        }
    }

    private static void printSingleCard(Card card) {
        System.out.println(card.getName() + " (" + card.getOrientation() + ")");
        System.out.println(card.getImage());

        if (card.getOrientation() == CardOrientation.UP) {
            System.out.println("Meaning: " + card.getMeaning());
        } else {
            System.out.println("Meaning: " + card.getReversedMeaning());
        }

        System.out.println("---------------------------------------------------------------------------------\n");
    }
//        for (Card card : pulledCards){
//            System.out.println(card.getName() + " " +card.getOrientation() + "\n" + card.getImage());
//            System.out.println("Meaning: " + (card.getOrientation() == CardOrientation.UP ? card.getMeaning() : card.getReversedMeaning()));
//            System.out.println("--------------------------------------------------\n");
//        }

}
