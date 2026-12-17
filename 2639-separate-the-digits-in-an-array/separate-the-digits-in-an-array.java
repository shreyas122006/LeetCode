// class Solution {
//     public int[] separateDigits(int[] nums) {
//         ArrayList<Integer> store = new ArrayList<>();
//         for(int i=0; i<nums.length; i++) {
//             StringBuilder temp = new StringBuilder();
//             temp.append(nums[i]);
//             temp.reverse();
//             String temp1 = temp.toString();
//             int tempo = Integer.parseInt(temp1);
//             while(tempo>0) {
//                 int curr = tempo%10;
//                 store.add(curr);
//                 nums[i] /= 10;
//             }
//             temp.setLength(0);
//         }
//         int arr[] = store.stream().mapToInt(Integer::intValue).toArray();
//         return arr;
//     }
// }

class Solution {
    public int[] separateDigits(int[] nums) {
        StringBuilder sb = new StringBuilder();
        int i=0;
        for(i=0; i<nums.length; i++) {
            sb.append(nums[i]);
        }
        int n = sb.length();
        int store[] = new int[n];
        for(i=0; i<n; i++) {
            store[i] = sb.charAt(i) - '0';
        }
        return store;
    }
}