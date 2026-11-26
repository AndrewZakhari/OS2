// Team 05 - original: factorial
public class Solution {
    public static long factorial(int n) {
        long result = 1;
        for (int factor = 2; factor <= n; factor++) {
            result = result * factor;
        }
        return result;
    }
}
