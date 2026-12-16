// Variant 1 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] data) {
        int result = 0;
        for (int index = 0; index < data.length; index++) {
            result = result + data[index];
        }
        return result;
    }
}
