// Variant 2 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String items) {
        int pos = 0;
        int sum = items.length() - 1;
        while (pos < sum) {
            if (items.charAt(pos) != items.charAt(sum)) return false;
            pos++;
            sum--;
        }
        return true;
    }
}
