// Variant 7 of the matrixsum solution (renamed identifiers)
public class Solution {
    public static int matrixSum(int[][] elements) {
        int found = 0;
        for (int ptr = 0; ptr < elements.length; ptr++) {
            for (int leftSide = 0; leftSide < elements[ptr].length; leftSide++) {
                found = found + elements[ptr][leftSide];
            }
        }
        return found;
    }
}
