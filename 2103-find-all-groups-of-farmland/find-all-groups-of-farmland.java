// class Solution {
//     public int[][] findFarmland(int[][] land) {
//         List<int[]> list = new ArrayList<>();
//         int m = land.length;
//         int n = land[0].length;
//         for (int i = 0; i < m; i++) {
//             for (int j = 0; j < n; j++) {
//                 if (land[i][j] == 1) {
//                     int r = i;
//                     int c = j;
//                     while (r + 1 < m && land[r + 1][j] == 1) {
//                         r++;
//                     }
//                     while (c + 1 < n && land[i][c + 1] == 1) {
//                         c++;
//                     }
//                     list.add(new int[]{i, j, r, c});
//                     for (int x = i; x <= r; x++) {
//                         for (int y = j; y <= c; y++) {
//                             land[x][y] = 0;
//                         }
//                     }
//                 }
//             }
//         }
//         return list.toArray(new int[list.size()][]);
//     }
// }


class Solution {
    int maxRow, maxCol;
    int m, n;
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    maxRow = i;
                    maxCol = j;
                    dfs(land, i, j);
                    list.add(new int[]{i, j, maxRow, maxCol});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
    void dfs(int[][] land, int i, int j) {
        if (i < 0 || j < 0 || i >= m || j >= n || land[i][j] == 0)
            return;
        land[i][j] = 0;
        maxRow = Math.max(maxRow, i);
        maxCol = Math.max(maxCol, j);
        dfs(land, i + 1, j);
        dfs(land, i - 1, j);
        dfs(land, i, j + 1);
        dfs(land, i, j - 1);
    }
}

