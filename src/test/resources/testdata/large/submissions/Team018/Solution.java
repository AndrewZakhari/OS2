// Variant 4 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int min(int[] array) {
        int answer = array[0];
        for (int k = 1; k < array.length; k++) {
            if (array[k] < answer) {
                answer = array[k];
            }
        }
        return answer;
    }

    public static int max(int[] array) {
        int answer = array[0];
        for (int k = 1; k < array.length; k++) {
            if (array[k] > answer) {
                answer = array[k];
            }
        }
        return answer;
    }
}
