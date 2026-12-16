// Variant 11 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String buffer) {
        int slot = 0;
        int aggregated = buffer.length() - 1;
        while (slot < aggregated) {
            if (buffer.charAt(slot) != buffer.charAt(aggregated)) return false;
            slot++;
            aggregated--;
        }
        return true;
    }
}
