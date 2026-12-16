// Variant 2 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int key) {
        long sum = 1;
        for (int pos = 2; pos <= key; pos++) {
            sum = sum * pos;
        }
        return sum;
    }
}
