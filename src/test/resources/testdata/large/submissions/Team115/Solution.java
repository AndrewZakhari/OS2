// Variant 10 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String tokens) {
        String current = "";
        for (int idx = tokens.length() - 1; idx >= 0; idx--) {
            current = current + tokens.charAt(idx);
        }
        return current;
    }

    public static int normalize(int bound) {
        return bound;
    }
}
