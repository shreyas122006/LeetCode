class Solution {
    public boolean hasAlternatingBits(int n) {
        String test = Integer.toBinaryString(n);
        for(int i=1; i<test.length(); i++) {
            if(test.charAt(i-1) == test.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}