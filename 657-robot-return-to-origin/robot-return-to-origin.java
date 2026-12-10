class Solution {
    public boolean judgeCircle(String moves) {
        int countRight = 0;
        int countUp = 0;
        for(int i=0; i<moves.length(); i++) {
            char curr = moves.charAt(i);
            if(curr == 'U') {
                countUp++;
            } else if(curr == 'D') {
                countUp--;
            } else if(curr == 'R') {
                countRight++;
            } else {
                countRight--;
            }
        }
        return (countUp == 0) && (countRight == 0) ? true : false;
    }
}