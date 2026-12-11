class Solution {
    public String maximumTime(String time) {

        StringBuilder sb = new StringBuilder();
        if(time.charAt(0) == '?' && (time.charAt(1) == '3' || time.charAt(1) == '2' || time.charAt(1) == '1' || time.charAt(1) == '0' ||time.charAt(1) == '?')) {
            sb.append(2);
        } else if (time.charAt(0) == '?') {
            sb.append(1);
        } else {
            sb.append(time.charAt(0));
        }

        if(time.charAt(1) == '?' && (sb.charAt(0) == '0' || sb.charAt(0) == '1')) {
            sb.append(9);
        } else if(time.charAt(1) == '?')  {
            sb.append(3);
        } else {
             sb.append(time.charAt(1));
        }

        sb.append(':');

        if(time.charAt(3) == '?') {
            sb.append(5);
        } else {
            sb.append(time.charAt(3));
        }

        if(time.charAt(4) == '?') {
            sb.append(9);
        } else {
            sb.append(time.charAt(4));
        }

        return sb.toString();
    }
}