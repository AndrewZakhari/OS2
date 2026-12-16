// Variant 7 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int leftSide) {
        long found = 0;
        long end = 1;
        for (int ptr = 0; ptr < leftSide; ptr++) {
            long elements = found + end;
            found = end;
            end = elements;
        }
        return found;
    }
}
