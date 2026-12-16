// Variant 2 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String items) {
        int sum = 0;
        for (int pos = 0; pos < items.length(); pos++) {
            char key = items.charAt(pos);
            if (key == 'a' || key == 'e' || key == 'i'
                    || key == 'o' || key == 'u') {
                sum++;
            }
        }
        return sum;
    }
}
