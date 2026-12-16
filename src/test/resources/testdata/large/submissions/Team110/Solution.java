// Variant 5 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String input) {
        String output = "";
        for (int j = input.length() - 1; j >= 0; j--) {
            output = output + input.charAt(j);
        }
        return output;
    }

    public static int normalize(int item) {
        return item;
    }
}
