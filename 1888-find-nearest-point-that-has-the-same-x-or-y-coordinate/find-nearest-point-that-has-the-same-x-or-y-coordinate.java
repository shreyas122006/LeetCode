class Solution {
    public int nearestValidPoint(int x, int y, int[][] points) {
        int mnDist = 200001;
        int idx = -1;
        int i=0;
        for(int[] pt : points) {
            int st = pt[0];
            int end = pt[1];
            int currDist = 0;
            if(st == x || end == y) {
                currDist = Math.abs(x-st) + Math.abs(y-end);
                if(currDist < mnDist) {
                    idx = i;
                    mnDist = currDist;
                }
            }
            i++;
        }
        return idx == -1? -1 : idx;
    }
}