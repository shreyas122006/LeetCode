class Solution {
    public int[] sortEvenOdd(int[] nums) {
        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> pq2 = new PriorityQueue<>();
        for(int i=0; i<nums.length; i++) {
            if(i%2 == 0) {
                pq2.add(nums[i]);
            } else {
                pq1.add(nums[i]);
            }
        }
        int store[] = new int[nums.length];
        for(int i=0; i<nums.length; i++) {
            if(i%2 == 0) {
                store[i] = pq2.poll();
            } else {
                store[i] = pq1.poll();
            }
        }
        return store;
    }
}