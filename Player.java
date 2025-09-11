package week06;

import java.util.ArrayList;
import java.util.List;

public class Player {
	
	//Fields:
	//hand (List of Card)
	List<Card> hand = new ArrayList<Card>();
	//score (set to 0 in the constructor)
	private int score = 0;  //private because can be accessed by getter/setter
	//name - Player 1 or Player 2
	private String name = "";
	
	//Methods
	
	//Getters and Setters were not specified in the instructions about this class
	//but adding them so can make the fields private as a best practice
	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}
	
	//describe (prints out information about the player and calls the describe method for each card in the hand List)
	public void describe (String inputName) {
		this.name = inputName;
		System.out.println(name + " hand: ");
		for (Card card : hand) {
			System.out.println(card.describe());
		}
	}
	
	//flip (removes and returns the top card of the Hand)
	public Card flip () {
		Card card = hand.remove(0);
		return card;
	}
	
	//draw (takes a deck as an argument and calls the draw method on the deck, adding the returned Card object to the hand Array List)
	public Card draw (Deck deck) {
		Card card = deck.draw();
		hand.add(card);
		return card;
	}
	
	//incrementScore (adds 1 to the winning Player’s score field)
	public void incrementScore (int score) {
		this.setScore(this.getScore() + 1);
	}

}  //end of Player class
