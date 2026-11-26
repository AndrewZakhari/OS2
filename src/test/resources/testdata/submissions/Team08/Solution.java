// Team 08 - renamed copy of Team05 (factorial)
public class Solution {
    public static long factorial(int input) {
        long product = 1;
        for (int counter = 2; counter <= input; counter++) {
            product = product * counter;
        }
        return product;
    }
}
