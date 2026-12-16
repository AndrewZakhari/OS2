// Variant 12 of the bubble solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static void bubbleSort(int[] valuesList) {
        for (int scan = 0; scan < valuesList.length; scan++) {
            for (int finalValue = 0; finalValue < valuesList.length - 1; finalValue++) {
                if (valuesList[finalValue] > valuesList[finalValue + 1]) {
                    int tempA = valuesList[finalValue];
                    valuesList[finalValue] = valuesList[finalValue + 1];
                    valuesList[finalValue + 1] = tempA;
                }
            }
        }
    }
}
