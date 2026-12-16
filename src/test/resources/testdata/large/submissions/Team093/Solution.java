// Variant 1 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String data) {
        int index = 0;
        int result = data.length() - 1;
        while (index < result) {
            if (data.charAt(index) != data.charAt(result)) return false;
            index++;
            result--;
        }
        return true;
    }
}
