package week06;
//version 1

import java.util.Scanner;

public class GameBoard {
    private String[] values = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
    private int player = 1;
    private boolean gameOver = false;
    private boolean gameWon = false;
    private int winner = 0;
    private int total1Wins = 0;
    private int total2Wins = 0;
    private Scanner sc = new Scanner(System.in);

    public void gameLoop() {
        while (!gameOver) {
        	showGameBoard();
            int choice = sc.nextInt();
            if (updateValues(choice)) {
                analyzeGameBoard();
                if (!gameOver) {
                    player = player == 1 ? 2 : 1; // Switch player
                }
            }
        }
        showGameOver();
    }

    private boolean updateValues(int choice) {
        if (choice < 1 || choice > 9) {
            System.out.println("Please enter a number between 1 and 9");
            return false;
        }
        if (values[choice - 1].equals("X") || values[choice - 1].equals("O")) {
            System.out.println("That position is already taken!");
            return false;
        }

        values[choice - 1] = player == 1 ? "X" : "O";
        return true;
    }

    private void analyzeGameBoard() {
        analyzeRows();
        analyzeColumns();
        analyzeDiagonals();

        if (!gameWon) {
            boolean isDraw = true;
            for (String value : values) {
                if (value.matches("[1-9]")) {
	                isDraw = false;
	                break;
                }
            }
            if (isDraw) {
                gameOver = true;
            }
        }
    }

    private void analyzeRows() {
        checkWin(0, 1, 2);
        checkWin(3, 4, 5);
        checkWin(6, 7, 8);
    }

    private void analyzeColumns() {
        checkWin(0, 3, 6);
        checkWin(1, 4, 7);
        checkWin(2, 5, 8);
    }

    private void analyzeDiagonals() {
        checkWin(0, 4, 8);
        checkWin(2, 4, 6);
    }

    private void checkWin(int a, int b, int c) {
        if (values[a].equals("X") && values[b].equals("X") && values[c].equals("X")) {
            gameWon = true;
            gameOver = true;
            winner = 1;
            total1Wins ++;
        } else if (values[a].equals("O") && values[b].equals("O") && values[c].equals("O")) {
            gameWon = true;
            gameOver = true;
            winner = 2;
            total2Wins ++;
        }
    }

    private void showGameBoard() {
        System.out.println("-------------");
        System.out.println("| " + values[0] + " | " + values[1] + " | " + values[2] + " |");
        System.out.println("-------------");
        System.out.println("| " + values[3] + " | " + values[4] + " | " + values[5] + " |");
        System.out.println("-------------");
        System.out.println("| " + values[6] + " | " + values[7] + " | " + values[8] + " |");
        System.out.println("-------------");
        if (player == 1) {
        	System.out.print("Player 1, please enter a choice 1-9 to place an X: ");
        } else {
        	System.out.print("Player 2, please enter a choice 1-9 to place an O: ");
        }
    }
    
    private void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                int index = i * 3 + j;
                if (values[index] == "") {
                    System.out.print(index + 1 + " | ");
                } else {
                    System.out.print(values[index] + " | ");
                }
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    private void showGameOver() {
        printBoard();
        System.out.println();

        if (gameWon) {
            System.out.println("Player " + winner + " wins! Total Wins -  Player 1: " + total1Wins + "|  Player 2: " + total2Wins);
        } else if (gameOver) {
            System.out.println("It's a draw!");
        }

        System.out.println("Play again? 1. Yes, 2. No: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            resetGame();
            gameLoop();
        } else {
            gameOver = true;
        }
    }

    private void resetGame() {
        for (int i = 0; i < values.length; i++) {
            values[i] = String.valueOf(i + 1);
        }
        player = 1;
        gameWon = false;
        gameOver = false;
        winner = 0;
    }


}


/*version 0.1

import java.util.Scanner;

public class GameBoard {
    private static int player = 1;
    private static boolean gameOver = false;
    private static boolean gameWon = false;
    private static String[] values = {" ",  " ", " ", " ", " ", " ", " ", " ", " "};
    private static Scanner sc = new Scanner(System.in);

    public void gameLoop() {
        while (!gameOver) {
            showGameBoard();
            int choice = sc.nextInt();
            updateValues(choice);
            analyzeGameBoard();
        }
        showGameOver();
    }

    private static String[] updateValues(int choice) {
        if (choice > 0 && choice < 10) {
            if (player == 1) {
                values[choice - 1] = "X";
            } else {
                values[choice - 1] = "O";
            }
            player = 3 - player; // Switch the player
            return values;
        } else {
            showInvalidValueMessage();
        }
        return values;
    }

    private static void showInvalidValueMessage() {
        System.out.println("INVALID VALUE ENTERED");
    }

    private static void analyzeGameBoard() {
        analyzeRows();
        analyzeColumns();
        analyzeDiagonals();
        if (!gameWon) {
            for (int i = 0; i < values.length; i++) {
                if (values[i] != "X" && values[i] != "O") {
                	gameOver = false;
                } else {
                    gameOver = true;
                }
            }
        }
    }

    private static void analyzeRows() {
        if (values[0] == "X" && values[1] == "X" && values[2] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[3] == "X" && values[4] == "X" && values[5] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[6] == "X" && values[7] == "X" && values[8] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[0] == "O" && values[1] == "O" && values[2] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
        if (values[3] == "O" && values[4] == "O" && values[5] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
        if (values[6] == "O" && values[7] == "O" && values[8] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
    }

    private static void analyzeColumns() {
        if (values[0] == "X" && values[3] == "X" && values[6] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[1] == "X" && values[4] == "X" && values[7] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[2] == "X" && values[5] == "X" && values[8] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[0] == "O" && values[3] == "O" && values[6] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
        if (values[1] == "O" && values[4] == "O" && values[7] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
        if (values[2] == "O" && values[5] == "O" && values[8] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
    }

    private static void analyzeDiagonals() {
        if (values[0] == "X" && values[4] == "X" && values[8] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[2] == "X" && values[4] == "X" && values[6] == "X") {
            gameWon = true;
            gameOver = true;
            player = 1;
        }
        if (values[0] == "O" && values[4] == "O" && values[8] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
        if (values[2] == "O" && values[4] == "O" && values[6] == "O") {
            gameWon = true;
            gameOver = true;
            player = 2;
        }
    }

    private static void showGameBoard() {
    	System.out.println("TIC-TAC-TOE GAME");
    	System.out.println("-------------");
        System.out.println("| " + values[0] + " | " + values[1] + " | " + values[2] + " |");
        System.out.println("-------------");
        System.out.println("| " + values[3] + " | " + values[4] + " | " + values[5] + " |");
        System.out.println("-------------");
        System.out.println("| " + values[6] + " | " + values[7] + " | " + values[8] + " |");
        System.out.println("-------------");
        if (player == 1) {
        	System.out.print("Player 1, please enter a choice 1-9 to place an X: ");
        } else {
        	System.out.print("Player 2, please enter a choice 1-9 to place an O: ");
        }
        
    }

    private static void showGameOver() {
        if (gameWon) {
            System.out.println("~ GAME WON BY PLAYER " + player + "! ~");
            System.out.println("-------------");
            System.out.println("| " + values[0] + " | " + values[1] + " | " + values[2] + " |");
            System.out.println("-------------");
            System.out.println("| " + values[3] + " | " + values[4] + " | " + values[5] + " |");
            System.out.println("-------------");
            System.out.println("| " + values[6] + " | " + values[7] + " | " + values[8] + " |");
            System.out.println("-------------");
        } else if (!gameWon && gameOver){
            System.out.println("~ DRAW - NO WINNER! ~");
            System.out.println("-------------");
            System.out.println("| " + values[0] + " | " + values[1] + " | " + values[2] + " |");
            System.out.println("-------------");
            System.out.println("| " + values[3] + " | " + values[4] + " | " + values[5] + " |");
            System.out.println("-------------");
            System.out.println("| " + values[6] + " | " + values[7] + " | " + values[8] + " |");
            System.out.println("-------------");
        }
    }
}

*/

/* version 0

public class GameBoard {
	
	//declare class variables
	public static int player = 1;
	public static boolean gameOver = false;
	public static boolean gameWon = false;
	public static int winner = 0;
	public static String[] values = {"+", "+", "+", "+", "+", "+", "+", "+", "+"};
	static Scanner sc= new Scanner(System.in); 
	
	//constructors
	
	public static void gameBoard() {
		showGameBoard();
		int choice = sc.nextInt();
		updateValues(choice);
		analyzeGameBoard();
	}
	
	//methods
	public static String[] updateValues(int choice) {
		if (choice > 0 && choice < 10) {
			if (player == 1) {
				values[choice - 1] = "X";
			} else {
				values[choice - 1] = "O";
			} //end of if-else
			return values;
		} else { 
			showInvalidValueMessage();
		} //end of if-else
		return values;
	}
	
	public static void showInvalidValueMessage() {
		System.out.print("INVALID VALUE ENTERED");
	}
	
	public static void analyzeGameBoard () {
		analyzeRows();
		analyzeColumns();
		analyzeDiagonals();
		if (gameWon == false) {
			for (int i = 0; i < values.length; i++) {
				if (values[i] != "X" || values[i] != "O") {
					showGameBoard();
				} else {
					showGameOver();
				} //end of else
			} //end of for
		} //end of if
	}
	
	public static void analyzeRows() {
		if (values[0] == "X" && values[1] == "X" && values[2] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[3] == "X" && values[4] == "X" && values[5] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[6] == "X" && values[7] == "X" && values[8] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[0] == "O" && values[1] == "O" && values[2] == "O") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
		if (values[3] == "O" && values[4] == "O" && values[5] == "O") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
		if (values[6] == "O" && values[7] == "O" && values[8] == "O") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
	}
	
	public static void analyzeColumns() {
		if (values[0] == "X" && values[3] == "X" && values[6] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[1] == "X" && values[4] == "X" && values[7] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[2] == "X" && values[5] == "X" && values[8] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[0] == "O" && values[6] == "O" && values[6] == "O") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
		if (values[1] == "O" && values[4] == "O" && values[7] == "O") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
		if (values[2] == "O" && values[5] == "O" && values[8] == "8") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
	}
	
	public static void analyzeDiagonals() {
		if (values[0] == "X" && values[4] == "X" && values[8] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[2] == "X" && values[4] == "X" && values[6] == "X") {
			gameWon = true;
			gameOver = true;
			winner = 1;
		}
		if (values[0] == "O" && values[4] == "O" && values[6] == "8") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
		if (values[2] == "O" && values[4] == "O" && values[6] == "O") {
			gameWon = true;
			gameOver = true;
			winner = 2;
		}
	}
	
	public static void showGameBoard() {
		while (!gameOver) {
			System.out.println("-------------");
			System.out.println("| " + values[1] + " |" + values[2] + " | " + values[3] + " |");
			System.out.println("-------------");
			System.out.println("| " + values[4] + " |" + values[5] + " | " + values[6] + " |");
			System.out.println("-------------");
			System.out.println("| " + values[7] + " |" + values[8] + " | " + values[9] + " |");
			System.out.println("-------------");
			System.out.print("Player " + player + ": enter a choice 1-9: ");
		} //end of while
	}
		
	public static void showGameOver() {
		if (gameWon = true) {
			System.out.println("~~~ GAME WON BY PLAYER " + player + "! ~~~");
			System.out.println("-------------");
			System.out.println("| " + values[1] + " |" + values[2] + " | " + values[3] + " |");
			System.out.println("-------------");
			System.out.println("| " + values[4] + " |" + values[5] + " | " + values[6] + " |");
			System.out.println("-------------");
			System.out.println("| " + values[7] + " |" + values[8] + " | " + values[9] + " |");
			System.out.println("-------------");
		} else {
			System.out.println("~ DRAW - NO WINNER! ~");
			System.out.println("-------------");
			System.out.println("| " + values[1] + " |" + values[2] + " | " + values[3] + " |");
			System.out.println("-------------");
			System.out.println("| " + values[4] + " |" + values[5] + " | " + values[6] + " |");
			System.out.println("-------------");
			System.out.println("| " + values[7] + " |" + values[8] + " | " + values[9] + " |");
			System.out.println("-------------");
		} //end of if-else
	}
	
} //end of class
*/
