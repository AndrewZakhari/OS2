// Variant 12 of the reverse solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static String reverse(String valuesList) {
        String finalValue = "";
        for (int scan = valuesList.length() - 1; scan >= 0; scan--) {
            finalValue = finalValue + valuesList.charAt(scan);
        }
        return finalValue;
    }
}
