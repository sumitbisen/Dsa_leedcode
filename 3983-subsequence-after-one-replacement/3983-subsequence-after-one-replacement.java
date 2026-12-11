
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Find earliest positions for matching prefix
        int j = 0;
        left[0] = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m + 1;
            } else {
                left[i + 1] = ++j;
            }
        }

        // Find latest positions for matching suffix
        j = m - 1;
        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j--;
            }
        }

        // Check if one character can be replaced
        if (left[n] <= m) {
            return true;
        }

        for (int i = 0; i < n; i++) {

            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
