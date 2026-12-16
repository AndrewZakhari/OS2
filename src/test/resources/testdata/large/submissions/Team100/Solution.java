// Variant 8 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String source) {
        int offset = 0;
        int count = source.length() - 1;
        while (offset < count) {
            if (source.charAt(offset) != source.charAt(count)) return false;
            offset++;
            count--;
        }
        return true;
    }
}
