// Variant 4 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] array) {
        int answer = 0;
        for (int k = 0; k < array.length; k++) {
            for (int candidate = 0; candidate < array[k].length; candidate++) {
                answer = answer + array[k][candidate];
            }
        }
        return answer;
    }
}
