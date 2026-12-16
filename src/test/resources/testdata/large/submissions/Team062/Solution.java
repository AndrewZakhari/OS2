// Variant 9 of the bubble solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static void bubbleSort(int[] collection) {
        for (int step = 0; step < collection.length; step++) {
            for (int best = 0; best < collection.length - 1; best++) {
                if (collection[best] > collection[best + 1]) {
                    int start = collection[best];
                    collection[best] = collection[best + 1];
                    collection[best + 1] = start;
                }
            }
        }
    }
}
