// class Solution {
//     public int dominantIndex(int[] nums) {
//         int idx = 0;
//         int max = Integer.MIN_VALUE;
//         for(int i=0; i<nums.length; i++) {
//             if(max < nums[i]) {
//                 max = nums[i];
//                 idx = i;
//             }
//         }
//         for(int i=0; i<nums.length; i++) {
//             if(i != idx && nums[i]*2 > max) {
//                 return -1;
//             }
//         }
//         return idx;
//     }
// }

class Solution {
    public int dominantIndex(int[] nums) {
        int idx = 0;
        int max = -1;
        int n = nums.length;
        int i = 0;
        for(i=0; i<n; i++) {
            if(max < nums[i]) {
                max = nums[i];
                idx = i;
            }
        }
        for(i=0; i<n; i++) {
            if(i != idx && nums[i]*2 > max) {
                return -1;
            }
        }
        return idx;
    }
}