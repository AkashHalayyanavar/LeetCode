class Solution {
    public int jump(int[] nums) {

        int jumps = 0;
        int currJumpMax = 0;
        int maxReach = 0;

        for (int i=0; i<nums.length; i++) {

            if (currJumpMax >= nums.length-1)
                return jumps;

            maxReach = Math.max(maxReach, i+nums[i]);

            if (i == currJumpMax) {
                currJumpMax = maxReach;
                jumps++;
            }
        }
        
        return jumps;
    }
}