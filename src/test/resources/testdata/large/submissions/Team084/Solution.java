// Variant 5 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int item) {
        long output = 0;
        long rightSide = 1;
        for (int j = 0; j < item; j++) {
            long input = output + rightSide;
            output = rightSide;
            rightSide = input;
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
