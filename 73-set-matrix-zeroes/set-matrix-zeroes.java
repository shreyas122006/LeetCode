class Solution {
    public void setZeroes(int[][] gridA) {
        int rowsA = gridA.length;
        int colsA = gridA[0].length;
        boolean flagRowA = false;
        boolean flagColA = false;
        for (int cA = 0; cA < colsA; cA++) {
            if (gridA[0][cA] == 0) {
                flagRowA = true;
                break;
            }
        }
        for (int rA = 0; rA < rowsA; rA++) {
            if (gridA[rA][0] == 0) {
                flagColA = true;
                break;
            }
        }
        for (int rA = 1; rA < rowsA; rA++) {
            for (int cA = 1; cA < colsA; cA++) {
                if (gridA[rA][cA] == 0) {
                    gridA[rA][0] = 0;
                    gridA[0][cA] = 0;
                }
            }
        }
        for (int rA = 1; rA < rowsA; rA++) {
            for (int cA = 1; cA < colsA; cA++) {
                if (gridA[rA][0] == 0 || gridA[0][cA] == 0) {
                    gridA[rA][cA] = 0;
                }
            }
        }
        if (flagRowA) {
            for (int cA = 0; cA < colsA; cA++) {
                gridA[0][cA] = 0;
            }
        }
        if (flagColA) {
            for (int rA = 0; rA < rowsA; rA++) {
                gridA[rA][0] = 0;
            }
        }
    }
}