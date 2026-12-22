/*
 * AnyPush — AI explanation
 * Problem: Total Point Counts from Intervals (GeeksforGeeks, Easy)
 * Language: Java
 *
 * Core Idea:
 * This solution uses a difference array technique to efficiently handle range-add
 * updates. Instead of iterating through every point in each interval and adding the
 * count (which would be slow for large intervals), we mark the start of the interval
 * with the count and the point just after the interval's end with the negated count.
 * A final prefix sum pass resolves these markers into the exact total for each point.
 *
 * Complexity:
 * - Time Complexity: O(n + k), where n is the number of points and k is the number
 *   of intervals, because we do a single pass over intervals to populate the
 *   difference array and a single pass to compute prefix sums.
 * - Space Complexity: O(n) auxiliary space to store the result/difference array.
 *
 * Why this approach:
 * It avoids the O(n * k) bottleneck of naive nested loops, transforming expensive
 * range updates into constant-time boundary operations.
 *
 * Trade-offs and past lessons:
 * A naive simulation approach updating every index per interval would result in
 * TLE under heavy constraints; learning this difference-array pattern is essential
 * for scaling range-update problems, though handling coordinate compression would
 * further be needed if n were extremely large and sparse.
 */

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] res = new int[n];

        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];
            res[l] += count;
            if (r + 1 < n)
                res[r + 1] -= count;
        }

        for (int i = 1; i < n; res[i] += res[i - 1],i++);

        return res;
    }
}
