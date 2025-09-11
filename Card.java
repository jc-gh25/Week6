package week06;

public class Card {
	
	//Fields:
	//value (contains a value from 2-14 representing cards 2 to Ace)
	private int value;  //private because can be modified by setter
	//name (e.g. Ace, Two, King)
	private String name;
	//also organizing by suit so I can picture it better
	private String suit; 
	
	
	//Constructor
	Card(String name, String suit, int value) {
		this.name = name;
		this.suit = suit;  
		this.value = value;
	}
	
	//Methods
	
	//Getters and Setters
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSuit() {
		return this.suit;
	}

	public void setSuit(String suit) {
		this.suit = suit;
	}

	public int getValue() {
		return this.value;
	}

	public void setValue(int value) {
		this.value = value;
	}
	
	//describe (prints out information about a card)
	public String describe() {
		String description = this.name + " of " + this.suit + " - value: " + this.value;
		return description;
	}

} //end of Card class
