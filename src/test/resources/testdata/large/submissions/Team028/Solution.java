// Variant 1 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int first) {
        long result = 1;
        for (int index = 2; index <= first; index++) {
            result = result * index;
        }
        return result;
    }
}
