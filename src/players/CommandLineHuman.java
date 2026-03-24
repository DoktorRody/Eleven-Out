package players;

import game.Ansi;
import game.Card;
import game.Color;
import game.Deck;

import java.util.Collections;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

//a player that interacts with the game in the command line
public class CommandLineHuman extends Player{
    private static final Scanner sc = new Scanner(System.in);
    private boolean wannaPlay = true;
    boolean forcedToPlay = true;

    public CommandLineHuman(int cardsPerPlayer, Deck deck){
        super(cardsPerPlayer, deck);
    }

    //commandline implementation of make turn, can take the input via scanner and
    //prints if you are doing something incorrectly, you need to play 1 time logik
    @Override
    public void makeTurn (){
        showPlayedCards();
        wannaPlay = true;

        int draws = 0;
        while(!containsPlayable() && draws < HOW_MANY_DRAWS){
            Optional<Card> opt = deck.draw();
            opt.ifPresent(hand::add);
            draws++;
        }
        if(draws > 0 && containsPlayable())
            System.out.println("drew " + draws + " times");

        if(!containsPlayable()) {
            System.out.println("drew " + HOW_MANY_DRAWS + " times, but still cant play\n" + this);
            return;
        }

        forcedToPlay = true;
        while (wannaPlay() && containsPlayable()) {
            System.out.println(this + "\nWrite Number and Color of card, if your done write No");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("No")) {
                if (forcedToPlay) {
                    System.out.println("you need to Play at least one Card");
                } else {
                    wannaPlay = false;
                }
            } else {
                String[] parts = input.split(" ");
                try {
                    chooseCard(Integer.parseInt(parts[0]), Color.valueOf(parts[1].toUpperCase()))
                            .ifPresentOrElse(
                                    (card) -> {
                                        this.playCard(card);
                                        forcedToPlay = false;
                                    },
                                    () -> System.out.println("You don't have that card in your hand!")
                            );
                } catch (NumberFormatException e){
                    System.out.println(parts[0] + " is not a valid input\n");
                } catch (IllegalArgumentException e){
                    System.out.println(parts[1] + " is not a valid input\n");
                }
            }
        }
    }

    //shows the maximum and minimum and the card in the middle
    @Override
    public void showPlayedCards(){
        if(deck.getPlayedCards().isEmpty()){
            System.out.println("nothing played yet");
            return;
        }
        System.out.println("Deck:");
        deck.getPlayedCards().stream()
                .collect(Collectors.groupingBy(Card::getColor))
                .forEach((color, cards) -> {
                    Card min = Collections.min(cards);
                    Card max = Collections.max(cards);
                    Card starting = cards.stream()
                            .filter(c -> c.getPrevious() == null)
                            .findFirst()
                            .orElse(null);
                        System.out.println(min + "- " + starting + "- " + max);
                });
    }

    protected boolean wannaPlay() {
        return wannaPlay;
    }

    @Override
    public String toString(){
        sortHand();
        StringBuilder s = new StringBuilder();
        for (Card c : hand) {
            //underline the playable Cards
            if(deck.isPlayed(c.getPrevious()) || c.getPrevious() == null){
                s.append((c.colorize(Ansi.Underline)));
            }
            else {
                s.append(c.toString());
            }
        }
        return s.toString();
    }
}
