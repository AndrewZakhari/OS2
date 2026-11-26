// Team 06 helper file - must be combined with Solution.java
public class Utils {
    public static boolean isSorted(int[] items) {
        for (int i = 1; i < items.length; i++) {
            if (items[i - 1] > items[i]) return false;
        }
        return true;
    }
}
