/*
 * AnyPush — AI explanation
 * Problem: Longest Equal Subarray with K Increments (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach:
 * This solution uses
 */

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int[] dq = new int[n];
        int head = 0, tail = 0;

        long sum = 0;
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            int val = arr[right];
            sum += val;

            while (head < tail && arr[dq[tail - 1]] <= val)
                tail--;
            dq[tail++] = right;

            while ((long) (right - left + 1) * arr[dq[head]] - sum > k) {
                sum -= arr[left];
                if (dq[head] == left)
                    head++;
                left++;
            }

            int len = right - left + 1;
            if (len > maxLen)
                maxLen = len;
        }

        return maxLen;
    }
}
