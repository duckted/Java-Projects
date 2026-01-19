//  Taketoshi Miyamoto
//  "Two Die or not to dice" Dice Rolling Program
//  October 6th, 2024

//  Libraries for random numbers and scanner
import java.util.Random;
import java.util.Scanner;

public class A1Q1 {

    public static void main(String[] args) throws InterruptedException {  // Basically makes the timer work in the program - initiates condition for Thread.sleep() to end
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object for user input
        Random randomNum = new Random();  // Create a Random object to simulate dice rolls
        String continuePlaying = "y";  // Initialize continuePlaying
        
        // Welcome message centered with lines
        System.out.println("=======================================================================================");
        System.out.println("                      Welcome to \"Two Die or not to dice\" !             ");
        System.out.println("       Enter a number of rounds, and I will give you 2 dice rolls! Have fun! ");
        System.out.println("=======================================================================================");

        // Main loop, runs until the user decides to quit by entering 'n'
        do {
            int rounds = 0;

            // Ask the user how many rounds they want to roll (1-5)
            System.out.print("\nHow many rounds of two-dice would you like to roll? (1 to 5): ");
            rounds = scanner.nextInt();  // Read the number of rounds

            // Validate if the input is within the range 1 to 5
            if (rounds < 1 || rounds > 5) {
                System.out.println("\nInvalid input. Please enter a number between 1 and 5.");
                continue;  // Go back to asking for rounds if invalid
            }

            // Use a switch statement to handle each case (1-5 rounds)
            switch (rounds) {
                case 1:
                    // Round 1
                    for (int thisRound = 1; thisRound <= 1; thisRound++) {
                        int dice1 = randomNum.nextInt(6) + 1;
                        int dice2 = randomNum.nextInt(6) + 1;
                        int sum = dice1 + dice2;

                        // Simulate rolling progress - Needs to be done for each switch statement, which is annoying
                        System.out.println("");
                        System.out.print("Rolling");
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(500);
                            System.out.print(".");
                        }
                        System.out.println(""); // Value, sum, for each roll - REPEATED FOR EACH SWITCH
                        System.out.println("---------------------------------------------------------------------------------------");
                        System.out.println("Roll " + thisRound + ": Die 1 = " + dice1 + ", Die 2 = " + dice2 + ", Sum = " + sum);
                        System.out.println("---------------------------------------------------------------------------------------");
                    }
                    break;
                case 2:
                    // Round 2
                    for (int thisRound = 1; thisRound <= 2; thisRound++) {
                        int dice1 = randomNum.nextInt(6) + 1;
                        int dice2 = randomNum.nextInt(6) + 1;
                        int sum = dice1 + dice2;

                        System.out.println("");
                        System.out.print("Rolling");
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(500);
                            System.out.print(".");
                        }
                        System.out.println("");
                        System.out.println("---------------------------------------------------------------------------------------");
                        System.out.println("Roll " + thisRound + ": Die 1 = " + dice1 + ", Die 2 = " + dice2 + ", Sum = " + sum);
                        System.out.println("---------------------------------------------------------------------------------------");
                    }
                    break;
                case 3:
                    // Round 3
                    for (int thisRound = 1; thisRound <= 3; thisRound++) {
                        int dice1 = randomNum.nextInt(6) + 1;
                        int dice2 = randomNum.nextInt(6) + 1;
                        int sum = dice1 + dice2;

                        System.out.println("");
                        System.out.print("Rolling");
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(500);
                            System.out.print(".");
                        }
                        System.out.println("");
                        System.out.println("---------------------------------------------------------------------------------------");
                        System.out.println("Roll " + thisRound + ": Die 1 = " + dice1 + ", Die 2 = " + dice2 + ", Sum = " + sum);
                        System.out.println("---------------------------------------------------------------------------------------");
                    }
                    break;
                case 4:
                    // Round 4
                    for (int thisRound = 1; thisRound <= 4; thisRound++) {
                        int dice1 = randomNum.nextInt(6) + 1;
                        int dice2 = randomNum.nextInt(6) + 1;
                        int sum = dice1 + dice2;

                        System.out.println("");
                        System.out.print("Rolling");
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(500);
                            System.out.print(".");
                        }
                        System.out.println("");
                        System.out.println("---------------------------------------------------------------------------------------");
                        System.out.println("Roll " + thisRound + ": Die 1 = " + dice1 + ", Die 2 = " + dice2 + ", Sum = " + sum);
                        System.out.println("---------------------------------------------------------------------------------------");
                    }
                    break;
                case 5:
                    // Round 5
                    for (int thisRound = 1; thisRound <= 5; thisRound++) {
                        int dice1 = randomNum.nextInt(6) + 1;
                        int dice2 = randomNum.nextInt(6) + 1;
                        int sum = dice1 + dice2;

                        System.out.println("");
                        System.out.print("Rolling");
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(500);
                            System.out.print(".");
                        }
                        System.out.println("");
                        System.out.println("---------------------------------------------------------------------------------------");
                        System.out.println("Roll " + thisRound + ": Die 1 = " + dice1 + ", Die 2 = " + dice2 + ", Sum = " + sum);
                        System.out.println("---------------------------------------------------------------------------------------");
                    }
                    break;
                default:
                    System.out.println("");
                    System.out.println("\nInvalid input. Please enter a number between 1 and 5.");
                    System.out.println("");
                    continue;
            }

            // Ask the user if they want to roll again
            System.out.print("\nWould you like to play again? (y/n): ");
            System.out.println("");
            continuePlaying = scanner.next();  // Read the user's input as a string
        } while (continuePlaying.equals("y")); // While loop keeps it running while the continuePlaying is "y"

        // Goodbye message centered with lines
        System.out.println("=======================================================================================");
        System.out.println("             Thank you for playing! I hope you had fun! Goodbye.         ");
        System.out.println("=======================================================================================");

        scanner.close();  // Close the Scanner
    }
}
