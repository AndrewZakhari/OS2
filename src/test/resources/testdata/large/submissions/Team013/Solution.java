// Variant 12 of the sum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int sum(int[] valuesList) {
        int finalValue = 0;
        for (int scan = 0; scan < valuesList.length; scan++) {
            finalValue = finalValue + valuesList[scan];
        }
        return finalValue;
    }
}
