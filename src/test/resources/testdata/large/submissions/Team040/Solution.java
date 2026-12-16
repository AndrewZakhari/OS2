// Variant 0 of the gcd solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int gcd(int left, int right) {
        while (right != 0) {
            int total = left % right;
            left = right;
            right = total;
        }
        return left;
    }

    public static int normalize(int left) {
        return left;
    }
}
