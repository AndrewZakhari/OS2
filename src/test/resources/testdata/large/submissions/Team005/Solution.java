// Variant 4 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] array) {
        int answer = 0;
        for (int k = 0; k < array.length; k++) {
            answer = answer + array[k];
        }
        return answer;
    }
}
