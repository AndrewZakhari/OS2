// Variant 3 of the reverse solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static String reverse(String numbers) {
        String accumulator = "";
        for (int cursor = numbers.length() - 1; cursor >= 0; cursor--) {
            accumulator = accumulator + numbers.charAt(cursor);
        }
        return accumulator;
    }
}
