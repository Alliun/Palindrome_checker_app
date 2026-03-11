import java.util.*;

/**
 * ====================================================================
 * STRATEGY INTERFACE
 * ====================================================================
 */
interface PalindromeStrategy {
    boolean isValid(String input);
}

/**
 * ====================================================================
 * CONCRETE STRATEGY: STACK BASED
 * ====================================================================
 */
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean isValid(String input) {
        Stack<Character> stack = new Stack<>();
        for (char c : input.toCharArray()) stack.push(c);

        for (char c : input.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }
}

/**
 * ====================================================================
 * CONCRETE STRATEGY: DEQUE BASED
 * ====================================================================
 */
class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean isValid(String input) {
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : input.toCharArray()) deque.addLast(c);

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }
}

/**
 * ====================================================================
 * CONTEXT CLASS - PalindromeContext
 * ====================================================================
 */
class PalindromeContext {
    private PalindromeStrategy strategy;

    // Inject the strategy at runtime
    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executeStrategy(String input) {
        return strategy.isValid(input);
    }
}

/**
 * ====================================================================
 * MAIN CLASS - UseCase12PalindromeCheckerApp
 * ====================================================================
 * * UC12: Strategy Pattern for Palindrome Algorithms
 * * Key Concepts:
 * - Interface: Defines a contract for all algorithms.
 * - Polymorphism: Different objects responding to the same method call.
 * - Strategy Pattern: Switching algorithms dynamically.
 */
public class UseCase12PalindromeCheckerApp {
    public static void main(String[] args) {
        PalindromeContext context = new PalindromeContext();
        String word = "racecar";

        // 1. Use Stack Strategy
        context.setStrategy(new StackStrategy());
        System.out.println("Using Stack Strategy: " + context.executeStrategy(word));

        // 2. Switch to Deque Strategy dynamically
        context.setStrategy(new DequeStrategy());
        System.out.println("Using Deque Strategy: " + context.executeStrategy(word));
    }
}