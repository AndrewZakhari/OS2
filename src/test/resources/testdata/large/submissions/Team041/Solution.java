// Variant 1 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int first, int second) {
        while (second != 0) {
            int result = first % second;
            first = second;
            second = result;
        }
        return first;
    }
}
