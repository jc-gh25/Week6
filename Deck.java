package week06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
	
	//Fields
	//cards (List of Card)
	private List<Card> cards = new ArrayList<Card>();
	
	//In the constructor, when a new Deck is instantiated, the Cards field should be populated with the standard 52 cards.
	Deck() {
		String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
		String[] cardName = {"Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King", "Ace"};
		for (String suit : suits) {  //for each suit
			int count = 2;  //starting at 2 because the card values do
			for (String item : cardName) {  //for each type of card in a suit
				Card card = new Card(item, suit, count);  //count variable also is the card's value that will be compared to other player's card
				this.cards.add(card);
				count++;
			}
		}
	}
	
	//Methods
	
	//Getters and Setters
	public List<Card> getCards() {
		return cards;
	}

	public void setCards(List<Card> cards) {
		this.cards = cards;
	}
	
	//shuffle (randomizes the order of the cards)
	public void shuffle() {
		Collections.shuffle(this.cards);  //built in method makes this easy to do
	}
	
	//draw (removes and returns the top card of the Cards field)
	public Card draw() {
		Card card = cards.remove(0);
		return card;
	}
	
}  //end of Deck class
