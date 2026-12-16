// Variant 6 of the palindrome solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPalindrome(String sequence) {
        int counter = 0;
        int value = sequence.length() - 1;
        while (counter < value) {
            if (sequence.charAt(counter) != sequence.charAt(value)) return false;
            counter++;
            value--;
        }
        return true;
    }
}
