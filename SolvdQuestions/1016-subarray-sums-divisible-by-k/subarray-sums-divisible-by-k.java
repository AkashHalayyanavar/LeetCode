class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        
        int n = nums.length;
        int[] prefixSum = new int[n];

        prefixSum[0] = nums[0];
        for (int i=1; i<n; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }

        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);

        int count = 0;

        for (int i=0; i<n; i++) {

            // Use floorMod to get a positive reminder
            // Math.floorMod(-2, 6); // Returns 4
            // or go with modulo twice: (prefixSum[i]%k + k) % k
            // int rem = Math.floorMod(prefixSum[i], k);

            int rem =(prefixSum[i]%k + k) % k;

            count += mp.getOrDefault(rem, 0);
            mp.put(rem, mp.getOrDefault(rem, 0) + 1);
        }

        return count;
    }
}