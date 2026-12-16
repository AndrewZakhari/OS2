// Variant 8 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] source, int a) {
        int offset = 0;
        int count = source.length - 1;
        while (offset <= count) {
            int mid = (offset + count) / 2;
            if (source[mid] == a) return mid;
            if (source[mid] < a) {
                offset = mid + 1;
            } else {
                count = mid - 1;
            }
        }
        return -1;
    }
}
