/**
 * ====================================================================
 * MAIN CLASS - UseCase9PalindromeCheckerApp
 * ====================================================================
 * * Use Case 9: Recursive Palindrome Checker
 * * Description:
 * This class validates a palindrome using recursion by comparing
 * the first and last characters and calling itself with the 
 * substring in between.
 * * At this stage, the application:
 * - Implements a recursive helper method
 * - Defines base cases (length 0 or 1)
 * - Uses the Call Stack for method management
 * - Displays the validation result
 * * @author Developer
 * @version 9.0
 */
public class UseCase9PalindromeCheckerApp {

    /**
     * Application entry point for UC9.
     */
    public static void main(String[] args) {
        String input = "racecar";

        // Call the recursive function
        boolean isPalindrome = checkPalindrome(input);

        // Output result
        System.out.println("Input text: " + input);
        System.out.println("Is it a Palindrome? : " + isPalindrome);
    }

    /**
     * Recursive method to check if a string is a palindrome.
     * * @param str The string to check
     * @return true if palindrome, false otherwise
     */
    public static boolean checkPalindrome(String str) {
        // Base Condition: If length is 0 or 1, it's a palindrome
        if (str.length() <= 1) {
            return true;
        }

        // Check if first and last characters match
        if (str.charAt(0) == str.charAt(str.length() - 1)) {
            // Recursive call: strip the first and last characters and check again
            return checkPalindrome(str.substring(1, str.length() - 1));
        }

        // If characters don't match
        return false;
    }
}