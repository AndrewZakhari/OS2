// Team 10 - copy of Team09 with renamed variables and added comments
public class Solution {
    /* Search a sorted array. */
    public static int binarySearch(int[] array, int key) {
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int midpoint = (left + right) / 2;
            if (array[midpoint] == key) return midpoint;
            if (array[midpoint] < key) left = midpoint + 1;
            else right = midpoint - 1;
        }
        return -1;
    }
}
