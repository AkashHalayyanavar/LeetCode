class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int n = nums.length;
        int[] prefixSum = new int[n];

        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);

        int count = 0;

        // calculate prefix sum
        prefixSum[0] = nums[0];
        for (int i=1; i<n; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }

        for (int i=0; i<n; i++) {
            int reqNum = prefixSum[i] - k;

            count += mp.getOrDefault(reqNum, 0);

            mp.put(prefixSum[i], mp.getOrDefault(prefixSum[i], 0) + 1);
        }

        return count;
    }
}