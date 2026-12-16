// Variant 12 of the maxmin solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int min(int[] valuesList) {
        int finalValue = valuesList[0];
        for (int scan = 1; scan < valuesList.length; scan++) {
            if (valuesList[scan] < finalValue) {
                finalValue = valuesList[scan];
            }
        }
        return finalValue;
    }

    public static int max(int[] valuesList) {
        int finalValue = valuesList[0];
        for (int scan = 1; scan < valuesList.length; scan++) {
            if (valuesList[scan] > finalValue) {
                finalValue = valuesList[scan];
            }
        }
        return finalValue;
    }
}
