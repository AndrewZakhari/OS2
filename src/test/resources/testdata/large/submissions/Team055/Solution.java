// Variant 2 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] items) {
        for (int pos = 0; pos < items.length; pos++) {
            for (int sum = 0; sum < items.length - 1; sum++) {
                if (items[sum] > items[sum + 1]) {
                    int key = items[sum];
                    items[sum] = items[sum + 1];
                    items[sum + 1] = key;
                }
            }
        }
    }
}
