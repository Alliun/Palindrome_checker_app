/**
 * ====================================================================
 * MAIN CLASS - UseCase13PalindromeCheckerApp
 * ====================================================================
 * * Use Case 13: Performance Comparison
 * * Description:
 * This class measures and compares the execution time of two 
 * different palindrome approaches: Two-Pointer vs. String Reverse.
 * * Key Concepts:
 * - System.nanoTime(): Captures high-precision time.
 * - Algorithm Efficiency: Comparing execution speeds.
 * * @author Developer
 * @version 13.0
 */
public class UseCase13PalindromeCheckerApp {

    public static void main(String[] args) {
        String testString = "RacecarRacecarRacecarRacecar"; // Longer string for better measurement

        // 1. Measure Two-Pointer Approach
        long start1 = System.nanoTime();
        boolean res1 = isPalindromeTwoPointer(testString);
        long end1 = System.nanoTime();
        long duration1 = end1 - start1;

        // 2. Measure String Reversal Approach
        long start2 = System.nanoTime();
        boolean res2 = isPalindromeReversal(testString);
        long end2 = System.nanoTime();
        long duration2 = end2 - start2;

        // 3. Display Performance Results
        System.out.println("--- Performance Results ---");
        System.out.println("Approach 1 (Two-Pointer): " + duration1 + " ns");
        System.out.println("Approach 2 (Reversal)   : " + duration2 + " ns");

        String faster = (duration1 < duration2) ? "Two-Pointer" : "Reversal";
        System.out.println("---------------------------");
        System.out.println("The faster approach is: " + faster);
    }

    private static boolean isPalindromeTwoPointer(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i++) != s.charAt(j--)) return false;
        }
        return true;
    }

    private static boolean isPalindromeReversal(String s) {
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return s.equalsIgnoreCase(reversed);
    }
}
