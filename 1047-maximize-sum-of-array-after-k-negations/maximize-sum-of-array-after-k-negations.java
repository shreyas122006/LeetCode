// class Solution {
//     public int largestSumAfterKNegations(int[] nums, int k) {
//         PriorityQueue<Integer> pq  = new PriorityQueue<>();
//         for(int num : nums) {
//             pq.offer(num);
//         }
//         while(k>0) {
//             int curr = pq.poll();
//             pq.offer(-curr);
//             k--;
//         }
//         int sum = 0;
//         while(!pq.isEmpty()) {
//             sum += pq.poll();
//         }
//         return sum;
//     }
// }


class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        while(k>0) {
            Arrays.sort(nums);
            nums[0] = -nums[0];
            k--;
        }
        int sum = 0;
        for(int num : nums) {
            sum += num;
        }
        return sum;
    }
}