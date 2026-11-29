// class Solution {
//     public boolean isFascinating(int n) {
//         if(n > 499) {
//             return false;
//         }
//         StringBuilder sb = new StringBuilder();
//         sb.append(n);
//         sb.append(2*n);
//         sb.append(3*n);
//         boolean valid[] = new boolean[10];
//         for(int i=0; i<sb.length(); i++) {
//             valid[sb.charAt(i) - '0'] = true;
//         }
//         for(int i=1; i<10; i++) {
//             if(!valid[i]) {
//                 return false;
//             }
//         }
//         return true;
//     }
// }

class Solution {
    public boolean isFascinating(int n) {
        if(n > 499) {
            return false;
        }
        boolean valid[] = new boolean[10];
        int first = n;
        int second = 2*n;
        int third = 3*n;
        while(first > 0) {
            valid[first % 10] = true;
            first /= 10;
        }
        while(second > 0) {
            valid[second % 10] = true;
            second /= 10;
        }
        while(third > 0) {
            valid[third % 10] = true;
            third /= 10;
        }
        for(int i=1; i<10; i++) {
            if(!valid[i]) {
                return false;
            }
        }
        return true;
    }
}