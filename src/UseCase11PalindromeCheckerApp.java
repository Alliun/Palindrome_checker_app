public class UseCase11PalindromeCheckerApp /**
 * ====================================================================
 * SERVICE CLASS - PalindromeService
 * ====================================================================
 * Encapsulates the logic for palindrome validation.
 */
class PalindromeService {

    /**
     * Checks if a string is a palindrome.
     * Encapsulates the logic so it can be reused across the app.
     * * @param input The string to validate
     * @return true if palindrome, false otherwise
     */
    public boolean checkPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        // Using the two-pointer approach internally
        int start = 0;
        int end = input.length() - 1;

        while (start < end) {
            if (input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}

/**
 * ====================================================================
 * MAIN CLASS - UseCase11PalindromeCheckerApp
 * ====================================================================
 * * Use Case 11: Object-Oriented Palindrome Service
 * * Description:
 * This class demonstrates encapsulation by separating the
 * validation logic into a dedicated service class.
 * * Key OOPS Concepts:
 * - Encapsulation: Logic is hidden within PalindromeService.
 * - Abstraction: The main method doesn't need to know "how" it's checked.
 * * @author Developer
 * @version 11.0
 */
public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {
        // 1. Instantiate the Service (Object Creation)
        PalindromeService service = new PalindromeService();

        String word = "level";

        // 2. Invoke the behavior through the object
        boolean result = service.checkPalindrome(word);

        // 3. Display Result
        System.out.println("Object-Oriented Check");
        System.out.println("Input word : " + word);
        System.out.println("Is Palindrome? : " + result);
    }
}{
}
