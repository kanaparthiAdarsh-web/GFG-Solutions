/*
 * AnyPush — AI explanation
 * The core idea is to compute the Nth term of a sliding-window product sequence in O(N) time using a two-stack queue structure. This design maintains prefix and suffix products over a rolling window of size k, allowing efficient O(1) amortized queue push and pop operations with modular arithmetic.
 * Time Complexity: O(N) because each element enters and leaves the structural stacks a constant number of times.
 * Space Complexity: O(K) because the internal stacks never exceed the window size K.
 * This approach is chosen over a naive simulation because recomputing the product of k elements at every step would yield an inefficient O(N * K) solution that fails on larger constraints. While cleaner than nested loops, this queue-stack hybrid trades away code simplicity for optimal performance; a simpler approach using modular inverse could theoretically achieve O(K log MOD) for repeating patterns, though it requires conditions that do not hold for general inputs where zero-modulus values disrupt division.
 */

class Solution {
    public int findNthTerm(int n, int[] arr) {
        final long MOD = 1_000_000_007L;
        int k = arr.length;
        if (n < k)
            return (int) (arr[n] % MOD);

        int[] inVals = new int[k];
        int[] outProds = new int[k];
        int inTop = 0;
        int outTop = 0;
        long inProd = 1;

        for (int i = 0; i < k; i++) {
            long val = arr[i] % MOD;
            inVals[inTop++] = (int) val;
            inProd = (inProd * val) % MOD;
        }

        for (int i = k; ; i++) {
            long prod = outTop > 0 ? (outProds[outTop - 1] * inProd) % MOD : inProd;
            if (i == n)
                return (int) prod;

            if (outTop == 0) {
                long p = 1;
                while (inTop > 0) {
                    p = (p * inVals[--inTop]) % MOD;
                    outProds[outTop++] = (int) p;
                }
                inProd = 1;
            }
            outTop--;

            inVals[inTop++] = (int) prod;
            inProd = (inProd * prod) % MOD;
        }
    }
}
