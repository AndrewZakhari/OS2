// Variant 6 of the binarysearch solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int binarySearch(int[] sequence, int aValue) {
        int counter = 0;
        int value = sequence.length - 1;
        while (counter <= value) {
            int b = (counter + value) / 2;
            if (sequence[b] == aValue) return b;
            if (sequence[b] < aValue) {
                counter = b + 1;
            } else {
                value = b - 1;
            }
        }
        return -1;
    }
}
