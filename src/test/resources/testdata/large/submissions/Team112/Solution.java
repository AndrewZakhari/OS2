// Variant 7 of the reverse solution (renamed identifiers)
public class Solution {
    public static String reverse(String elements) {
        String found = "";
        for (int ptr = elements.length() - 1; ptr >= 0; ptr--) {
            found = found + elements.charAt(ptr);
        }
        return found;
    }
}
