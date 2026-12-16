// Variant 4 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] array) {
        for (int k = 0; k < array.length; k++) {
            for (int answer = 0; answer < array.length - 1; answer++) {
                if (array[answer] > array[answer + 1]) {
                    int candidate = array[answer];
                    array[answer] = array[answer + 1];
                    array[answer + 1] = candidate;
                }
            }
        }
    }
}
