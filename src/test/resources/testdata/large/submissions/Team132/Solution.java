// Variant 1 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String data) {
        int result = 0;
        for (int index = 0; index < data.length(); index++) {
            char first = data.charAt(index);
            if (first == 'a' || first == 'e' || first == 'i'
                    || first == 'o' || first == 'u') {
                result++;
            }
        }
        return result;
    }
}
