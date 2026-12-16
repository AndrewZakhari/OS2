// Variant 7 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int leftSide) {
        long found = 1;
        for (int ptr = 2; ptr <= leftSide; ptr++) {
            found = found * ptr;
        }
        return found;
    }
}
