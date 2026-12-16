// Variant 9 of the palindrome solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPalindrome(String collection) {
        int step = 0;
        int best = collection.length() - 1;
        while (step < best) {
            if (collection.charAt(step) != collection.charAt(best)) return false;
            step++;
            best--;
        }
        return true;
    }
}
