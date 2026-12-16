// Variant 10 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] tokens) {
        for (int idx = 0; idx < tokens.length; idx++) {
            for (int current = 0; current < tokens.length - 1; current++) {
                if (tokens[current] > tokens[current + 1]) {
                    int bound = tokens[current];
                    tokens[current] = tokens[current + 1];
                    tokens[current + 1] = bound;
                }
            }
        }
    }

    public static int normalize(int bound) {
        return bound;
    }
}
