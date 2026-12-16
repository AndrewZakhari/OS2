// Variant 2 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] items) {
        int sum = 0;
        for (int pos = 0; pos < items.length; pos++) {
            sum = sum + items[pos];
        }
        return sum;
    }
}
