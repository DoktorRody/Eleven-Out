package game;

public class Card implements Comparable<Card>{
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
    public int compareTo(Card other) {
        if(this.color.ordinal() < other.getColor().ordinal())
            return -1;
        if(this.color.ordinal() > other.getColor().ordinal())
            return 1;
        if(this.color.ordinal() == other.getColor().ordinal()) {
            if (this.number < other.getNumber())
                return -1;
            if (this.number == other.getNumber())
                return 0;
            return 1;
        }
        return 0;
    }

    @Override
    public String toString(){
        if (previous == null)
            return ("number: ") + (number) + ("  color: " ) + (color) + ("  Starting Number\n");
        else
            return ("number: ") + (number) + ("  color: " ) + (color) + ("  prevNumber: ") + (previous.getNumber()) + ("  prevColor: ") + (previous.getColor()) + ("\n");
    }
}
