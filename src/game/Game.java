package game;

import players.CommandLineHuman;

//Main Class, that hosts a game
public class Game {
    public static void main(String[] args) {
        Deck d = new Deck(11);
        CommandLineHuman h1 = new CommandLineHuman(20,d);
        CommandLineHuman h2 = new CommandLineHuman(20,d);

        //needs logik for how begins

        //false: h1 true: h2
        boolean turn = false;
        while (!h1.getHand().isEmpty() && !h2.getHand().isEmpty()){
            if(turn){
                System.out.println();
                System.out.println("Player 2s turn");
                h2.makeTurn();
            }
            else {
                System.out.println();
                System.out.println("Player 1s turn");
                h1.makeTurn();
            }
            turn = !turn;
        }
        if(h1.getHand().isEmpty())
            System.out.println("player 1 won");
        if(h2.getHand().isEmpty())
            System.out.println("player 2 won");
    }
}
