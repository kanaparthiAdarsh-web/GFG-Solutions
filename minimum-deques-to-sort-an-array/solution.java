/*
 * AnyPush — AI explanation
 * Core Idea:
 * To find the minimum number of deques required to sort the array, we map each element to its sorted rank order while preserving its original index using a packed long array. Sorting this transformed array allows us to track the relative sequence of original indices; every local peak in these index transitions forces a split, signaling that the current element cannot continue in the same monotonic deque.
 *
 * Complexity:
 * Time Complexity: O(N log N) due to the sorting step of the packed elements.
 * Space Complexity: O(N) to store the packed long array of size N alongside original indices.
 *
 * Why This Approach:
 * This greedy index-transition check is efficient because it reduces a complex multidimensional simulation into a simple linear scan over sorted ranks, bypassing the need to explicitly build or maintain active deques.
 *
 * Trade-off & Naive Alternatives:
 * A more naive simulation would attempt to greedily insert elements into existing deques, leading to O(N^2) worst-case comparisons or complex interval-tree overhead. While this sort-and-count solution runs optimally fast, it relies on primitive bit-packing hacks to bundle value and index into a single long, which hurts code readability and could be cleaned up using a custom Pair object or parallel arrays without sacrificing asymptotic performance.
 */

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if (n <= 2) 
            return 1;

        long[] packed = new long[n];
        for (int i = 0; i < n; i++)
            packed[i] = ((long) arr[i] << 20) | i;
        Arrays.sort(packed);

        int deques = 1;
        int prev = (int) (packed[0] & 0xFFFFF);
        int curr = (int) (packed[1] & 0xFFFFF);

        for (int i = 2; i < n; i++) {
            int next = (int) (packed[i] & 0xFFFFF);
            if (prev < curr && curr > next)
                deques++;
            prev = curr;
            curr = next;
        }

        return deques;
    }
}
