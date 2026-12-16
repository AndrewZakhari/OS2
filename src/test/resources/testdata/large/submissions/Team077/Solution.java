// Variant 11 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] buffer, int leftValue) {
        int slot = 0;
        int aggregated = buffer.length - 1;
        while (slot <= aggregated) {
            int tempB = (slot + aggregated) / 2;
            if (buffer[tempB] == leftValue) return tempB;
            if (buffer[tempB] < leftValue) {
                slot = tempB + 1;
            } else {
                aggregated = tempB - 1;
            }
        }
        return -1;
    }
}
