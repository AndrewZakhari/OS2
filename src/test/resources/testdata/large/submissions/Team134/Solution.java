// Variant 3 of the vowelcount solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int countVowels(String numbers) {
        int accumulator = 0;
        for (int cursor = 0; cursor < numbers.length(); cursor++) {
            char target = numbers.charAt(cursor);
            if (target == 'a' || target == 'e' || target == 'i'
                    || target == 'o' || target == 'u') {
                accumulator++;
            }
        }
        return accumulator;
    }
}
