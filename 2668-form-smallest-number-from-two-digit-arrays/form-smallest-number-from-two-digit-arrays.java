class Solution {
    public int minNumber(int[] nums1, int[] nums2) {
        int freq[] = new int[10];
        for(int i=0; i<nums1.length; i++) {
            freq[nums1[i]]++;
        }
        for(int i=0; i<nums2.length; i++) {
            freq[nums2[i]]++;
        }
        for(int i=0; i<freq.length; i++) {
            if(freq[i] == 2) {
                return i;
            }
        }
        int min1 = 10;
        int min2 = 10;
        for(int num : nums1) {
            if(min1 > num) {
                min1 = num;
            }
        }
        for(int num : nums2) {
            if(min2 > num) {
                min2 = num;
            }
        }
        if(min1 > min2) {
            int temp1 = min2*10 + min1;
            return temp1;
        } else {
            int temp2 = min1*10 + min2;
            return temp2;
        }
    }
}