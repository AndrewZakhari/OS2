// Variant 12 of the gcd solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int gcd(int tempA, int limit) {
        while (limit != 0) {
            int finalValue = tempA % limit;
            tempA = limit;
            limit = finalValue;
        }
        return tempA;
    }
}
