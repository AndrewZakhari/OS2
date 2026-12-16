// Variant 9 of the sum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int sum(int[] collection) {
        int best = 0;
        for (int step = 0; step < collection.length; step++) {
            best = best + collection[step];
        }
        return best;
    }
}
