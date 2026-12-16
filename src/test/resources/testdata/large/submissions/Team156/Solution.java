// Variant 12 of the matrixsum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int matrixSum(int[][] valuesList) {
        int finalValue = 0;
        for (int scan = 0; scan < valuesList.length; scan++) {
            for (int tempA = 0; tempA < valuesList[scan].length; tempA++) {
                finalValue = finalValue + valuesList[scan][tempA];
            }
        }
        return finalValue;
    }
}
