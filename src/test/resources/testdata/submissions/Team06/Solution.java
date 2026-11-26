// Team 06 - original: bubble sort in two files
public class Solution {
    public static void bubbleSort(int[] items) {
        for (int pass = 0; pass < items.length; pass++) {
            for (int j = 0; j < items.length - 1; j++) {
                if (items[j] > items[j + 1]) {
                    int tmp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = tmp;
                }
            }
        }
    }
}
