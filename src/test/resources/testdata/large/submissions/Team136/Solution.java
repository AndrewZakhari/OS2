// Variant 5 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String input) {
        int output = 0;
        for (int j = 0; j < input.length(); j++) {
            char item = input.charAt(j);
            if (item == 'a' || item == 'e' || item == 'i'
                    || item == 'o' || item == 'u') {
                output++;
            }
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
