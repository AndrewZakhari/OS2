// Variant 6 of the gcd solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int gcd(int aValue, int b) {
        while (b != 0) {
            int value = aValue % b;
            aValue = b;
            b = value;
        }
        return aValue;
    }
}
