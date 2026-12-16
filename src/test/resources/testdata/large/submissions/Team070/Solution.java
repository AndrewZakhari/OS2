// Variant 4 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] array, int candidate) {
        int k = 0;
        int answer = array.length - 1;
        while (k <= answer) {
            int bValue = (k + answer) / 2;
            if (array[bValue] == candidate) return bValue;
            if (array[bValue] < candidate) {
                k = bValue + 1;
            } else {
                answer = bValue - 1;
            }
        }
        return -1;
    }
}
