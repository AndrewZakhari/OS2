// Variant 9 of the matrixsum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int matrixSum(int[][] collection) {
        int best = 0;
        for (int step = 0; step < collection.length; step++) {
            for (int start = 0; start < collection[step].length; start++) {
                best = best + collection[step][start];
            }
        }
        return best;
    }
}
