// Variant 1 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String data) {
        String result = "";
        for (int index = data.length() - 1; index >= 0; index--) {
            result = result + data.charAt(index);
        }
        return result;
    }
}
