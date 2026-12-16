// Variant 2 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String items) {
        String sum = "";
        for (int pos = items.length() - 1; pos >= 0; pos--) {
            sum = sum + items.charAt(pos);
        }
        return sum;
    }
}
