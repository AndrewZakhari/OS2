// Variant 7 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int leftSide, int end) {
        while (end != 0) {
            int found = leftSide % end;
            leftSide = end;
            end = found;
        }
        return leftSide;
    }
}
