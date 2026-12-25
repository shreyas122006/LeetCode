class Solution {
    public int getLucky(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++) {
            int curr = (s.charAt(i) - 'a') + 1;
            sb.append(curr);
        }
        int sum = 0;
        while(k>0) {
            sum = 0;
            for(int i=0; i<sb.length(); i++) {
                sum += (sb.charAt(i) - '0');
            }
            sb.setLength(0);
            sb.append(sum);
            k--;
        }
        return sum;
    }
}