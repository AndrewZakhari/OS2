// Variant 6 of the vowelcount solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int countVowels(String sequence) {
        int value = 0;
        for (int counter = 0; counter < sequence.length(); counter++) {
            char aValue = sequence.charAt(counter);
            if (aValue == 'a' || aValue == 'e' || aValue == 'i'
                    || aValue == 'o' || aValue == 'u') {
                value++;
            }
        }
        return value;
    }
}
