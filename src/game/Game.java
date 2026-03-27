package game;

import players.CommandLineHuman;
import players.Player;

import java.util.ArrayList;
import java.util.Scanner;

//Main Class, that hosts a game
public class Game {
    public Game (GameSetup setup){

        //find who is starting
        int starting = 0;
        for(Color c:Color.values()) {
            if(starting != 0)
                break;
            for (int i = 0; i < setup.getPlayers().size(); i++) {
                if (setup.getPlayers().get(i).chooseCard(11, c).isPresent()) {
                    starting = i;
                }
            }
        }

        //run the game
        boolean running = true;
        while (running){
            setup.getPlayers().get(starting).makeTurn();
            if(setup.getPlayers().get(starting).handIsEmpty()){
                running = false;
                System.out.println("Player " + starting + " won");
            }

            starting = (starting + 1) %  setup.getPlayers().size();
        }
    }


    public static void main(String[] args) {
        GameSetup setup = GameSetup.setupCommandLine();
        Game g = new Game(setup);
    }
}
