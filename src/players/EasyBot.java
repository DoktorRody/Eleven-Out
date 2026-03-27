package players;

import game.Deck;

public class EasyBot extends Player{

    public EasyBot(int cardsPerPlayer, Deck deck){
        super(cardsPerPlayer, deck);
    }

    @Override
    protected boolean wannaPlay() {
        return false;
    }

    @Override
    public void showPlayedCards() {

    }
}
