// Team 02 - renamed variables and extra comments (modified copy of Team01)
public class Solution {
    /* Adds every number in the array. */
    public static int sumNumbers(int[] numbers) {
        int accumulator = 0;
        for (int position = 0; position < numbers.length; position++) {
            accumulator = accumulator + numbers[position];
        }
        return accumulator;
    }
    // Finds the largest value.
    public static int maxNumber(int[] numbers) {
        int largest = numbers[0];
        for (int position = 1; position < numbers.length; position++) {
            if (numbers[position] > largest) {
                largest = numbers[position];
            }
        }
        return largest;
    }
}
