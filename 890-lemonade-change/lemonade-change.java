class Solution {
    public boolean lemonadeChange(int[] bills) {
        int received5 = 0;
        int received10 = 0;
        for(int i=0; i<bills.length; i++) {
            if(bills[i] == 5) {
                received5++;
            } else if(bills[i] == 10 && received5 > 0) {
                received10++;
                received5--;
            } else if(bills[i] == 20 && ((received5 > 2) || (received5 > 0 && received10 > 0))){
                if(received5 > 0 && received10 > 0) {
                    received5-=1;
                    received10-=1;
                } else if(received5 > 2) {
                    received5-=3;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}