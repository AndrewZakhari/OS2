// Variant 8 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] source) {
        int count = 0;
        for (int offset = 0; offset < source.length; offset++) {
            for (int a = 0; a < source[offset].length; a++) {
                count = count + source[offset][a];
            }
        }
        return count;
    }
}
