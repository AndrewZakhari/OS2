// Team 04 - partially similar to Team01, with an extra helper
public class Solution {
    public static int sumNumbers(int[] data) {
        int result = 0;
        for (int i = 0; i < data.length; i++) {
            result += data[i];
        }
        return result;
    }
    public static double average(int[] data) {
        return (double) sumNumbers(data) / data.length;
    }
    public static int minNumber(int[] data) {
        int smallest = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < smallest) smallest = data[i];
        }
        return smallest;
    }
}
