// Variant 5 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int item, int rightSide) {
        while (rightSide != 0) {
            int output = item % rightSide;
            item = rightSide;
            rightSide = output;
        }
        return item;
    }

    public static int normalize(int item) {
        return item;
    }
}
