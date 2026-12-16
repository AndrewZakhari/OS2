// Variant 11 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String buffer) {
        String aggregated = "";
        for (int slot = buffer.length() - 1; slot >= 0; slot--) {
            aggregated = aggregated + buffer.charAt(slot);
        }
        return aggregated;
    }
}
