// class Solution {
//     public int minimumSum(int[] nums) {
//         int sum = 151;
//         for(int i=0; i<nums.length; i++) {
//             for(int j=i+1; j<nums.length; j++) {
//                 for(int k=j+1; k<nums.length; k++) {
//                     if(nums[i] < nums[j] && nums[k] < nums[j] && sum > nums[i] + nums[j] + nums[k]) {
//                         sum = nums[i] + nums[j] + nums[k];
//                     }
//                 }
//             }
//         }
//         return sum == 151 ? -1 : sum;
//     }
// }

class Solution {
    public int minimumSum(int[] nums) {
        int sum = 151;
        int i=0;
        int j=0; 
        int k=0;
        int n = nums.length;
        for(i=0; i<n; i++) {
            for(j=i+1; j<n; j++) {
                for(k=j+1; k<n; k++) {
                    if(nums[i] < nums[j] && nums[k] < nums[j] && sum > nums[i] + nums[j] + nums[k]) {
                        sum = nums[i] + nums[j] + nums[k];
                    }
                }
            }
        }
        return sum == 151 ? -1 : sum;
    }
}