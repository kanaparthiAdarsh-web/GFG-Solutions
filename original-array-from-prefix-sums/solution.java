/*
 * AnyPush — AI explanation
 * (AnyPush: AI explanation unavailable — Gemini error 503: {
 *   "error": {
 *     "code": 503,
 *     "message": "This model is currently experiencing high demand. Spikes in demand are usually temporary. Please try again later.",
 *     "status": "UNAVAILABLE"
 *   }
 * }
 * )
 */

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> result = new ArrayList<>(presum.length);
        int previous = 0;
        for (int sum : presum) {
            result.add(sum - previous);
            previous = sum;
        }
        return result;
    }
}
