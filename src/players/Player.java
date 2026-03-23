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

    public void makeTurn (){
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

    protected boolean containsPlayable (){
        boolean anyPlayableCard = false;
        for (Card c:hand){
            anyPlayableCard = anyPlayableCard || deck.isPlayed(c.getPrevious()) || c.getPrevious() == null;
        }
        return anyPlayableCard;
    }

    protected abstract boolean wannaPlay();

    protected Optional<Card> chooseCard(int number, Color color){
        Card found = null;
        for (Card c:hand){
            if(number == c.getNumber() && color.equals(c.getColor()))
                found = c;
        }
        return Optional.ofNullable(found);
    }



    //Debugging methods
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        for (Card c : hand) {
            s.append(c.toString());
        }
        return s.toString();
    }

    public List<Card> getHand() {
        return Collections.unmodifiableList(hand);
    }

    public static boolean compareHands(ArrayList<Card> hand1, ArrayList<Card> hand2){
        for(Card c:hand1){
            if(hand2.contains(c))
                return true;
        }
        return false;
    }
}
