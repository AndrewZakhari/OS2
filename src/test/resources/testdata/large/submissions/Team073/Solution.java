// Variant 7 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] elements, int leftSide) {
        int ptr = 0;
        int found = elements.length - 1;
        while (ptr <= found) {
            int end = (ptr + found) / 2;
            if (elements[end] == leftSide) return end;
            if (elements[end] < leftSide) {
                ptr = end + 1;
            } else {
                found = end - 1;
            }
        }
        return -1;
    }
}
