package players;

import game.Card;
import game.Color;
import game.Deck;

import java.util.Optional;
import java.util.Scanner;

public class CommandLineHuman extends Player{
    private boolean wannaPlay = true;
    private static final Scanner sc = new Scanner(System.in);
    boolean forcedToPlay = true;

    public CommandLineHuman(int cardsPerPlayer, Deck deck){
        super(cardsPerPlayer, deck);
    }

    @Override
    public void makeTurn (){
        wannaPlay = true;
        for(int i = 0; i < HOW_MANY_DRAWS; i++){
            if(!containsPlayable()){
                Optional<Card> opt = deck.draw();
                opt.ifPresent(hand::add);
            } else{
                break;
            }
        }
        if(!containsPlayable())
            return;

        forcedToPlay = true;
        while (wannaPlay() && containsPlayable()) {
            sortHand();
            System.out.println(this + "Write Number and Color of card, if your done write No");
            String input = sc.nextLine();
            if (input.equals("No")) {
                if (forcedToPlay) {
                    System.out.println("you need to Play at least one Card");
                } else {
                    wannaPlay = false;
                }
            } else {
                String[] parts = input.split(" ");
                chooseCard(Integer.parseInt(parts[0]), Color.valueOf(parts[1].toUpperCase()))
                        .ifPresentOrElse(
                                (card) -> {
                                    this.playCard(card);
                                    forcedToPlay = false;
                                },
                                () -> System.out.println("You don't have that card in your hand!")
                        );
            }
        }
    }

    protected boolean wannaPlay() {
        return wannaPlay;
    }
}
