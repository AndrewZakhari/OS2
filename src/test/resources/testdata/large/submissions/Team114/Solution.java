// Variant 9 of the reverse solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static String reverse(String collection) {
        String best = "";
        for (int step = collection.length() - 1; step >= 0; step--) {
            best = best + collection.charAt(step);
        }
        return best;
    }
}
