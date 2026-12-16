// Variant 4 of the vowelcount solution (renamed identifiers)
public class Solution {
    public static int countVowels(String array) {
        int answer = 0;
        for (int k = 0; k < array.length(); k++) {
            char candidate = array.charAt(k);
            if (candidate == 'a' || candidate == 'e' || candidate == 'i'
                    || candidate == 'o' || candidate == 'u') {
                answer++;
            }
        }
        return answer;
    }
}
