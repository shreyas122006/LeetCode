class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for(char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        Arrays.sort(freq);
        int count = 0;
        for(int f : freq) {
            if(f>0) {
                count++;
            }
        }
        int req = 0;
        if(count > k) {
                for(int f : freq) {
                    if(count == k) {
                        break;
                    }
                    if(f > 0) {
                        req += f;
                        count--;
                    }
                }
                return req;
            } else {
                return 0;
            }
    }
}