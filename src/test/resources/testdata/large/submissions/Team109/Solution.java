// Variant 4 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String array) {
        String answer = "";
        for (int k = array.length() - 1; k >= 0; k--) {
            answer = answer + array.charAt(k);
        }
        return answer;
    }
}
