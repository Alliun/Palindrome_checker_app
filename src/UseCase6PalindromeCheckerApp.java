import java.util.Stack;

/**
 * ====================================================================
 * MAIN CLASS - UseCase5PalindromeCheckerApp
 * ====================================================================
 * * Use Case 5: Stack-Based Palindrome Checker
 * * Description:
 * This class validates a palindrome by pushing characters onto 
 * a Stack and popping them to compare with the original string.
 * * At this stage, the application:
 * - Pushes characters to a stack (LIFO)
 * - Pops characters to reverse the order
 * - Compares popped characters with original characters
 * - Displays the result
 * * @author Developer
 * @version 5.0
 */
public class UseCase6PalindromeCheckerApp {

    /**
     * Application entry point for UC5.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Declare and initialize the input string
        String input = "radar";

        // Initialize the Stack
        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // Assume palindrome initially
        boolean isPalindrome = true;

        // Pop and compare with the original string
        for (int i = 0; i < input.length(); i++) {
            // stack.pop() returns the last pushed character
            if (input.charAt(i) != stack.pop()) {
                isPalindrome = false;
                break; // Mismatch found, no need to check further
            }
        }

        // Display the results
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}