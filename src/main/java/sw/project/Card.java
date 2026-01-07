package sw.project;


import java.util.Random;

;



public class Card {
    private final String name;
    private final String image;
    private CardOrientation cardOrientation;

    public Card(String name, String image) {
        this.name = name;
        this.image = image;
    }


    public String getName (){
        return name;
    }

    public String getImage (){
        return image;
    }

    public CardOrientation getOrientation (){
        return cardOrientation;
    }
    public void setOrientation () {
        Random r = new Random();
        int orientation = r.nextInt(2); // a number between 1 and 0
        if (orientation == 0) {
            cardOrientation = CardOrientation.UP;
        }else {
            cardOrientation = CardOrientation.DOWN;
        }

    }

}
