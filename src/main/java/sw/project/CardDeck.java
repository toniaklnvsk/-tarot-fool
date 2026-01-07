package sw.project;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardDeck
{
    private final List<Card> cards;


    public Card getCard(int index){
        return cards.get(index);
    }

    public List<Card> pullNRandomCards (int n) {
        List<Card> cardList = new ArrayList<>();
        Random r = new Random();

        for (int i = 0; i < n; i ++){
            Card randCard = cards.get
                    (r.nextInt(cards.size()));
            while (cardList.contains(randCard)){
                randCard = cards.get
                        (r.nextInt(cards.size()));
            }
            randCard.setOrientation();
            cardList.add(randCard); // get random card from the list of cards
        }

        return cardList;
    };


    public CardDeck() {
        cards = new ArrayList<>();
        cards.add(new Card("The Fool", """
                .-------------------.
                |         0  *  *{  |
                |             *  *`~|
                |       /P  *   *  *|
                |      / ###~8     *|
                |     / (^_^)       |
                |    /  /   \\    *  |
                |  E/==/\\*-*/\\===3  |
                |       /   \\       |
                |      /~~~~~\\      |
                |       (/(/   /\\_;\\|
                |     ;\\|| \\\\~/     |
                | ;\\~/  ||  \\\\      |
                |/     od   o/      |
                |                   |
                |            U(`e`)U|
                |              m m  |
                |-------------------|
                |      The Fool     |
                `-------------------´
                """));

        cards.add(new Card("The Fool2", """
                .-------------------.
                |         0  *  *{  |
                |             *  *`~|
                |       /P  *   *  *|
                |      / ###~8     *|
                |     / (^_^)       |
                |    /  /   \\    *  |
                |  E/==/\\*-*/\\===3  |
                |       /   \\       |
                |      /~~~~~\\      |
                |       (/(/   /\\_;\\|
                |     ;\\|| \\\\~/     |
                | ;\\~/  ||  \\\\      |
                |/     od   o/      |
                |                   |
                |            U(`e`)U|
                |              m m  |
                |-------------------|
                |      The Fool     |
                `-------------------´
                """));

        cards.add(new Card("The Fool3", """
                .-------------------.
                |         0  *  *{  |
                |             *  *`~|
                |       /P  *   *  *|
                |      / ###~8     *|
                |     / (^_^)       |
                |    /  /   \\    *  |
                |  E/==/\\*-*/\\===3  |
                |       /   \\       |
                |      /~~~~~\\      |
                |       (/(/   /\\_;\\|
                |     ;\\|| \\\\~/     |
                | ;\\~/  ||  \\\\      |
                |/     od   o/      |
                |                   |
                |            U(`e`)U|
                |              m m  |
                |-------------------|
                |      The Fool     |
                `-------------------´
                """));

        cards.add(new Card("The Fool4", """
                .-------------------.
                |         0  *  *{  |
                |             *  *`~|
                |       /P  *   *  *|
                |      / ###~8     *|
                |     / (^_^)       |
                |    /  /   \\    *  |
                |  E/==/\\*-*/\\===3  |
                |       /   \\       |
                |      /~~~~~\\      |
                |       (/(/   /\\_;\\|
                |     ;\\|| \\\\~/     |
                | ;\\~/  ||  \\\\      |
                |/     od   o/      |
                |                   |
                |            U(`e`)U|
                |              m m  |
                |-------------------|
                |      The Fool     |
                `-------------------´
                """));

    }





}
