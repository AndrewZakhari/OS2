// Variant 8 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int a) {
        long count = 1;
        for (int offset = 2; offset <= a; offset++) {
            count = count * offset;
        }
        return count;
    }
}
