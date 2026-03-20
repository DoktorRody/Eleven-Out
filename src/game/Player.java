package game;

import java.util.ArrayList;
import java.util.Optional;

public class Player {
    private ArrayList<Card> hand = new ArrayList<>();
    private Deck deck;
    private final int howManyDraws = 3;

    public Player (int cardsPerPlayer, Deck deck){
        this.deck = deck;
        for (int i = 0; i < cardsPerPlayer; i++)
            hand.add(deck.draw().orElseThrow());
    }

    public void makeTurn (){
        for(int i = 0; i < howManyDraws; i++){
            if(!containsPlayable()){
                Optional<Card> opt = deck.draw();
                opt.ifPresent(hand::add);
            } else{
                break;
            }
        }
        if(!containsPlayable())
            return;

        while(wannaPlay() && containsPlayable()){
            playCard(chooseCard(7,Color.RED).get());
        }
    }

    private void playCard (Card cardToPlay){
        if(hand.contains(cardToPlay)){
            if (deck.isPlayed(cardToPlay.getPrevious()) || cardToPlay.getPrevious() == null){
                hand.remove(cardToPlay);
                deck.addToPlayedCard(cardToPlay);
            }
            else {
                throw new RuntimeException("previous card is not played");
            }
        } else {
            throw new RuntimeException("card is not in the hand");
        }
    }

    private boolean containsPlayable (){
        boolean anyPlayableCard = false;
        for (Card c:hand){
            anyPlayableCard = anyPlayableCard || deck.isPlayed(c.getPrevious()) || c.getPrevious() == null;
        }
        return anyPlayableCard;
    }

    private boolean wannaPlay(){
        return false;
    }

    private Optional<Card> chooseCard(int number, Color color){
        Card found = null;
        for (Card c:hand){
            if(number == c.getNumber() && color.equals(c.getColor()))
                found = c;
        }
        return Optional.ofNullable(found);
    }

    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        for (Card c : hand) {
            s.append(c.toString());
        }
        return s.toString();
    }
}
