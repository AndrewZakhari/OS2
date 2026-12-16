// Variant 10 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] tokens) {
        int current = 0;
        for (int idx = 0; idx < tokens.length; idx++) {
            current = current + tokens[idx];
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
