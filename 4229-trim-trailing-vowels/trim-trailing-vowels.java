// class Solution {
//     public String trimTrailingVowels(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         for(int i=sb.length()-1; i>=0; i--) {
//             if(sb.charAt(i) == 'a' || sb.charAt(i) == 'e' || sb.charAt(i) == 'i' || sb.charAt(i) == 'o' || sb.charAt(i) == 'u') {
//                 sb.deleteCharAt(i);
//             } else {
//                 break;
//             }
//         }
//         return sb.toString();
//     }
// }

class Solution {
    public String trimTrailingVowels(String s) {
        for(int i=s.length()-1; i>=0; i--) {
            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
                continue;
            } else {
                return s.substring(0,i+1);
            }
        }
        return "";
    }
}