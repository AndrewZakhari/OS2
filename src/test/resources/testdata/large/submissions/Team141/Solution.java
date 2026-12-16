// Variant 10 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String tokens) {
        int current = 0;
        for (int idx = 0; idx < tokens.length(); idx++) {
            char bound = tokens.charAt(idx);
            if (bound == 'a' || bound == 'e' || bound == 'i'
                    || bound == 'o' || bound == 'u') {
                current++;
            }
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
