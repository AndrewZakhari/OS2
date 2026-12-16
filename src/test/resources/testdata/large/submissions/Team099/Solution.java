// Variant 7 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String elements) {
        int ptr = 0;
        int found = elements.length() - 1;
        while (ptr < found) {
            if (elements.charAt(ptr) != elements.charAt(found)) return false;
            ptr++;
            found--;
        }
        return true;
    }
}
