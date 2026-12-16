// Variant 10 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] tokens) {
        int current = 0;
        for (int idx = 0; idx < tokens.length; idx++) {
            for (int bound = 0; bound < tokens[idx].length; bound++) {
                current = current + tokens[idx][bound];
            }
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
