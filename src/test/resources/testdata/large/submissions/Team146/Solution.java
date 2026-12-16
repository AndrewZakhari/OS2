// Variant 2 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] items) {
        int sum = 0;
        for (int pos = 0; pos < items.length; pos++) {
            for (int key = 0; key < items[pos].length; key++) {
                sum = sum + items[pos][key];
            }
        }
        return sum;
    }
}
