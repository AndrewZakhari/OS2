// Team 01 - original solution
public class Solution {
    public static int sumNumbers(int[] values) {
        int total = 0;
        for (int index = 0; index < values.length; index++) {
            total = total + values[index];
        }
        return total;
    }
    public static int maxNumber(int[] values) {
        int best = values[0];
        for (int index = 1; index < values.length; index++) {
            if (values[index] > best) {
                best = values[index];
            }
        }
        return best;
    }
}
