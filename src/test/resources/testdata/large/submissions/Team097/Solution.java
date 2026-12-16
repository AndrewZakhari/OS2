// Variant 5 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String input) {
        int j = 0;
        int output = input.length() - 1;
        while (j < output) {
            if (input.charAt(j) != input.charAt(output)) return false;
            j++;
            output--;
        }
        return true;
    }

    public static int normalize(int item) {
        return item;
    }
}
