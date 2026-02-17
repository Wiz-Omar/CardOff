package com.Cards.CardOff;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Test {
    public static void main(String[] args)
    {
        System.out.println("cards");
    }
}

class Player {
    //Initializes with one instance of Hand and one instance of Floor
    private Floor floor;
    private Hand hand;
    public Player(int[] startingCardsIds){
        floor = new Floor();
        hand = new Hand(startingCardsIds);
    }

    public boolean placeCard(int cardId){
        boolean cardFound = false;


        //boolean cardPlaced = floor.addCard(card);
        //boolean cardRemovedFromHand = hand.removeCard(card);

        //return cardPlaced && cardRemovedFromHand;
        return true;
    }

    public boolean removeCardFromHand(Card card){
        if(hand.removeCard(card)){ //send card to floor
            floor.removeCard(card);
            return true;
        }else if(floor.removeCard(card)){
                return true;
        }else{
            return false;
        }
    }

    public boolean removeCardFromFloor(int cardId){
        //floor.removeCard(cardId)
        return true;
    }
}

class Floor {
    private List<Card> floorCards;
    public Floor(){
        floorCards = new ArrayList<Card>();
    }

    public boolean removeCard(Card card){
        return floorCards.remove(card);
    }

    public boolean addCard(Card card){
        return floorCards.add(card);
    }

    public int getTotalCardHealth(){
        int sum = 0;
        for (Card card: floorCards){
            sum += card.getHealth();
        }

        return sum;
    }
}

class Hand {
    //Initializes with five card objects
    private List<Card> cardsInHand;
    public Hand(int[] startingCardsIds){
        cardsInHand = new ArrayList<Card>();
        for(int i=0; i<startingCardsIds.length; i++){
            cardsInHand.add(new Card(startingCardsIds[i]));
        }
    }

    public boolean addCard(Card card){
        return cardsInHand.add(card);
    }

    public boolean removeCard(Card card){
        return cardsInHand.remove(card);
    }
}

class Graveyard {
    private List<Card> graveyardCards;
    public Graveyard(){
        graveyardCards = new ArrayList<Card>(); 
    }

    public boolean addCard(Card card){
        return graveyardCards.remove(card);
    }
}

class Card {
    private int health;
    private int attackPower;
    private int cardId;
    private String cardName;
    public Card(int id){
        //get card from a list of available cards with default starting values from json file
        health = 5;
        attackPower = 5;
        cardId = id;
        //cardname = cards_json.get(id) get name from json based on id;
    }

    public int getHealth(){
        return health;
    }

    public int getAttackPower(){
        return attackPower;
    }

    public String getCardName(){
        return cardName;
    }

    @Override
    public boolean equals(Object card){
        if (!(card instanceof Card)) {
            return false;
        }
        if (card == this) {
            return true;
        }
        Card validatedCard = (Card) card;
        return validatedCard.getCardName().equals(this.getCardName());
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.cardId);
    }
}