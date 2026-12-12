// import java.util.*;
// class Solution {
//     public int[] sortByBits(int[] arr) {
//         PriorityQueue<Info> pq = new PriorityQueue<>();
//         for (int i = 0; i < arr.length; i++) {
//             pq.add(new Info(arr[i]));
//         }
//         int store[] = new int[arr.length];

//         for (int i = 0; i < store.length; i++) {
//             store[i] = pq.poll().num;
//         }
//         return store;
//     }
// }
// class Info implements Comparable<Info> {
//     int num;
//     int bitCount;
//     Info(int n) {
//         this.num = n;
//         this.bitCount = Integer.bitCount(n);
//     }
//     @Override
//     public int compareTo(Info I2) {
//         if (this.bitCount != I2.bitCount) {
//             return this.bitCount - I2.bitCount;
//         }

//         return this.num - I2.num;
//     }
// }


class Solution {
    public int[] sortByBits(int[] arr) {
        Integer[] nums = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            nums[i] = arr[i];
        }
        Arrays.sort(nums, (a, b) -> {
            int x = Integer.bitCount(a);
            int y = Integer.bitCount(b);
            if (x != y) return x - y;
            return a - b;
        });
        for (int i = 0; i < arr.length; i++) {
            arr[i] = nums[i];
        }
        return arr;
    }
}
