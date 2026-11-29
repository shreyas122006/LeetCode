// class Solution {
//     int[] parent;
//     int[] rank;
//     public int find(int x) {
//         if(parent[x] != x) {
//             parent[x] = find(parent[x]);
//         }
//         return parent[x];
//     }
//     public void union(int x, int y) {
//         int px = find(x);
//         int py = find(y);
//         if(px == py) return;
//         if(rank[px] < rank[py]) {
//             parent[px] = py;
//         } else if(rank[px] > rank[py]) {
//             parent[py] = px;
//         } else {
//             parent[py] = px;
//             rank[px]++;
//         }
//     }
//     public boolean check(int u, int v, int[][] restrictions) {
//         int pu = find(u);
//         int pv = find(v);
//         for(int[] r : restrictions) {
//             int px = find(r[0]);
//             int py = find(r[1]);
//             if((pu == px && pv == py) ||
//                (pu == py && pv == px)) {
//                 return false;
//             }
//         }
//         return true;
//     }
//     public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
//         parent = new int[n];
//         rank = new int[n];
//         for(int i = 0; i < n; i++) {
//             parent[i] = i;
//         }
//         boolean[] result = new boolean[requests.length];
//         for(int i = 0; i < requests.length; i++) {
//             int u = requests[i][0];
//             int v = requests[i][1];
//             if(check(u, v, restrictions)) {
//                 union(u, v);
//                 result[i] = true;
//             }
//         }
//         return result;
//     }
// }

class Solution {
    int[] parent;
    public int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for(int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);
            boolean valid = true;
            for(int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);
                if((u == x && v == y) || (u == y && v == x)) {
                    valid = false;
                    break;
                }
            }
            if(valid) {
                parent[u] = v;
                result[i] = true;
            }
        }
        return result;
    }
}