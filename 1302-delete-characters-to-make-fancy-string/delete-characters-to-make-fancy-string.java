// class Solution {
//     public String makeFancyString(String s) {
//         StringBuilder sb = new StringBuilder();
//         for(int i = 0; i < s.length(); i++) {
//             int n = sb.length();
//             if(n >= 2 && sb.charAt(n-1) == s.charAt(i) && sb.charAt(n-2) == s.charAt(i)) {
//                 continue;
//             }
//             sb.append(s.charAt(i));
//         }
//         return sb.toString();
//     }
// }
class Solution {
    public String makeFancyString(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        char prev = ' ';
        for(char c : s.toCharArray()) {
            if(c == prev) {
                count++;
            } else {
                count = 1;
                prev = c;
            }
            if(count <= 2) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}