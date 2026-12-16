// Variant 2 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int max(int[] items) {
        int sum = items[0];
        for (int pos = 1; pos < items.length; pos++) {
            if (items[pos] > sum) {
                sum = items[pos];
            }
        }
        return sum;
    }

    public static int min(int[] items) {
        int sum = items[0];
        for (int pos = 1; pos < items.length; pos++) {
            if (items[pos] < sum) {
                sum = items[pos];
            }
        }
        return sum;
    }
}
