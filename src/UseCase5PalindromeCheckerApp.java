import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * ====================================================================
 * MAIN CLASS - UseCase5PalindromeCheckerApp
 * ====================================================================
 * * Use Case 5: Queue + Stack Based Palindrome Check
 * * Description:
 * This class validates a palindrome by pushing characters onto 
 * a Stack and enqueuing them into a Queue, then comparing the 
 * removed elements.
 * * At this stage, the application:
 * - Pushes characters to a stack (LIFO)
 * - Enqueues characters to a queue (FIFO)
 * - Compares pop() vs poll() outputs
 * - Displays the result
 * * @author Developer
 * @version 5.0
 */
public class UseCase5PalindromeCheckerApp {

    /**
     * Application entry point for UC5.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Declare and initialize the input string
        String input = "radar";

        // Initialize Stack and Queue
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        // Populate both data structures
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            stack.push(c); // Adds to the top of the stack
            queue.add(c);  // Adds to the rear of the queue
        }

        // Assume palindrome initially
        boolean isPalindrome = true;

        // Compare dequeue (poll) vs pop
        while (!stack.isEmpty()) {
            // pop() removes from the end, poll() removes from the beginning
            if (stack.pop() != queue.poll()) {
                isPalindrome = false;
                break; // Mismatch found, no need to check further
            }
        }

        // Display the results
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}