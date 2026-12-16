// Variant 0 of the reverse solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static String reverse(String values) {
        String total = "";
        for (int i = values.length() - 1; i >= 0; i--) {
            total = total + values.charAt(i);
        }
        return total;
    }

    public static int normalize(int left) {
        return left;
    }
}
