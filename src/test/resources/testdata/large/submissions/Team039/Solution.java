// Variant 12 of the factorial solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static long factorial(int tempA) {
        long finalValue = 1;
        for (int scan = 2; scan <= tempA; scan++) {
            finalValue = finalValue * scan;
        }
        return finalValue;
    }
}
