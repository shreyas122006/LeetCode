// class Solution {
//     public int getLucky(String s, int k) {
//         StringBuilder sb = new StringBuilder();
//         for(int i=0; i<s.length(); i++) {
//             int curr = (s.charAt(i) - 'a') + 1;
//             sb.append(curr);
//         }
//         int sum = 0;
//         while(k>0) {
//             sum = 0;
//             for(int i=0; i<sb.length(); i++) {
//                 sum += (sb.charAt(i) - '0');
//             }
//             sb.setLength(0);
//             sb.append(sum);
//             k--;
//         }
//         return sum;
//     }
// }
class Solution {
    public int getLucky(String s, int k) {
        int sum = 0;
        for(int i=0; i<s.length(); i++) {
            int curr = (s.charAt(i) - 'a') + 1;
            while(curr > 0) {
                sum += curr % 10;
                curr /= 10;
            }
        }
        int total = 0;
        while(k>1) {
            while(sum > 0) {
                total += sum % 10;
                sum /= 10;
            } 
            sum = total;
            total = 0;
            k--;
        }
        return sum;
    }
}