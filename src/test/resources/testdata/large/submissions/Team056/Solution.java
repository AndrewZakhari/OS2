// Variant 3 of the bubble solution (renamed identifiers)
// Comments added by this submission.
public class Solution {
    public static void bubbleSort(int[] numbers) {
        for (int cursor = 0; cursor < numbers.length; cursor++) {
            for (int accumulator = 0; accumulator < numbers.length - 1; accumulator++) {
                if (numbers[accumulator] > numbers[accumulator + 1]) {
                    int target = numbers[accumulator];
                    numbers[accumulator] = numbers[accumulator + 1];
                    numbers[accumulator + 1] = target;
                }
            }
        }
    }
}
