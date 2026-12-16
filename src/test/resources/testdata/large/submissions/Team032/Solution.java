// Variant 5 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int item) {
        long output = 1;
        for (int j = 2; j <= item; j++) {
            output = output * j;
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
