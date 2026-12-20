// class Solution {
//     public int repeatedNTimes(int[] nums) {
//         int n = nums.length/2;
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int num : nums) {
//             map.put(num,map.getOrDefault(num,0) + 1);
//         }
//         for(int key : map.keySet()) {
//             if(map.get(key) == n) {
//                 return key;
//             }
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int repeatedNTimes(int[] nums) {
//         int n = nums.length/2;
//         Arrays.sort(nums);
//         for(int i=1; i<nums.length; i++) {
//             if((nums[i] ^ nums[i-1]) == 0) {
//                 return nums[i];
//             }
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int repeatedNTimes(int[] nums) {
//         HashSet<Integer> store = new HashSet<>();
//         for(int num : nums) {
//             if(store.contains(num)) {
//                 return num;
//             }
//             store.add(num);
//         }
//         return -1;
//     }
// }

class Solution {
    public int repeatedNTimes(int[] nums) {
        int freq[] = new int[10001];
        for(int num : nums) {
            if(freq[num] > 0) {
                return num;
            }
            freq[num]++;
        }
        return -1;
    }
}