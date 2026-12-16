// Variant 9 of the maxmin solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int max(int[] collection) {
        int best = collection[0];
        for (int step = 1; step < collection.length; step++) {
            if (collection[step] > best) {
                best = collection[step];
            }
        }
        return best;
    }

    public static int min(int[] collection) {
        int best = collection[0];
        for (int step = 1; step < collection.length; step++) {
            if (collection[step] < best) {
                best = collection[step];
            }
        }
        return best;
    }
}
