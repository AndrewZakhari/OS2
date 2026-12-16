// Variant 8 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String source) {
        String count = "";
        for (int offset = source.length() - 1; offset >= 0; offset--) {
            count = count + source.charAt(offset);
        }
        return count;
    }
}
