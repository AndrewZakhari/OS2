// Variant 10 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int max(int[] tokens) {
        int current = tokens[0];
        for (int idx = 1; idx < tokens.length; idx++) {
            if (tokens[idx] > current) {
                current = tokens[idx];
            }
        }
        return current;
    }

    public static int min(int[] tokens) {
        int current = tokens[0];
        for (int idx = 1; idx < tokens.length; idx++) {
            if (tokens[idx] < current) {
                current = tokens[idx];
            }
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
