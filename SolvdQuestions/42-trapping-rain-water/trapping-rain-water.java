class Solution {
    public int trap(int[] height) {
        
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        int result = 0;

        // fill leftMax
        leftMax[0] = height[0];
        for (int i=1; i<n; i++) {
            leftMax[i] = Math.max(leftMax[i-1], height[i]);
        }

        // fill rightMax
        rightMax[n-1] = height[n-1];
        for (int i=n-2; i>=0; i--) {
            rightMax[i] = Math.max(rightMax[i+1], height[i]);
        }

        // Calculate the result
        for (int i=1; i<n-1; i++) {
            if (height[i] < Math.min(leftMax[i-1], rightMax[i+1]))
                result += (Math.min(leftMax[i-1], rightMax[i+1]) - height[i]);
        }

        return result;
    }
}