// Variant 2 of the gcd solution (renamed identifiers)
public class Solution {
    public static int gcd(int key, int middle) {
        while (middle != 0) {
            int sum = key % middle;
            key = middle;
            middle = sum;
        }
        return key;
    }
}
