// class Solution {
//     public int sumOfEncryptedInt(int[] nums) {
//         int total = 0;
//         for(int i=0; i<nums.length; i++) {
//             int curr = nums[i];
//             int n = String.valueOf(curr).length();
//             int max = 0;
//             while(curr > 0) {
//                 if(max < curr % 10) {
//                     max = curr % 10;
//                 }
//                 // max = Math.max(max, curr % 10);
//                 curr /= 10;
//             }
//             for(int x=0; x<n; x++) {
//                 total += max*Math.pow(10,x);
//             }
//         }
//         return total;
//     }
// }


class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int total = 0;
        for (int num : nums) {
            int max = 0;
            int count = 0;
            while (num > 0) {
                max = Math.max(max, num % 10);
                count++;
                num /= 10;
            }
            int encrypted = 0;
            while (count-- > 0) {
                encrypted = encrypted * 10 + max;
            }
            total += encrypted;
        }
        return total;
    }
}
