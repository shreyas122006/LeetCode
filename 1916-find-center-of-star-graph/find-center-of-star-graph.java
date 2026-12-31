// class Solution {
//     public int findCenter(int[][] edges) {
//         // int num1 = edges[0][0];
//         // int num2 = edges[0][1];
//         // int num3 = edges[1][0];
//         // int num4 = edges[1][1];
//         if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
//             return edges[0][0];
//         }
//         if(edges[0][1] == edges[1][0] || edges[0][1] == edges[1][1]) {
//             return edges[0][1];
//         }
//         return -1;
//     }
// }

// class Solution {
//     public int findCenter(int[][] edges) {
//         HashSet<Integer> set = new HashSet<>();
//         set.add(edges[0][0]);
//         set.add(edges[0][1]);
//         if(set.contains(edges[1][0])) {
//             return edges[1][0];
//         }
//         return edges[1][1];
//     }
// }

// class Solution {
//     public int findCenter(int[][] edges) {
//         for(int i = 0; i < 2; i++) {
//             for(int j = 0; j < 2; j++) {
//                 if(edges[0][i] == edges[1][j]) {
//                     return edges[0][i];
//                 }
//             }
//         }
//         return -1;
//     }
// }

class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] degree = new int[n + 1];
        for(int[] edge : edges) {
            degree[edge[0]]++;
            degree[edge[1]]++;
        }
        for(int i = 1; i <= n; i++) {
            if(degree[i] == n - 1) {
                return i;
            }
        }
        return -1;
    }
}