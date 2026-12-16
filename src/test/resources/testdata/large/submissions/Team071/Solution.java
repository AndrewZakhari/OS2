// Variant 5 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] input, int item) {
        int j = 0;
        int output = input.length - 1;
        while (j <= output) {
            int rightSide = (j + output) / 2;
            if (input[rightSide] == item) return rightSide;
            if (input[rightSide] < item) {
                j = rightSide + 1;
            } else {
                output = rightSide - 1;
            }
        }
        return -1;
    }

    public static int normalize(int item) {
        return item;
    }
}
