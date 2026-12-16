// Variant 4 of the factorial solution (renamed identifiers)
public class Solution {
    public static long factorial(int candidate) {
        long answer = 1;
        for (int k = 2; k <= candidate; k++) {
            answer = answer * k;
        }
        return answer;
    }
}
