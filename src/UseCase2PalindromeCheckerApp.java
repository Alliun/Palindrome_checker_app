/**
 * ====================================================================
 * MAIN CLASS - UseCase2PalindromeCheckerApp
 * ====================================================================
 * * Use Case 2: Hardcoded Palindrome Validation
 * * Description:
 * This class demonstrates basic palindrome validation
 * using a hardcoded string value.
 * * At this stage, the application:
 * - Stores a predefined string
 * - Compares characters from both ends
 * - Determines whether the string is a palindrome
 * - Displays the result on the console
 * * This use case introduces fundamental comparison logic
 * before using advanced data structures.
 * * @author Developer
 * @version 2.0
 */
public class UseCase2PalindromeCheckerApp {

    /**
     * Application entry point for UC2.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // 1. Hardcoded string literal
        String input = "madam";

        // 2. Variable to track if it is a palindrome
        boolean isPalindrome = true;

        // 3. Loop only till half of the string length (as per the hint)
        for (int i = 0; i < input.length() / 2; i++) {
            // Compare characters from the beginning and the end
            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                isPalindrome = false; // Mismatch found
                break; // No need to check further
            }
        }

        // 4. Console Output using conditional logic
        System.out.println("Input text: " + input);
        System.out.println("Is it a Palindrome? : " + isPalindrome);
    }
}