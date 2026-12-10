// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         HashMap<Integer, Integer> map = new HashMap<>();
//         for(int i = 0; i < nums.length; i++) {
//             map.put(nums[i], i);
//         }
//         for(int i = 0; i < operations.length; i++) {
//             int oldVal = operations[i][0];
//             int newVal = operations[i][1];
//             int idx = map.get(oldVal);
//             map.remove(oldVal);
//             map.put(newVal, idx);
//             nums[idx] = newVal;
//         }
//         return nums;
//     }
// }


// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         for(int i = 0; i < operations.length; i++) {
//             int oldVal = operations[i][0];
//             int newVal = operations[i][1];
//             for(int j = 0; j < nums.length; j++) {
//                 if(nums[j] == oldVal) {
//                     nums[j] = newVal;
//                     break;
//                 }
//             }
//         }
//         return nums;
//     }
// }


class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for(int[] op : operations) {
            int idx = map.get(op[0]);
            nums[idx] = op[1];
            map.remove(op[0]);
            map.put(op[1], idx);
        }
        return nums;
    }
}

