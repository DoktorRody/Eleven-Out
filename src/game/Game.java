package game;

public class Game {
    public static void main(String[] args) {
        Deck d = new Deck(11);
        System.out.println(d.toString());
        Player p = new Player(20,d);
    }
}
