// Variant 11 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String buffer) {
        int aggregated = 0;
        for (int slot = 0; slot < buffer.length(); slot++) {
            char leftValue = buffer.charAt(slot);
            if (leftValue == 'a' || leftValue == 'e' || leftValue == 'i'
                    || leftValue == 'o' || leftValue == 'u') {
                aggregated++;
            }
        }
        return aggregated;
    }
}
