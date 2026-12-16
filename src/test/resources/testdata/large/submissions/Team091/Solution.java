// Variant 12 of the fibonacci solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long fib(int tempA) {
        long finalValue = 0;
        long limit = 1;
        for (int scan = 0; scan < tempA; scan++) {
            long valuesList = finalValue + limit;
            finalValue = limit;
            limit = valuesList;
        }
        return finalValue;
    }
}
