import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ====================================================================
 * MAIN CLASS - UseCase7PalindromeCheckerApp
 * ====================================================================
 * * Use Case 7: Deque-Based Optimized Palindrome Checker
 * * Description:
 * This class validates a palindrome using a Deque (Double-Ended Queue).
 * It inserts characters and removes them from both ends for comparison.
 * * At this stage, the application:
 * - Uses ArrayDeque for efficient front/rear access
 * - Compares first and last characters iteratively
 * - Handles strings with odd and even lengths
 * - Displays the validation result
 * * @author Developer
 * @version 7.0
 */
public class UseCase7PalindromeCheckerApp {

    /**
     * Application entry point for UC7.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Hardcoded input string
        String input = "deified";

        // Initialize Deque using ArrayDeque implementation
        Deque<Character> deque = new ArrayDeque<>();

        // Add each character to the end of the deque
        for (char c : input.toCharArray()) {
            deque.addLast(c);
        }

        boolean isPalindrome = true;

        // Continue while there is more than one character to compare
        while (deque.size() > 1) {
            // Remove from front and back and compare
            if (deque.removeFirst() != deque.removeLast()) {
                isPalindrome = false;
                break;
            }
        }

        // Console Output
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}