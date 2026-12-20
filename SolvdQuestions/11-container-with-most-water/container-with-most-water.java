class Solution {
    public int maxArea(int[] height) {
        
        int maxArea = 0;

        int left = 0;
        int right = height.length - 1;

        while (left < right) {

            int w = right - left;
            int h=0;
            if (height[left] < height[right]) {
                h = height[left];
                left++;
            } else {
                h = height[right];
                right--;
            }

            maxArea = Math.max(maxArea, w * h);
        }

        return maxArea;
    }
}