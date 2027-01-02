// class Solution {
//     public int secondHighest(String s) {
//         int max = -1;
//         int second = -1;
//         for(int i = 0; i < s.length(); i++) {
//             char ch = s.charAt(i);
//             if(Character.isDigit(ch)) {
//                 int curr = ch - '0';
//                 if(curr > max) {
//                     second = max;
//                     max = curr;
//                 }
//                 else if(curr < max && curr > second) {
//                     second = curr;
//                 }
//             }
//         }
//         return second;
//     }
// }
class Solution {
    public int secondHighest(String s) {
        boolean[] seen = new boolean[10];

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                seen[ch - '0'] = true;
            }
        }

        int count = 0;

        for(int i = 9; i >= 0; i--) {
            if(seen[i]) {
                count++;
                if(count == 2) {
                    return i;
                }
            }
        }

        return -1;
    }
}