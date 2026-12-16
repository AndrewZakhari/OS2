// Variant 10 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int bound, int other) {
        while (other != 0) {
            int current = bound % other;
            bound = other;
            other = current;
        }
        return bound;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
