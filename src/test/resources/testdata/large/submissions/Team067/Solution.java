// Variant 1 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] data, int first) {
        int index = 0;
        int result = data.length - 1;
        while (index <= result) {
            int second = (index + result) / 2;
            if (data[second] == first) return second;
            if (data[second] < first) {
                index = second + 1;
            } else {
                result = second - 1;
            }
        }
        return -1;
    }
}
