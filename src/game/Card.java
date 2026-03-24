package game;

//build as a linked list referencing the card that has to be played before our
//current one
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

    //makes cards sortable first sort by colors according the order in Color
    //then by numbers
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

    //prints the number in the according color
    @Override
    public String toString(){
        return new Ansi(color.getAnsiCode()).colorize(String.valueOf(number)) + " ";
    }

    public String colorize(Ansi extra) {
        return extra.and(new Ansi(color.getAnsiCode())).colorize(String.valueOf(number)) + " ";
    }

    public String debugString(){
        if (previous == null)
            return ("number: ") + (number) + ("  color: " ) + (color) + ("  Starting Number\n");
        else
            return ("number: ") + (number) + ("  color: " ) + (color) + ("  prevNumber: ") + (previous.getNumber()) + ("  prevColor: ") + (previous.getColor()) + ("\n");
    }
}
