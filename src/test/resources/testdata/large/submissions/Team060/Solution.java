// Variant 7 of the bubble solution (renamed identifiers)
public class Solution {
    public static void bubbleSort(int[] elements) {
        for (int ptr = 0; ptr < elements.length; ptr++) {
            for (int found = 0; found < elements.length - 1; found++) {
                if (elements[found] > elements[found + 1]) {
                    int leftSide = elements[found];
                    elements[found] = elements[found + 1];
                    elements[found + 1] = leftSide;
                }
            }
        }
    }
}
