// Variant 8 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] source) {
        for (int offset = 0; offset < source.length; offset++) {
            for (int count = 0; count < source.length - 1; count++) {
                if (source[count] > source[count + 1]) {
                    int a = source[count];
                    source[count] = source[count + 1];
                    source[count + 1] = a;
                }
            }
        }
    }
}
