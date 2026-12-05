class Solution {
    public boolean validMountainArray(int[] arr) {
        if(arr.length<3) {
            return false;
        }
        int max = Integer.MIN_VALUE;
        int idx = 0;
        for(int i=0; i<arr.length; i++) {
            if(arr[i]>max) {
                max = arr[i];
                idx = i;
            }
        }
        if(idx == arr.length-1 || idx == 0) {
            return false;
        }
        for(int i=0; i<idx; i++) {
            if(arr[i] >= arr[i+1]) {
                return false;
            }
        }
        for(int i=idx; i<arr.length-1; i++) {
            if(arr[i] <= arr[i+1]) {
                return false;
            }
        }
        return true;
    }
}