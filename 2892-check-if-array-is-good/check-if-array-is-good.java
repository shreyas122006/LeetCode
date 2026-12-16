class Solution {
    public boolean isGood(int[] nums) {
        int max = -1;
        int n = nums.length;
        int i=0;
        for(i=0; i<n; i++) {
            if(max < nums[i]) {
                max = nums[i];
            }
        }
        if(max + 1 != n) {
            return false;
        }
        int freq[] = new int[201];
        for(i=0; i<n; i++) {
            freq[nums[i]]++;
        }
        if(freq[max] != 2) {
            return false;
        }
        for(i=1; i<max; i++) {
            if(freq[i] != 1) {
                return false;
            }
        }
        return true;
    }
}