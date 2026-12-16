// Variant 12 of the binarysearch solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int binarySearch(int[] valuesList, int tempA) {
        int scan = 0;
        int finalValue = valuesList.length - 1;
        while (scan <= finalValue) {
            int limit = (scan + finalValue) / 2;
            if (valuesList[limit] == tempA) return limit;
            if (valuesList[limit] < tempA) {
                scan = limit + 1;
            } else {
                finalValue = limit - 1;
            }
        }
        return -1;
    }
}
