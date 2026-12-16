// Variant 7 of the sum solution (renamed identifiers)
public class Solution {
    public static int sum(int[] elements) {
        int found = 0;
        for (int ptr = 0; ptr < elements.length; ptr++) {
            found = found + elements[ptr];
        }
        return found;
    }
}
