/**
 * ====================================================================
 * MAIN CLASS - UseCase10PalindromeCheckerApp
 * ====================================================================
 * * Use Case 10: Case-Insensitive & Space-Ignored Palindrome
 * * Description:
 * This class validates a palindrome by first normalizing the string
 * (removing spaces and ignoring case) using regular expressions.
 * * At this stage, the application:
 * - Uses .toLowerCase() for case-insensitivity
 * - Uses .replaceAll() with regex to remove non-alphanumeric characters
 * - Validates the cleaned string
 * - Displays both original and processed results
 * * @author Developer
 * @version 10.0
 */
public class UseCase10PalindromeCheckerApp {

    /**
     * Application entry point for UC10.
     */
    public static void main(String[] args) {
        // Example with spaces and mixed case
        String originalInput = "A man a plan a canal Panama";

        // 1. Normalize the string: 
        // - Convert to lowercase
        // - Replace all non-alphanumeric characters [^a-zA-Z0-9] with an empty string
        String normalizedInput = originalInput.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");

        // 2. Apply Palindrome Logic (Two-Pointer approach for efficiency)
        boolean isPalindrome = true;
        int start = 0;
        int end = normalizedInput.length() - 1;

        while (start < end) {
            if (normalizedInput.charAt(start) != normalizedInput.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // 3. Output results
        System.out.println("Original Text   : " + originalInput);
        System.out.println("Normalized Text : " + normalizedInput);
        System.out.println("Is it a Palindrome? : " + isPalindrome);
    }
}