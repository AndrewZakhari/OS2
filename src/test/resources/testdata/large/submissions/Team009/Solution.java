// Variant 8 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] source) {
        int count = 0;
        for (int offset = 0; offset < source.length; offset++) {
            count = count + source[offset];
        }
        return count;
    }
}
