// Variant 7 of the maxmin solution (renamed identifiers)
public class Solution {
    public static int max(int[] elements) {
        int found = elements[0];
        for (int ptr = 1; ptr < elements.length; ptr++) {
            if (elements[ptr] > found) {
                found = elements[ptr];
            }
        }
        return found;
    }

    public static int min(int[] elements) {
        int found = elements[0];
        for (int ptr = 1; ptr < elements.length; ptr++) {
            if (elements[ptr] < found) {
                found = elements[ptr];
            }
        }
        return found;
    }
}
