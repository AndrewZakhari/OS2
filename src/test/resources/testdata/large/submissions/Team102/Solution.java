// Variant 10 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String tokens) {
        int idx = 0;
        int current = tokens.length() - 1;
        while (idx < current) {
            if (tokens.charAt(idx) != tokens.charAt(current)) return false;
            idx++;
            current--;
        }
        return true;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
