// Variant 0 of the palindrome solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPalindrome(String values) {
        int i = 0;
        int total = values.length() - 1;
        while (i < total) {
            if (values.charAt(i) != values.charAt(total)) return false;
            i++;
            total--;
        }
        return true;
    }

    public static int normalize(int left) {
        return left;
    }
}
