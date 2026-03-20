package game;

public class Card {
    private final Card previous;
    private final int number;
    private final Color color;

    public Card(Card previous, int number, Color color) {
        this.previous = previous;
        this.number = number;
        this.color = color;
    }

    public Card getPrevious() { return previous; }
    public int getNumber() { return number; }
    public Color getColor() { return color; }

    @Override
    public String toString(){
        if (previous == null)
            return ("number: ") + (number) + ("  color: " ) + (color) + ("  Starting Number\n");
        else
            return ("number: ") + (number) + ("  color: " ) + (color) + ("  prevNumber: ") + (previous.getNumber()) + ("  prevColor: ") + (previous.getColor()) + ("\n");
    }
}
