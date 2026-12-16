// Variant 8 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int min(int[] source) {
        int count = source[0];
        for (int offset = 1; offset < source.length; offset++) {
            if (source[offset] < count) {
                count = source[offset];
            }
        }
        return count;
    }

    public static int max(int[] source) {
        int count = source[0];
        for (int offset = 1; offset < source.length; offset++) {
            if (source[offset] > count) {
                count = source[offset];
            }
        }
        return count;
    }
}
