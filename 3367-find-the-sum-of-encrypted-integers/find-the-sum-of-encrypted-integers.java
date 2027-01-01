class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int total = 0;
        for(int i=0; i<nums.length; i++) {
            int curr = nums[i];
            int n = String.valueOf(curr).length();
            int max = Integer.MIN_VALUE;
            while(curr > 0) {
                max = Math.max(max, curr % 10);
                curr /= 10;
            }
            for(int x=0; x<n; x++) {
                total += max*Math.pow(10,x);
            }
        }
        return total;
    }
}