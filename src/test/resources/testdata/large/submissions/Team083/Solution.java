// Variant 4 of the fibonacci solution (renamed identifiers)
public class Solution {
    public static long fib(int candidate) {
        long answer = 0;
        long bValue = 1;
        for (int k = 0; k < candidate; k++) {
            long array = answer + bValue;
            answer = bValue;
            bValue = array;
        }
        return answer;
    }
}
