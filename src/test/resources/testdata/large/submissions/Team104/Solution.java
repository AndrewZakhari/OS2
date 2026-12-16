// Variant 12 of the palindrome solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static boolean isPalindrome(String valuesList) {
        int scan = 0;
        int finalValue = valuesList.length() - 1;
        while (scan < finalValue) {
            if (valuesList.charAt(scan) != valuesList.charAt(finalValue)) return false;
            scan++;
            finalValue--;
        }
        return true;
    }
}
