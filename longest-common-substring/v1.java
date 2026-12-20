/*
 * AnyPush — AI explanation
 * Problem: Longest Common Substring (GeeksforGeeks Medium)
 * Language: Java
 *
 * Approach:
 * This solution uses bottom-up Dynamic Programming optimized to a 1D array.
 * Since each row in a standard 2D DP table depends only on the previous row,
 * we iterate backwards from the end of the shorter string to safely update
 * a single-row state in place without overwriting needed past values.
 *
 * Complexity:
 * - Time:  O(N * M), where N and M are the lengths of the strings, due to nested iteration.
 * - Space: O(min(N, M)), achieved by storing only a single row mapped to the shorter string.
 *
 * Why this choice:
 * Swapping strings to ensure we allocate space based on the smaller string minimizes
 * memory overhead, making it ideal for competitive programming constraints where
 * full 2D tables easily risk memory limit violations on large inputs.
 *
 * What we learned:
 * A naive brute-force check of all substring pairs would cost O(N^2 * M^2) time,
 * which is far too slow. While this 1D DP is optimal in space, a more advanced
 * approach like Suffix Automata or Suffix Arrays could drop the time complexity
 * further to O(N + M), though it is overkill and harder to implement under time pressure.
 */

class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if (n == 0 || m == 0) 
            return 0;

        if (n < m) {
            String tmp = s1;
            s1 = s2;
            s2 = tmp;
            int t = n;
            n = m;
            m = t;
        }

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        int[] dp = new int[m + 1];
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            char c = a[i];
            for (int j = m; j >= 1; j--)
                if (c == b[j - 1]) {
                    int val = dp[j - 1] + 1;
                    dp[j] = val;
                    if (val > maxLen) 
                        maxLen = val;
                } else
                    dp[j] = 0;
        }

        return maxLen;
    }
}
