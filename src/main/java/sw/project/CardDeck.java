package sw.project;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a deck of Tarot cards capable of storing, retrieving, and
 * randomly drawing cards for Tarot readings.
 *
 * <p>The deck contains a fixed collection of {@link Card} objects, each with
 * a name and ASCII art representation. Cards can be accessed individually or
 * drawn in random sets for reading purposes.</p>
 *
 */
public class CardDeck {
    /**
     * The collection of cards in this deck.
     * This list is initialized in the constructor and remains constant
     * throughout the deck's lifetime.
     */
    private final List<Card> cards;

    /**
     * Returns the card at the specified position in this deck.
     *
     * @param index the index of the card to return (0-based)
     */

    public Card getCard(int index) {
        return cards.get(index);
    }

    /**
     * Returns the number of cards currently in this deck.
     */
    public int getDeckSize() {
        return cards.size();
    }

    /**
     * Draws {@code n} random cards from the deck without replacement.
     * Each drawn card will have its orientation randomly set to either
     * upright or reversed.
     *
     * <p><b>Important:</b> This method ensures no duplicate cards are drawn
     * in the same pull.</p>
     *
     * <p>If {@code n} exceeds the number of cards in the deck, the method
     * will only return as many cards as are available.</p>
     *
     */

    public List<Card> pullNRandomCards(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number of cards to pull cannot be negative: " + n);
        }

        List<Card> cardList = new ArrayList<>();
        Random r = new Random();

        // Limit n to the actual number of available cards
        int cardsToDraw = Math.min(n, cards.size());

        for (int i = 0; i < cardsToDraw; i++) {
            Card randCard;
            // Keep picking random cards until we find one not already selected
            do {
                randCard = cards.get(r.nextInt(cards.size()));
            } while (cardList.contains(randCard));

            // Set random orientation and add to result list
            randCard.setOrientation();
            cardList.add(randCard);
        }

        return cardList;
    }

    /**
     * Constructs a new Tarot deck with a predefined set of cards.
     *
     * <p>The deck is initialized with sample Tarot cards, each containing
     * a name and ASCII art representation. In a complete implementation,
     * this would contain all 78 cards of a standard Tarot deck.</p>
     *
     * <p>The current implementation includes placeholder cards for
     * demonstration purposes only.</p>
     *
     * @see Card
     */
    public CardDeck() {
        cards = new ArrayList<>();

        // Note: In a real implementation, consider loading cards from a file
        // or external resource for maintainability

        //schreibt fertig, wenn die Karte fertig ist xD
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
                |     (/(/   /\\_;\\  |
                |     ;\\|| \\\\~/     |
                | ;\\~/  ||  \\\\      |
                |/     od   o/      |
                |                   |
                |      U(`e`)U      |
                |        m m        |
                |-------------------|
                |      The Fool     |
                `-------------------´
                """,
                "A new beginning, adventure, and limitless potential."));
        //fertig!!

        // Additional cards would follow here
        // In practice, all 78 Tarot cards should be included

        cards.add(new Card("The Magician", """
                .-------------------.
                |;´*\\`:´*I´; `;*:`: |
                |* |_             .;|
                |* E \\\\\\(X)        *|
                |; |\\\\\\ \\\\\\___::    |
                | *\\\\\\) (^_^)      ;|
                |    |  |__|\\\\\\    .|
                |    |  |  | \\\\\\    |
                |    |  |  |  \\\\\\   |
                |   \\\\\\_/ |~~|  (   |
                |    o  |  |  | q   |
                |(* )|------+ |     |
                |===========* |     |
                |_______/.*,. |     |
                |*.   ||.:;:;.:.,*,.|
                |:.;*;.,.*:;..*..;::|
                |                   |
                |-------------------|
                |   The Magician    |
                `-------------------´
                """,
                "Manifestation, skill, and using your talents to achieve goals."));
        //fertig!!

        cards.add(new Card("The High Priestess", """
                .-------------------.
                |         II        |
                | \\ ^/ *    *   \\\\^/|
                |  ^     *     ^  ^ |
                |   | * {( )} * |   |
                |   |   )---(   |   |
                |   |   (^-^)   |   |
                | |* /|\\\\\\ /|\\ *|   |
                | B | / |-+-|\\\\\\| J |
                |   | | |   | | |   |
                |   | | |   | | |   |
                |   |*|_|___|_|*|   |
                |   | (  \\\\\\  ) -.  |
                |   |\\\\\\  \\\\\\  /)\\\\\\|
                |   |  /\\\\\\ \\\\\\  } /|
                | | /~~~~~\\\\\\~\\\\\\´-´|
                |                   |
                |-------------------|
                |The High Priestess |
                `-------------------´
                """,
                "Intuition, inner wisdom, and secrets waiting to be revealed."));
        //fertig!!

        cards.add(new Card("The Empress", """
                .-------------------.
                |        III        |
                |     _             |
                |    ( )            |
                |     \\\\\\\\*<*>*       |
                |     /3@-_-@       |
                |/---/ /@---@\\\\\\      |
                ||--/___*.*.* \\\\\\     |
                | \\\\\\_____|  ) ) \\\\\\    |
                |  \\\\\\____|*  * \\\\\\ \\\\b  |
                |   \\\\\\___| *____\\\\\\---.|
                |    \\\\\\__\\\\\\   *  ) * )|
                | __ __\\\\\\_\\\\\\ *  * \\\\\\ *||
                |(  V  )\\\\\\_\\\\\\ *  * \\\\\\ ||
                | \\\\\\ O / /__\\\\\\  *  *\\\\\\||
                |  \\\\\\+/ /___/~~~~~~~~|
                |                   |
                |-------------------|
                |    The Empress    |
                `-------------------´
                """,
                "Creativity, nurturing, and abundance in life."));

        cards.add(new Card("The Emperor", """
                .-------------------.
                |        IV         |
                |  Oo.---------.oO  |
                |  8    ^*^*^    8  |
                |  |    ('-')    |  |
                | o|  /--wvw--\\\\\\  |  |
                | +| /\\\\\\_  W    \\\\\\ |  |
                | ||/\\\\\\_ \\\\\\_    _/\\\\\\|  |
                | |/  /\\\\\\_ \\\\\\__/ _/\\\\\\  |
                | E__/ | \\\\\\____/| mm |
                | O..O( \\\\\\____/ )O..O|
                | (--)|   \\\\\\_/ / (--)|
                | |  ||__ \\\\\\/ / /|  ||
                | |  | \\\\\\ \\\\\\__/ / |  ||
                | |  |  \\\\\\|  |/  |  ||
                | |__|  </  \\\\\\>  |__||
                |                   |
                |-------------------|
                |    The Emperor    |
                `-------------------´
                """,
                "Structure, stability, and taking control of your life."));
        //fertig
        cards.add(new Card("The Hierophant", """
                .-------------------.
                |         V         |
                |                   |
                |       ._o_.       |
                |    m  O_o_O   +   |
                |   (/ _(o*o)_  +   |
                |||/ |\\\\\\_/| \\\\|    |
                |  /_/  o + o  \\\\\\E)|
                |  \\\\\\      |     |/|
                |   \\\\\\     +     | |
                |    \\\\\\_   |    _| |
                |     /_      _\\\\\\  |
                |     |        |    |
                |     |        |    |
                |     |        |    |
                |     |__d__b__|    |
                |                   |
                |-------------------|
                |   The Hierophant  |
                `-------------------´
                """,
                "Tradition, guidance, spiritual wisdom, and learning from a mentor."));

        cards.add(new Card("The Lovers", """
                .-------------------.
                |         VI        |
                |                   |
                | /W\\\\\\  {ooooo}  /W\\\\\\ |
                |    \\\\\\_(´-´*)_/    |
                |   ╰(  \\\\\\   /  )╯   |
                |    /   -o-   \\\\\\    |
                |   {           }   |
                |  ___ *     * ___  |
                | (`3`)   *   (´3´) |
                | /()()\\\\\\/   \\\\\\/|_|_|\\\\\\|
                |  \\\\\\ /         \\\\\\ /  |
                | (( |         | )) |
                |  |||         |||  |
                |  |||         |||  |
                |  b b         d d  |
                |                   |
                |-------------------|
                |    The Lovers     |
                `-------------------´
                """,
                "Love, harmony, relationships, and meaningful choices."));

        cards.add(new Card("The Chariot", """
                .-------------------.
                |        VII        |
                |   --------------  |
                |   |* */_*_\\\\\\* *|   |
                |   |_*/(-.-)\\\\\\*_|   |
                |   | __/\\\\\\ /\\\\\\__ |   |
                |   |(   [][][]   )|   |
                | o | \\\\\\|  []  |/ |   |
                |  \\\\\\| / ===== \\\\\\ |   |
                |   \\\\\\/ /     \\\\\\ \\\\\\|   |
                |   |E/_/_|_\\\\\\_\\\\3|   |
                |   |    >*<    |   |
                | <^v^> > * < <^v^> |
                | `_`\\\\\\  \\\\\\ /  /´_´\\\\\\ |
                | \\\\\\   /\\\\\\  *  /\\\\\\   / |
                | //||  )   (  ||\\\\\\\\ |
                |m/ m/mm     mm\\\\\\m \\\\\\m|
                |-------------------|
                |    The Chariot    |
                `-------------------´
                """,
                "Determination, willpower, victory, and overcoming obstacles."));
        //fertig
        cards.add(new Card("Strength", """
                .-------------------.
                |        VIII       |
                |                   |
                |       (X)         |
                |      @@@@@        |
                |     (0_0*)        |
                |/****              |
                |//|*  |\\\\\\\\\\       |
                |\\\\\\V  *  V/        |
                |     m   * m       |
                | /`@@´\\\\\\          |
                |   @ =+=@-----     |
                |    @@@@@@@    y ) |
                |     @@@@@@ ._///  |
                |       @@@ /  |||  |
                |       ////   mm/  |
                |      m/m/         |
                |-------------------|
                |     Strength      |
                `-------------------´
                """,
                "Courage, inner strength, patience, and self-control."));

        cards.add(new Card("The Hermit", """
               .-------------------.
               |         IX        |
               |           __      |
               | E\\\\\\\\\\   || /  \\`\\\\\\    |
               |_?_\\\\\\\\\\  ||(- -) \\\\\\   |
               ||*| \\\\\\\\\\/E \\\\\\  {  |   |
               |--- |\\\\\\    ||\\\\\\\\\\/   |   |
               |      \\\\\\   || \\\\\\/   |    |
               |     \\\\\\ || {    |   |
               |      \\\\\\||  {   |   |
               |       ||   {  |   |
               |       ||{   { |        |
               |       || {   {|   |
               |       ||  {   |   |
               |       ||   {  |   |
               |       ||    { |   |
               |       ||______/   |
               |-------------------|
               |     The Hermit    |
               \\`------------------´
               """,
                "Introspection, inner guidance, wisdom gained through solitude and reflection."));
        //fertig
        cards.add(new Card("Wheel of Fortune", """
                .-------------------.
                |         X         |
                |  _o_         _o_  |
                | (-_-)       (-_-) |
                |                   |
                |       _____       |
                |     .´  |  \\`.    |
                |    /\\\\\\ | /\\\\\\    |
                |   . *  \\\\\\|/  *.  |
                |   |-----+-----|   |
                |   . o /|\\\\\\  ^ .  |
                |    \\\\\\  / | \\\\\\  /|
                |     \\`.__|__.´    |
                |                   |
                |  _o_         _o_  |
                | (-_-)       (-_-) |
                |                   |
                |-------------------|
                | Wheel of Fortune  |
                `-------------------´
                """,
                "Change, cycles of fate, luck, and turning points beyond your control."));

        cards.add(new Card("Justice", """
                 .-------------------.
                 |  |      XI        |
                 |  |                |
                 |  |                |
                 |  |    ^*^*^       |
                 |  |    (-ω-)       |
                 |  +   /\\\\\\___/\\\\\\__    |
                 |  E--/  |  |   \\\\\\   |
                 |  \\\\\\)    |  |  (3   |
                 |   \\\\\\    |  | .-+-. |
                 |    \\\\\\__/  /  A   A |
                 |     |  \\\\\\ | (_) (_)|
                 |     |   \\\\\\|   |    |
                 |     /        \\\\\\    |
                 |    /          \\\\\\   |
                 |    ~~~~~~~~~~~~   |
                 |                   |
                 |-------------------|
                 |      Justice      |
                 `-------------------´
                """,
                "Fairness, truth, responsibility, and the consequences of your actions."));

        // fertig
        cards.add(new Card("The Hanged Man", """
                .-------------------.
                |        XII        |
                |--------| |o-------|
                |@~      | /|     ~@|
                |~       | ||      ~|
                |        | ||       |
                |   .------||-o     |
                |\\\\ \\\\\\--/_|        |
                |\\\\\\/\\\\\\/ \\         |
                | \\\\\\    /          |
                |      |    |       |
                |   /--/--\\\\\\       |
                |\\___/--\\\\\\___/     |
                |     .´(◕ ◕)\\`.    |
                |     ;  ###  ;     |
                |      \\`.| |.´     |
                |                   |
                |-------------------|
                |  The Hanged Man   |
                `-------------------´
                """,
                "Letting go, sacrifice, patience, and seeing things from a new perspective."));

        cards.add(new Card("Death", """
                .-------------------.
                |       XIII        |
                |           ______  |
                | ~.___    // ✿  |  |
                |  (X.x)  // ✿ ✿ |  |
                | / |||  //~~~~~~|  |
                | |   \\\\\\_//          |
                | |  \\\\\\__3 @@@@/\\\\\\@^  |
                |_(  |--@@@    o |  |
                |  \\\\\\ \\\\\\  \\`,   /\\\\\\| |  |
                |   \\\\\\ \\\\\\  \\`,.)  (.|  |
                |____||   )/        |
                |    |_> \\\\\\\\         |
                |      \\\\\\ /\\\\\\\\        |
                |      //  \\\\\\\\       |
                |      || D/        |
                |      ||           |
                |-------------------|
                |      Death        |
                \\`-------------------´
                """,
                "Transformation, endings that lead to new beginnings, and profound change."));

        cards.add(new Card("Temperance", """
                .-------------------.
                |        XIV        |
                |        ___        |
                |     A (   ) A     |
                |   /'-\\\\@@@@@/-' |
                |  /   @(-_-)@      |
                | /   w/\\\\\\___/\\\\w   \\\\\\ |
                |/  w/|   ^   |\\\\w  \\\\\\|
                | w/ w|    ( )|w \\\\w |
                |/ w  |( )  \\\\\\E| \\\\w \\\\\\|
                |w/   |3/   |     \\\\w|
                |      |    |   *+  |
                |^*^*^ |    | *     |
                |      |    |     * |
                |      /     \\\\\\ |
                |     /~~~~~~~\\\\\\|
                |                   |
                |-------------------|
                |    Temperance     |
                \\`-------------------´
                """,
                "Balance, moderation, harmony, and finding the middle path."));

        cards.add(new Card("The Devil", """
                .-------------------.
                |        XV         |
                |(                 )|
                |\\\\\\      <(_)>      /|
                |_\\`-(  (\\\\\\ V /)  )-´_|
                | WW-\\\\\\_(Φ._.Φ)_/--/ |
                |  |\\\\\\/ (.\\\\\\ /.) \\\\\\    |
                |  | | /--  --\\\\\\ \\\\\\   |
                |  \\\\\\__/(  .   )\\\\\\ \\\\\\  |
                |   (   \\\\\\---/  )\\\\\\ \\\\\\ |
                |   6\\\\\\ \\\\\\____/ /9 \\\\\\ \\\\\\|
                |    6\\\\\\ \\\\\\  / /9  LMM|
                |     6\\\\\\|  |/9      |
                | v   9 w  w 6   v  |
                | O  9 MM  MM 6  O  |
                |/|\\\\\\            /|\\\\\\ |
                | /\\\\\\             /\\\\\\ |
                |-------------------|
                |    The Devil      |
                \\`-------------------´
                """,
                "Temptation, unhealthy attachments, addiction, and feeling trapped by desires."));

        cards.add(new Card("The Tower", """
                .-------------------.
                |        XVI     /__|
                |    <*^       /__´ |
                |   <^ ( (   /_´   .|
                |     (_)) /´    .  |
                |      |     )  .  .|
                |  .   |    (_). .  |
                | .    |  (  |      |
                |.     | (_) |      |
                | . \\\\\\/ |     |      |
                |.  /  |     |\\\\\\/    |
                | -/\\\\\\  |     | \\\\\\    |
                | O    |     | /\\\\\\-  |
                |  .   |     |   O  |
                |     /\\\\\\  /\\\\\\ |      |
                |    /\\\\\\/\\\\\\/\\\\\\/\\\\\\/\\\\\\     |
                |   /\\\\\\/\\\\\\/\\\\\\/\\\\\\/\\\\\\/\\\\\\    |
                |-------------------|
                |     The Tower     |
                \\`-------------------´
                """,
                "Sudden change, chaos, revelation, and the collapse of false structures."));

        cards.add(new Card("The Star", """
                .-------------------.
                |        XVII       |
                |  *             *  |
                |       \\\\\\>/\\\\\\</      |
                | *    <=<  >=>   * |
                |       /v\\\\\\/v\\\\\\ *    |
                |    *   ___        |
                |       (･ω･)___    |
                | *    //( ( \\\\\\-\\\\\\\\   |
                |     //  \\\\\\.  \\\\\\ \\\\\\\\  |
                |   _// .--\\\\\\ / ) >D |
                |  ( )  | /-/ /b ~  |
                |~~~A~~~||~ |_/  ~  |
                |   ~  c_d ~~    ~  |
                |   ~      ~~~   ~  |
                |        ~~~    ~~~ |
                |                   |
                |-------------------|
                |     The Star      |
                \\`-------------------´
                """,
                "Hope, healing, renewal, and faith in the future."));

        cards.add(new Card("The Moon", """
                .-------------------.
                |        XVIII      |
                |                   |
                |      \\\\\\.' \\\\\\ './    |
                |     ~/    }  \\\\\\~   |
                |    -|     )´ω\\`|-  |
                |     ~\\\\\\    }  /~   |
                |      /\\`. /_.´\\\\\\    |
                |       *   *   *   |
                |   Ƹ̵̡Ӝ̵̨̄Ʒ   *   *     |
                |       *   *  Ƹ̵̡Ӝ̵̨̄Ʒ  |
                |     ʕ·_·ʔ         |
                |     (o o)         |
                |         =^･ｪ･^=   |
                |  U^ｪ^U   (m m)    |
                |  (m m)            |
                |       ᘛ⁐̤ᕐᐷ        |
                |-------------------|
                |     The Moon      |
                \\`-------------------´
                """,
                "Illusion, uncertainty, intuition, and hidden fears coming to the surface."));

        // fertig
        cards.add(new Card("The Sun", """
                .-------------------.
                |        XIX        |
                | *  *.       .*  * |
                |*  */    \\\\\\ * *   |
                |* * .  ʘ   ʘ  . *  |
                |*  *\\\\\\       /* * |
                | *  *\\`-.....-´*  o|
                |  *  *  *  *   //( |
                |*   *   *   * //  )|
                |   *    *    //(  (|
                |  *  ~___~  //  )_)|
                | *   (◠◡◠) //     |
                |*╰/\\\\\\╯@/\\\\\\_/|    |
                |_\\\\\\ _ /@   @/     |
                | ~~/ d/  @( o o|   |
                |  (     @  |/ /    |
                |  \\\\\\   ('')       |
                |-------------------|
                |      The Sun      |
                `-------------------´
                """,
                "Joy, success, vitality, and clarity after darkness."));

        cards.add(new Card("Judgement", """
                .-------------------.
                |        XX         |
                |                   |
                |  /W\\\\\\ @@@@@ /W\\\\\\    |
                |    @@(-ʖ-)@@      |
                |     @  \\\\\\\\\\ @       |
                |      ___\\\\\\\\\\        |
                |      )  )\\\\\\\\\\       |
                |     ( + ( \\\\\\\\\\      |
                |      )___) \\\\\\\\\\     |
                |            / \\\\\\    |
                |      O    . . .   |
                |  O  \\\\\\|/  . . . .  |
                | \\\\\\|/ / \\\\\\       O   |
                | / \\\\\\          \\\\\\|/  |
                |         \\\\\\o/  / \\\\\\  |
                |         / \\\\\\       |
                |-------------------|
                |     Judgement     |
                \\`-------------------´
                """,
                "Awakening, self-reflection, accountability, and a call to a higher purpose."));

        cards.add(new Card("The World", """
                .-------------------.
                |        XXI        |
                |(¬_¬ )        (･Θ･)|
                |     .o     o.     |
                |   .o         o.   |
                | .o     %%%%    o. |
                | o   ~%%(-.-)    o |
                | .      /   \\\\\\    . |
                | o   * /(   )\\\\\\ * o |
                | .   |// )  (\\\\\\\\| . |
                | o   d/ (  \\\\\\ )\\\\b o |
                | .   *   \\\\\\  \\\\\\| * . |
                | o       /| |    o |
                | .       |/\\\\\\|    . |
                |  o      b  b   o  |
                |   \\`o . . . . o´   |
                |(ˆ(oo)ˆ)    (´(ｴ)ˋ)|
                |-------------------|
                |     The World     |
                \\`-------------------´
                """,
                "Completion, fulfillment, achievement, and the end of a major journey."));
        //fertig
        cards.add(new Card("Ace of Wands", """
                .-------------------.
                |     *  *          |
                |      *( ) *       |
                |     * | }/        |
                |     * | |   *     |
                |       { |   __.   |
                |       | | .( _).  |
                |    *  | / ( ( _)  |
                |  *   || * \\ __ ). |
                |      _|p.   (_  _)|
                |   ( |\\\\\\  (  ))   |
                |   (\\ _d  )--/ __) |
                |   (\\ _d____(_)    |
                |   (\\ _d ._(_  )./ |
                |       || (__ _)_) |
                |       **   (__)   |
                |                   |
                |-------------------|
                |    Ace of Wands   |
                `-------------------´
                """,
                "Inspiration, creativity, new opportunities, and the spark of action."));

        //fertig
        cards.add(new Card("Three of Wands", """
                .-------------------.
                |        III        |
                |                *  |
                |   *            |  |
                |   |          * |  |
                |   |    __    | |  |
                |   |   (  )   | |  |
                |   |   /==L___|_|  |
                |   |  / \\___|_3    |
                |   | /   \\ | | |   |
                |   | |     _| | |  |
                |   | |      | | |  |
                |   | ||     | | |  |
                |   | || | | / | |  |
                |   |  | | ||  | |  |
                |   |  |_L_L/  | *  |
                |   *    d b   |    |
                |              *    |
                |                   |
                `-------------------´
                """,
                "Expansion, long-term planning, progress, and looking toward future possibilities."));

        //fertig
        cards.add(new Card("Four of Wands", """
                .-------------------.
                |         IV        |
                |  *  *        *  * |
                | *|* |        | *|*|
                | {|~*|~      ~|*~|}|
                |  |~{|*~~*~~*~|}~| |
                |  | ~|~*~~*~~*|~ | |
                |  |  |        |  | |
                |  |  |        |  | |
                |  |  |        |  | |
                |  |  |        |  | |
                |  |  |        |  | |
                |  |  |* o  O *|  | |
                |  |/\\\\\\|/  |     | |
                |  |  |  |  |  |  | |
                |  |  |  /  /\\\\\\    |
                |  |  | /  V  \\\\\\   |
                |                   |
                |                   |
                `-------------------´
                """, "Celebration, stability, harmony"));
    }

}