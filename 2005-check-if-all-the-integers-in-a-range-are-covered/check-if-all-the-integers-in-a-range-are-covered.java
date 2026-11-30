// class Solution {
//     public boolean isCovered(int[][] ranges, int left, int right) {
//         boolean[] vis = new boolean[51];
//         for(int i=0; i<ranges.length; i++) {
//             int start = ranges[i][0];
//             int end = ranges[i][1];
//             for(int j=start; j<=end; j++) {
//                 vis[j] = true;
//             }
//         }
//         for(int i=left; i<=right; i++) {
//             if(!vis[i]) {
//                 return false;
//             }
//         }
//         return true;
//     }
// }

class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        for(int i=left; i<=right; i++) {
            boolean covered = false;
            for(int r[] : ranges) {
                if(i >= r[0] && i <= r[1]) {
                    covered = true;
                    break;
                }
            }
            if(!covered) {
                return false;
            }
        }
        return true;
    }
}