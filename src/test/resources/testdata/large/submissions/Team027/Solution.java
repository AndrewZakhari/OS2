// Variant 0 of the factorial solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long factorial(int left) {
        long total = 1;
        for (int i = 2; i <= left; i++) {
            total = total * i;
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
