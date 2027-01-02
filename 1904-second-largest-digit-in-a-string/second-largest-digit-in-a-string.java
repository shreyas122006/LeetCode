class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                int curr = ch - '0';
                if(curr > max) {
                    second = max;
                    max = curr;
                }
                else if(curr < max && curr > second) {
                    second = curr;
                }
            }
        }
        return second;
    }
}