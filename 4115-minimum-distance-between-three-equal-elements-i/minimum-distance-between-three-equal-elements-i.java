// class Solution {
//     public int minimumDistance(int[] nums) {
//         if(nums.length < 3) {
//             return -1;
//         }
//         int min = 1000;
//         for(int i=0; i<nums.length; i++) {
//             for(int j=i+1; j<nums.length; j++) {
//                 for(int k=j+1; k<nums.length; k++) {
//                     if(nums[i] == nums[j] && nums[j] == nums[k]) {
//                         min = Math.min(min, Math.abs(i-j) + Math.abs(j-k) + Math.abs(k-i));
//                     }
//                 }
//             }
//         }
//         return min == 1000 ? -1 : min;
//     }
// }

class Solution {
    public int minimumDistance(int[] nums) {
        int n = nums.length;
        int min = 1000;
        int i = 0;
        int j = 0;
        int k = 0;
        for(i=0; i<n; i++) {
            for(j=i+1; j<n; j++) {
                for(k=j+1; k<n; k++) {
                    if(nums[i] == nums[j] && nums[j] == nums[k]) {
                        min = Math.min(min, Math.abs(i-j) + Math.abs(j-k) + Math.abs(k-i));
                    }
                }
            }
        }
        return min == 1000 ? -1 : min;
    }
}