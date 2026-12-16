// Variant 7 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String elements) {
        int found = 0;
        for (int ptr = 0; ptr < elements.length(); ptr++) {
            char leftSide = elements.charAt(ptr);
            if (leftSide == 'a' || leftSide == 'e' || leftSide == 'i'
                    || leftSide == 'o' || leftSide == 'u') {
                found++;
            }
        }
        return found;
    }
}
