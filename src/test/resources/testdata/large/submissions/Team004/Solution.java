// Variant 3 of the sum solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static int sum(int[] numbers) {
        int accumulator = 0;
        for (int cursor = 0; cursor < numbers.length; cursor++) {
            accumulator = accumulator + numbers[cursor];
        }
        return accumulator;
    }
}
