class Solution {
    public int maxArea(int[] height) {
        int maxWater = 0;
        int left=0;
        int right=height.length-1;
        while(left < right) {
            int Height = Math.min(height[left],height[right]);
            int width = right - left;
            int currWater = Height*width;
            maxWater = Math.max(maxWater, currWater);
            if(height[left]<height[right]) {
                left++;
            }
            else if(height[left]>=height[right]) {
                right--;
            }
        }
        return maxWater;
    }
}