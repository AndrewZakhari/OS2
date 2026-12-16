// Variant 3 of the palindrome solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPalindrome(String numbers) {
        int cursor = 0;
        int accumulator = numbers.length() - 1;
        while (cursor < accumulator) {
            if (numbers.charAt(cursor) != numbers.charAt(accumulator)) return false;
            cursor++;
            accumulator--;
        }
        return true;
    }
}
