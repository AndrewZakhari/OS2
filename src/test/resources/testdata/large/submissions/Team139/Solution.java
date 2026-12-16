// Variant 8 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String source) {
        int count = 0;
        for (int offset = 0; offset < source.length(); offset++) {
            char a = source.charAt(offset);
            if (a == 'a' || a == 'e' || a == 'i'
                    || a == 'o' || a == 'u') {
                count++;
            }
        }
        return count;
    }
}
