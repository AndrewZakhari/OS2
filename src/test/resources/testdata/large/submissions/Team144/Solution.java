// Variant 0 of the matrixsum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int matrixSum(int[][] values) {
        int total = 0;
        for (int i = 0; i < values.length; i++) {
            for (int left = 0; left < values[i].length; left++) {
                total = total + values[i][left];
            }
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
