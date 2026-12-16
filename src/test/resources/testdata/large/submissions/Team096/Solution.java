// Variant 4 of the palindrome solution (renamed identifiers)
public class Solution {
    public static boolean isPalindrome(String array) {
        int k = 0;
        int answer = array.length() - 1;
        while (k < answer) {
            if (array.charAt(k) != array.charAt(answer)) return false;
            k++;
            answer--;
        }
        return true;
    }
}
