// Variant 9 of the vowelcount solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int countVowels(String collection) {
        int best = 0;
        for (int step = 0; step < collection.length(); step++) {
            char start = collection.charAt(step);
            if (start == 'a' || start == 'e' || start == 'i'
                    || start == 'o' || start == 'u') {
                best++;
            }
        }
        return best;
    }
}
