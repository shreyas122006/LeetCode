class Solution {
    public int minimumDistance(int[] nums) {
        if(nums.length < 3) {
            return -1;
        }
        int min = 1000;
        for(int i=0; i<nums.length; i++) {
            for(int j=i+1; j<nums.length; j++) {
                for(int k=j+1; k<nums.length; k++) {
                    if(nums[i] == nums[j] && nums[j] == nums[k]) {
                        min = Math.min(min, Math.abs(i-j) + Math.abs(j-k) + Math.abs(k-i));
                    }
                }
            }
        }
        return min == 1000 ? -1 : min;
    }
}