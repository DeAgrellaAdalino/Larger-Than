import java.util.Scanner;

import static java.lang.Math.*;

private static int HIGHEST = 1;
private static int LOWEST = 0;
private static int GUESS = -1;
private final static Scanner USERIN = new Scanner(System.in);

public static void main(String[] args) {
	// This program was inspired by the "Taskmaster"
	// One of the episodes wanted constestents to guess
	// a number of the task master. They had 20 questions.
	// This program will guess the user's number.
	//
	// How it works:
	// The user must choose any *positive* integer number, and answer either 'y' or 'n'
	// until the code finds the answer.
	//
	// Explination:
	// Takes the two known numbers: Highest & Lowest, finds the mid point, floors it
	// then asks if higher or lower. If higher, then Lower = current higher. If Lower
	// then Higher = current lower. 
	// It does this until it gets to a point where it asks if your number (lets say 34)
	// is higher than 34, answer either y/n and it will then ask a following question if
	// 34 is your number.

	System.out.println("Hello World!");
	findStart();
	findNumber();
	

}

private static void findStart() {
	boolean isHigher = false;
	char input;
	int counter = 0;

	do {
		System.out.println("Is your number larger than: " + HIGHEST + ". (y/n)");
		input = USERIN.nextLine().trim().toUpperCase().charAt(0);

		switch (input) {
			case 'Y':
				counter += 1;
				HIGHEST = (int) Math.pow(10, counter);
				LOWEST = (int) Math.pow(10, counter - 1);
				break;
			case 'N':
				if (counter < 1){
					isHigher = guessNumber();
				}
				isHigher = true;
				break;
			default:
				System.out.println("Please enter 'y' or 'n'.");
				break;
		}
	} while (!isHigher);

}

private static void findNumber(){
	char input;
	boolean found = false;
	do {
		GUESS = (int) Math.floor((HIGHEST + LOWEST) /2);
		System.out.println("Is your number greater than: " + GUESS + "?");
		input = USERIN.nextLine().trim().toUpperCase().charAt(0);

		switch (input) {
			case 'Y':
				LOWEST = GUESS;
				break;
			case 'N':
				HIGHEST = GUESS;
				break;
			default:
				System.out.println("Please enter 'y' or 'n'.");
				break;
		}

		if (HIGHEST - LOWEST == 1){
			found = guessNumber();
		}

	} while (!found);

}

private static boolean guessNumber(){
	char input;
	
	GUESS = (int) Math.floor((HIGHEST + LOWEST)/2);
	System.out.println("Is your number: " + GUESS +"? (y/n)");
	input = USERIN.nextLine().trim().toUpperCase().charAt(0);

	if (input == 'Y'){
		return true;
	} else {
		return false;
	}
}
