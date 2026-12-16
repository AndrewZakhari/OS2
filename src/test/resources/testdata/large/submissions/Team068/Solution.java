// Variant 2 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] items, int key) {
        int pos = 0;
        int sum = items.length - 1;
        while (pos <= sum) {
            int middle = (pos + sum) / 2;
            if (items[middle] == key) return middle;
            if (items[middle] < key) {
                pos = middle + 1;
            } else {
                sum = middle - 1;
            }
        }
        return -1;
    }
}
