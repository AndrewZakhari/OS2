// Variant 8 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int a, int mid) {
        while (mid != 0) {
            int count = a % mid;
            a = mid;
            mid = count;
        }
        return a;
    }
}
