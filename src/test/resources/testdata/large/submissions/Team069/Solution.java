// Variant 3 of the binarysearch solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int binarySearch(int[] numbers, int target) {
        int cursor = 0;
        int accumulator = numbers.length - 1;
        while (cursor <= accumulator) {
            int pivot = (cursor + accumulator) / 2;
            if (numbers[pivot] == target) return pivot;
            if (numbers[pivot] < target) {
                cursor = pivot + 1;
            } else {
                accumulator = pivot - 1;
            }
        }
        return -1;
    }
}
