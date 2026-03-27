package game;

import players.CommandLineHuman;
import players.EasyBot;
import players.Player;
import java.util.ArrayList;
import java.util.Scanner;

//holds static Methods to set up a game
public class GameSetup {
    private ArrayList<Player> players;
    private Deck deck;

    //tells you how many card are handed out depending on the number of players
    //0 means not a valid number of players
    private static final int[] numberOfCards = {0,0,20,20,15,12,10};
    private static final Scanner sc = new Scanner(System.in);

    public GameSetup(ArrayList<Player> players, Deck deck){
        this.players = players;
        this.deck = deck;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public Deck getDeck() {
        return deck;
    }

    public static GameSetup setupCommandLine(){
        Deck d = new Deck(11);

        //Command line shenanigan
        ArrayList<Player> Players = new ArrayList<>();
        System.out.println("How many Players are there?");
        String numberOfHumans = sc.nextLine();
        System.out.println("How many Bots are there?");
        String numberOfBots = sc.nextLine();
        int numberOfPlayers = Integer.parseInt(numberOfHumans) + Integer.parseInt(numberOfBots);

        //creating the players
        for(int i = 0;i < Integer.parseInt(numberOfHumans);i++){
            Players.add(new CommandLineHuman(numberOfCards[numberOfPlayers],d));
        }
        for(int i = 0;i < Integer.parseInt(numberOfBots);i++){
            //for now change the bot here
            Players.add(new EasyBot(numberOfCards[numberOfPlayers],d));
        }
        return new GameSetup(Players,d);
    }
}
