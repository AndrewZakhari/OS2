// Variant 6 of the bubble solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static void bubbleSort(int[] sequence) {
        for (int counter = 0; counter < sequence.length; counter++) {
            for (int value = 0; value < sequence.length - 1; value++) {
                if (sequence[value] > sequence[value + 1]) {
                    int aValue = sequence[value];
                    sequence[value] = sequence[value + 1];
                    sequence[value + 1] = aValue;
                }
            }
        }
    }
}
