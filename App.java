package week06;

/* ASSIGNMENT INSTRUCTIONS:
For this project you will be creating an automated version of the classic card game WAR, using classes and objects.

Here are some tips and suggestions as you proceed:
1. You will create Classes with fields & methods for the following:
- Card
- Deck
- Player

2. You will create an application class, App, which has a main method and will use the classes above to accomplish the goal of this project, 
instantiating each of the objects as needed.
We suggest one Deck, with 52 Cards, and 2 Players.  Remember to create getters, setters, and constructors for each of these.

3. As your Final Java Project, this assignment will be written in Java, and will use much of what you have learned so far, 
including variables, loops, methods, classes, instantiation of objects, and more.

4. Start with the basics. Follow the instructions. 

Remember: this project is a simple, automated version of the card game WAR. The idea is to have it run automatically.  

Create a class called App with a main method.
a) Instantiate a Deck and two Players, call the shuffle method on the deck.
b) Using a traditional for loop, iterate 52 times calling the Draw method on the other player each iteration using the Deck you instantiated.
c) Using a traditional for loop, iterate 26 times and call the flip method for each player.
d) Compare the value of each card returned by the two player’s flip methods. Call the incrementScore method on the player whose card has the higher value.
e) After the loop, compare the final score from each player.
f) Print the final score of each player and either “Player 1”, “Player 2”, or “Draw” depending on which score is higher or if they are both the same.

Tips: Printing out information throughout the game adds value including easier debugging as you
progress and a better user experience.
a) Using the Card describe() method when each card is flipped illustrates the game play.
b) Printing the winner of each turn adds interest.
c) Printing the updated score after each turn shows game progression.
d) At the end of the game: print the final score of each player and the winner’s name or “Draw” if the result is a tie.
 */

public class App {

	public static void main(String[] args) {
		/*
		 Main method that instantiates everything, shuffles the deck, deals cards (using loops), 
		 simulates rounds, compares values, updates scores, and prints results.
		 The main loop deals 52 cards to two player
		 then simulates 26 rounds of flipping each player’s top card. 
		 Each round, compare the values, increment the score for the higher one. 
		 Then print who won each round.
		*/
		
		//Instantiate Deck and Players: Create one deck of 52 cards and two players.
		Deck deck = new Deck();
		Player player1 = new Player();
		Player player2 = new Player();
		
		//Shuffle the Deck: Call the shuffle method on the deck to randomize the order.
		deck.shuffle();
		
		//Deal Cards: Deal all 52 cards to the two players, alternating between them (each player gets 26 cards).
		for (int i = 1; i <27; i++) {  //Deal one card to each player 26 times.
				player1.hand.add(deck.draw());
				player2.hand.add(deck.draw());
		} //end of for
		
		//The instructions stated to create a describe() method in the Player class
		//but did not state how or where to use it, so I call it here after the cards are dealt
		//to display the hands of both players.
		player1.describe("Player 1");
		System.out.println();
		player2.describe("Player 2");
		System.out.println("\n-----------------------------\n");
		
		//Simulate 26 Rounds.
		 for (int i = 0; i < 26; i++) {
	            Card card1 = player1.flip();  //Each player reveals their top card using flip().
	            Card card2 = player2.flip();
	            System.out.println("Round " + (i + 1));
	            System.out.println();
	            System.out.println("Player 1 shows " + card1.describe()); //Show the top card for each player.
	            System.out.println("Player 2 shows " + card2.describe());
	            if (card1.getValue() > card2.getValue()) {  //Compare the values of the flipped cards.
	                player1.incrementScore(player1.getScore());  //Increment the score of the player with the higher value card.
	                System.out.println("~ Player 1 wins this round! ~");  //Print information about the round (cards played, winner, updated scores).
	            } else if (card2.getValue() > card1.getValue()) {
	                player2.incrementScore(player2.getScore());
	                System.out.println("~ Player 2 wins this round! ~");
	            } else {
	                System.out.println("~ It's a tie this round! ~");
	            }  //end of if- else if
	            System.out.println();
	            System.out.println("Score for Player 1: " + player1.getScore());
	            System.out.println("Score for Player 2: " + player2.getScore());
	            System.out.println("-----------------------------\n");
		 } //end of for
		 
		
        // Print the final score of each player and either “Player 1”, “Player 2”, or “Draw” depending on score.
        System.out.println("    *** FINAL SCORES ***");
        System.out.println("\tPLAYER 1: " + player1.getScore());
        System.out.println("\tPLAYER 2: " + player2.getScore());
        if (player1.getScore() > player2.getScore()) {  // Compare the final score from each player.
            System.out.println("~~ PLAYER 1 WINS THE GAME! ~~");
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("~~ PLAYER 2 WINS THE GAME! ~~");
        } else {
            System.out.println("The Game is s a Draw!");
        } //end of if- else if
		
	} //end of main

} //end of App class
