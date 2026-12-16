// Variant 0 of the vowelcount solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int countVowels(String values) {
        int total = 0;
        for (int i = 0; i < values.length(); i++) {
            char left = values.charAt(i);
            if (left == 'a' || left == 'e' || left == 'i'
                    || left == 'o' || left == 'u') {
                total++;
            }
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
