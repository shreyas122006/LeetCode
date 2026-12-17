class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        int Hs = (startTime.charAt(0) - '0') * 10 + (startTime.charAt(1) - '0');
        int Ms = (startTime.charAt(3) - '0') * 10 + (startTime.charAt(4) - '0');
        int Ss = (startTime.charAt(6) - '0') * 10 + (startTime.charAt(7) - '0');
        int He = (endTime.charAt(0) - '0') * 10 + (endTime.charAt(1) - '0');
        int Me = (endTime.charAt(3) - '0') * 10 + (endTime.charAt(4) - '0');
        int Se = (endTime.charAt(6) - '0') * 10 + (endTime.charAt(7) - '0');
        
        int total = Math.abs((Hs * 3600 + Ms * 60 + Ss) - (He * 3600 + Me * 60 + Se));
        return total;
    }
}