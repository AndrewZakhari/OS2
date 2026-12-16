// Variant 3 of the maxmin solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int max(int[] numbers) {
        int accumulator = numbers[0];
        for (int cursor = 1; cursor < numbers.length; cursor++) {
            if (numbers[cursor] > accumulator) {
                accumulator = numbers[cursor];
            }
        }
        return accumulator;
    }

    public static int min(int[] numbers) {
        int accumulator = numbers[0];
        for (int cursor = 1; cursor < numbers.length; cursor++) {
            if (numbers[cursor] < accumulator) {
                accumulator = numbers[cursor];
            }
        }
        return accumulator;
    }
}
