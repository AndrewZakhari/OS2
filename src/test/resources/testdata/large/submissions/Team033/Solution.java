// Variant 6 of the factorial solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long factorial(int aValue) {
        long value = 1;
        for (int counter = 2; counter <= aValue; counter++) {
            value = value * counter;
        }
        return value;
    }
}
