package assignment02;

public class FindDupSolution {

    /*
     * Precondition:
     *   The input arrays are non-null.
     *   The arrays have at least one matching value at the same index.
     *
     * Postcondition:
     *   The method returns the first index where the two arrays match.
     */
    public static int findDupPre(int[] a, int[] b) {
        for (int i = 0; ; i++) {
            if (a[i] == b[i]) {
                return i;
            }
        }
    }

    /**
     * Total version after transforming preconditions into postconditions.
     *
     * New Postconditions:
     *   If either array is null, the method returns -1.
     *   If there is no index i such that a[i] == b[i], the method returns -1.
     *   Otherwise, the method returns the smallest index i such that a[i] == b[i].
     */
    public static int findDupTotal(int[] a, int[] b) {

        if (a == null || b == null) {
            return -1;
        }

        int n = Math.min(a.length, b.length);

        for (int i = 0; i < n; i++) {
            if (a[i] == b[i]) {
                return i;
            }
        }

        return -1;
    }
}