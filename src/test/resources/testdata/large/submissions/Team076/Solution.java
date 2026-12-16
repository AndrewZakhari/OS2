// Variant 10 of the binarysearch solution (renamed identifiers)
public class Solution {
    public static int binarySearch(int[] tokens, int bound) {
        int idx = 0;
        int current = tokens.length - 1;
        while (idx <= current) {
            int other = (idx + current) / 2;
            if (tokens[other] == bound) return other;
            if (tokens[other] < bound) {
                idx = other + 1;
            } else {
                current = other - 1;
            }
        }
        return -1;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
