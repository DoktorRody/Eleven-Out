package game;

import java.util.*;

public class Deck {

    //create a deck with a staring Number, around wich you go up or down
    private final Card[] deck;
    private final ArrayList<Card> shuffledDeck;
    private Set<Card> playedCards;
    private final int numberOfColors;
    private final int cardsPerColor;
    private final int startingNumber;



    public Deck(int startingNumber) {
        //create variables. the game is 1 based, but the array is 0 based
        this.startingNumber = startingNumber;
        numberOfColors = Color.values().length;
        cardsPerColor = (startingNumber - 1) * 2;
        deck = new Card[numberOfColors * cardsPerColor];
        playedCards = new HashSet<>();

        //fill the deck
        for (int j = 0; j < numberOfColors; j++) {
            deck[j*cardsPerColor + startingNumber - 1] = new Card(null,startingNumber, Color.values()[j]);

            //going down to 1
            for (int i = startingNumber - 1; i > 0; i--) {
                deck[j*cardsPerColor + i - 1] = new Card(deck[j*cardsPerColor + i],i, Color.values()[j]);
            }

            //going up to card per color
            for (int i = startingNumber + 1; i <= cardsPerColor;i++){
                deck[j*cardsPerColor + i - 1] = new Card(deck[j*cardsPerColor + i -2],i, Color.values()[j]);
            }
        }

        shuffledDeck = new ArrayList<>(Arrays.asList(deck));
        Collections.shuffle(shuffledDeck);
    }

    //draws a card if there are any left
    public Optional<Card> draw(){
        if (shuffledDeck.isEmpty())
            return Optional.empty();
        return Optional.of(shuffledDeck.removeLast());
    }

    //adds a card to the played cards pile if it not already in there
    public void addToPlayedCard(Card playedCard){
        if(!playedCards.contains(playedCard))
            playedCards.add(playedCard);
        else throw new RuntimeException("Card is already played");
    }

    public boolean isPlayed(Card card){
        return playedCards.contains(card);
    }

    public Set<Card> getPlayedCards() {
        return playedCards;
    }

    public int getStartingNumber() {
        return startingNumber;
    }

    //Debugging Methods
    protected void printShuffledDeck(){
        StringBuilder s = new StringBuilder();
        for (Card c : shuffledDeck) {
            s.append(c.toString());
        }
        System.out.println(s);
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (Card c : deck) {
            s.append(c.toString());
        }
        return s.toString();
    }
}
