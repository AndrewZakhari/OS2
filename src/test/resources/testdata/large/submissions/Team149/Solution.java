// Variant 5 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] input) {
        int output = 0;
        for (int j = 0; j < input.length; j++) {
            for (int item = 0; item < input[j].length; item++) {
                output = output + input[j][item];
            }
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
