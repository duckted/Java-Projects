//  Taketoshi Miyamoto
//  Mini Calculator Program
//  October 9th, 2024

//  Libraries for Scanner and Math class for exponentiation
import java.util.Scanner;

public class A1Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object for user input
        String continueCalculating;  // Variable to control the loop
        
        // Welcome message centered with lines
        System.out.println("=======================================================================================");
        System.out.println("                          Welcome to the Mini Calculator!                  ");
        System.out.println("               Perform calculations with two integers using +, -, x, /, ^     ");
        System.out.println("=======================================================================================");
        
        // Begin the do-while loop to keep calculating until the user quits
        do {
            // Get two doubles from the user
            System.out.print("\nPlease enter the first number: ");
            double num1 = scanner.nextDouble();  // Read the first number

            System.out.print("Please enter the second number: ");
            double num2 = scanner.nextDouble();  // Read the second number

            // Round down to the nearest integer using Math.floor()
            int intNum1 = (int) Math.floor(num1);
            int intNum2 = (int) Math.floor(num2);

            // Get the operation from the user
            System.out.print("Please enter an operation (+, -, x, /, ^): ");
            String operation = scanner.next();  // Read the operation as a string

            double result = 0;  // Variable to store the result of the operation
            boolean validOperation = true;  // To check if the operation is valid

            // Convert "x" to "*" for multiplication in the internal logic
            if (operation.equals("x")) {
                operation = "*";
            }

            // Switch statement for performing the math operation
            switch (operation) {
                case "+":
                    result = intNum1 + intNum2;
                    break;
                case "-":
                    result = intNum1 - intNum2;
                    break;
                case "*":  // "*" is used internally for multiplication
                    result = intNum1 * intNum2;
                    break;
                case "/":
                    if (intNum2 != 0) {  // Prevent division by zero
                        result = (double) intNum1 / intNum2;
                    } else {
                        System.out.println("\nError: Cannot divide by zero.");
                        validOperation = false;
                    }
                    break;
                case "^":
                    result = Math.pow(intNum1, intNum2);  // Exponentiation using Math.pow
                    break;
                default:
                    System.out.println("\nInvalid operation. Please enter one of +, -, x, /, or ^.");
                    validOperation = false;
            }

            // Display the result if the operation was valid
            if (validOperation) {
                // Show "x" instead of "*" in the output for multiplication
                String displayOperation = operation.equals("*") ? "x" : operation;
                System.out.println("\n=======================================================================================");
                System.out.println("                 Result of " + intNum1 + " " + displayOperation + " " + intNum2 + " = " + result);
                System.out.println("=======================================================================================");
            }

            // Ask if the user wants to perform another calculation
            System.out.print("\nWould you like to perform another calculation? (Enter 'q' to quit or any key to continue): ");
            continueCalculating = scanner.next();  // Read user input

        } while (!continueCalculating.equals("q"));  // Continue until the user inputs "q"

        // Goodbye message centered with lines
        System.out.println("\n=======================================================================================");
        System.out.println("                Thank you for using the Mini Calculator! Goodbye!         ");
        System.out.println("=======================================================================================");

        scanner.close();  // Close the Scanner
    }
}
