package players;

import game.Card;
import game.Deck;
import game.Color;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public abstract class Player {
    protected ArrayList<Card> hand = new ArrayList<>();
    protected Deck deck;
    protected static final int HOW_MANY_DRAWS = 3;
    boolean forcedToPlay = true;

    public Player (int cardsPerPlayer, Deck deck){
        this.deck = deck;
        for (int i = 0; i < cardsPerPlayer; i++)
            hand.add(deck.draw().orElseThrow());
    }

    //turn method consisting of first drawing if you have to, and even skipping when 3
    //are drawn, and the asking which card the player wants to play, until he is done
    public void makeTurn (){
        showPlayedCards();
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

        //no way of not playing here
        while(wannaPlay() && containsPlayable()){
            playCard(chooseCard(7, Color.RED).orElseThrow());
        }
    }

    public void sortHand(){
        Collections.sort(hand);
    }

    //gets a card as input, checks if its playable and then removes it form hand and
    //adds it to the played cards
    protected void playCard (Card cardToPlay){
        if(hand.contains(cardToPlay)){
            if (deck.isPlayed(cardToPlay.getPrevious()) || cardToPlay.getPrevious() == null){
                hand.remove(cardToPlay);
                deck.addToPlayedCard(cardToPlay);
            }
            else {
                System.out.println("previous card is not played");
            }
        } else {
            System.out.println("card is not in the hand");
        }
    }

    //checks if a hand has a playable card
    protected boolean containsPlayable (){
        boolean anyPlayableCard = false;
        for (Card c:hand){
            anyPlayableCard = anyPlayableCard || deck.isPlayed(c.getPrevious()) || c.getPrevious() == null;
        }
        return anyPlayableCard;
    }

    //supposed to be overwritten decides if more cards should be played
    protected abstract boolean wannaPlay();

    //takes the numbers and color of an input and gives us the actual card from
    //the hand
    public Optional<Card> chooseCard(int number, Color color){
        Card found = null;
        for (Card c:hand){
            if(number == c.getNumber() && color.equals(c.getColor()))
                found = c;
        }
        return Optional.ofNullable(found);
    }

    public boolean handIsEmpty(){
        return hand.isEmpty();
    }

    public abstract void showPlayedCards();


    //Debugging methods
    @Override
    public String toString(){
        sortHand();
        StringBuilder s = new StringBuilder();
        for (Card c : hand) {
            s.append(c.toString());
        }
        return s.toString();
    }

    public List<Card> getHand() {
        return Collections.unmodifiableList(hand);
    }

    //checks if 2 hands hold any same cards
    public static boolean compareHands(ArrayList<Card> hand1, ArrayList<Card> hand2){
        for(Card c:hand1){
            if(hand2.contains(c))
                return true;
        }
        return false;
    }
}
