/**
 * ====================================================================
 * MAIN CLASS - UseCase8PalindromeCheckerApp
 * ====================================================================
 * * Use Case 8: Linked List Based Palindrome Checker
 * * Description:
 * This class validates a palindrome by converting a string into 
 * a Singly Linked List and using the Fast/Slow pointer technique.
 * * At this stage, the application:
 * - Creates a custom Node structure
 * - Finds the middle of the list
 * - Reverses the second half in-place
 * - Compares the two halves
 * * @author Developer
 * @version 8.0
 */

class Node {
    char data;
    Node next;

    Node(char data) {
        this.data = data;
        this.next = null;
    }
}

public class UseCase8PalindromeCheckerApp {

    public static void main(String[] args) {
        String input = "noon";

        // 1. Convert String to Linked List
        Node head = null;
        Node tail = null;
        for (char c : input.toCharArray()) {
            Node newNode = new Node(c);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        // 2. Find Middle using Fast and Slow pointers
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 3. Reverse the second half
        Node prev = null;
        Node current = slow;
        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }

        // 4. Compare halves
        Node firstHalf = head;
        Node secondHalf = prev; // Head of the reversed second half
        boolean isPalindrome = true;

        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data) {
                isPalindrome = false;
                break;
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        // Output result
        System.out.println("Input text: " + input);
        System.out.println("Is it a Palindrome? : " + isPalindrome);
    }
}