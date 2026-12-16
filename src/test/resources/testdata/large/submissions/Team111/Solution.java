// Variant 6 of the reverse solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static String reverse(String sequence) {
        String value = "";
        for (int counter = sequence.length() - 1; counter >= 0; counter--) {
            value = value + sequence.charAt(counter);
        }
        return value;
    }
}
