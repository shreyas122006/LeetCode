// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         StringBuilder sb = new StringBuilder();
//         for(String curr : words) {
//             if(s.equals(sb.toString())) {
//                 return true;
//             }
//             sb.append(curr);
//             if(s.indexOf(sb.toString()) == -1) {
//                 return false;
//             }
//         }
//         return sb.length() == s.length();
//     }
// }
// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         StringBuilder sb = new StringBuilder();

//         for(String word : words) {
//             sb.append(word);

//             if(sb.length() > s.length()) {
//                 return false;
//             }

//             if(sb.toString().equals(s)) {
//                 return true;
//             }
//         }

//         return false;
//     }
// }
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for(String curr : words) {
            for(int i = 0; i < curr.length(); i++) {
                if(index >= s.length() || s.charAt(index) != curr.charAt(i)) {
                    return false;
                }
                index++;
            }
            if(index == s.length()) {
                return true;
            }
        }
        return false;
    }
}