// Variant 1 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int max(int[] data) {
        int result = data[0];
        for (int index = 1; index < data.length; index++) {
            if (data[index] > result) {
                result = data[index];
            }
        }
        return result;
    }

    public static int min(int[] data) {
        int result = data[0];
        for (int index = 1; index < data.length; index++) {
            if (data[index] < result) {
                result = data[index];
            }
        }
        return result;
    }
}
