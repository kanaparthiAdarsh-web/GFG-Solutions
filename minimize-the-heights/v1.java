/*
 * AnyPush — AI explanation
 * Problem: Minimize the Heights (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach:
 * 1. Sort the array so that adjacent elements define potential boundary heights.
 * 2. Initialize the minimum possible difference assuming we increase the smallest element (arr[0] + k)
 *    and decrease the largest element (arr[n-1] - k).
 * 3. Iterate through the sorted array, treating each element as a partition point. For every index i,
 *    we either decrease arr[i] by k (making it a candidate new minimum) or increase arr[i-1] by k
 *    (making it a candidate new maximum), updating the global minimum difference along the way.
 *
 * Complexity:
 * - Time Complexity: O(N log N) due to the initial sorting step, followed by a single linear scan O(N).
 * - Space Complexity: O(1) auxiliary space, modifying or processing in place beyond the sorting overhead.
 *
 * Trade-off & Why this approach:
 * A naive brute-force approach would test all 2^N possible addition/subtraction combinations of k,
 * leading to an exponential O(2^N) time limit failure. Sorting transforms a combinatorial explosion
 * into a disciplined linear scan by guaranteeing that the new minimum and maximum will always
 * border the chosen split point.
 *
 * Room for improvement:
 * While optimal in time complexity for a comparison-based approach, the initial sorting step dominates
 * the runtime; a linear-time partition-based selection could theoretically bypass full sorting, though
 * it would add significant code complexity for negligible real-world gain given standard constraints.
 */

class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);

        int ans = arr[n - 1] - arr[0];
        int small = arr[0] + k;
        int large = arr[n - 1] - k;

        for (int i = 1; i < n; i++) {
            if (arr[i] < k) 
                continue;
            int minVal = Math.min(small, arr[i] - k);
            int maxVal = Math.max(large, arr[i - 1] + k);
            ans = Math.min(ans, maxVal - minVal);
        }

        return ans;
    }
}
