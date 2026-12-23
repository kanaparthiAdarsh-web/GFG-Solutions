/*
 * AnyPush — AI explanation
 * The problem asks us to build the lexicographically largest permutation by processing elements sequentially and inserting each either at the front or the back of our growing sequence.
 * We achieve this greedily: maintaining a pseudo-deque using a fixed array, we compare each incoming element with the current front. If it is greater or equal, we prepend it to keep larger values at the most significant positions; otherwise, we append it.
 * Time Complexity: O(N) because we iterate through the input array once and place each element in constant time.
 * Space Complexity: O(N) for the backing array and result list to store the rearranged elements.
 * This linear greedy approach is optimal because making locally optimal choices at each step guarantees the globally largest lexicographical result without needing costly sorting.
 * A more naive simulation using a standard LinkedList or repeated array insertions would have cost O(N^2) due to shifting overhead; using a centrally-allocated array as a deque eliminates this overhead entirely.
 */

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        int n = arr.length;
        int[] deque = new int[2 * n];
        int left = n;
        int right = n;

        deque[--left] = arr[0];
        for (int i = 1; i < n; i++)
            if (arr[i] >= deque[left])
                deque[--left] = arr[i];
            else
                deque[right++] = arr[i];

        ArrayList<Integer> res = new ArrayList<>(n);
        for (int i = left; i < right; res.add(deque[i]),i++);

        return res;
    }
}
