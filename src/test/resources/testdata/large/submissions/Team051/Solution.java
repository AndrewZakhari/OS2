// Variant 11 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int leftValue, int tempB) {
        while (tempB != 0) {
            int aggregated = leftValue % tempB;
            leftValue = tempB;
            tempB = aggregated;
        }
        return leftValue;
    }
}
