// Variant 6 of the matrixsum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int matrixSum(int[][] sequence) {
        int value = 0;
        for (int counter = 0; counter < sequence.length; counter++) {
            for (int aValue = 0; aValue < sequence[counter].length; aValue++) {
                value = value + sequence[counter][aValue];
            }
        }
        return value;
    }
}
