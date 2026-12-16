// Variant 12 of the vowelcount solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int countVowels(String valuesList) {
        int finalValue = 0;
        for (int scan = 0; scan < valuesList.length(); scan++) {
            char tempA = valuesList.charAt(scan);
            if (tempA == 'a' || tempA == 'e' || tempA == 'i'
                    || tempA == 'o' || tempA == 'u') {
                finalValue++;
            }
        }
        return finalValue;
    }
}
