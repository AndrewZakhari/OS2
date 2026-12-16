// Variant 3 of the matrixsum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int matrixSum(int[][] numbers) {
        int accumulator = 0;
        for (int cursor = 0; cursor < numbers.length; cursor++) {
            for (int target = 0; target < numbers[cursor].length; target++) {
                accumulator = accumulator + numbers[cursor][target];
            }
        }
        return accumulator;
    }
}
