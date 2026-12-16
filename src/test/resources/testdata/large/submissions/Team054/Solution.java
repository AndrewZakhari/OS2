// Variant 1 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] data) {
        for (int index = 0; index < data.length; index++) {
            for (int result = 0; result < data.length - 1; result++) {
                if (data[result] > data[result + 1]) {
                    int first = data[result];
                    data[result] = data[result + 1];
                    data[result + 1] = first;
                }
            }
        }
    }
}
