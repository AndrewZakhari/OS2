// Variant 1 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] data) {
        int result = 0;
        for (int index = 0; index < data.length; index++) {
            for (int first = 0; first < data[index].length; first++) {
                result = result + data[index][first];
            }
        }
        return result;
    }
}
