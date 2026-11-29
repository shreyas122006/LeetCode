class Solution {
    public boolean isFascinating(int n) {
        if(n > 499) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n);
        sb.append(2*n);
        sb.append(3*n);
        boolean valid[] = new boolean[10];
        for(int i=0; i<sb.length(); i++) {
            valid[sb.charAt(i) - '0'] = true;
        }
        for(int i=1; i<10; i++) {
            if(!valid[i]) {
                return false;
            }
        }
        return true;
    }
}