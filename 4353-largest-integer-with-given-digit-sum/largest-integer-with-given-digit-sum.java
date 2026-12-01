class Solution {
    public int largestInteger(int n, int s) {
        int maxLimit = (int)Math.pow(10,n) - 1;
        for(int i=maxLimit; i>=0; i--) {
            int curr = i;
            int sum = 0;
            while(curr > 0) {
                sum += curr % 10;
                curr /= 10;
            }
            if(sum == s) {
                return i;
            }
        }
        return -1;
    }
}