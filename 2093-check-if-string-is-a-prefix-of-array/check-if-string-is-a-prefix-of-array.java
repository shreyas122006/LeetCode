class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String curr : words) {
            if(s.equals(sb.toString())) {
                return true;
            }
            sb.append(curr);
            if(s.indexOf(sb.toString()) == -1) {
                return false;
            }
        }
        return sb.length() == s.length();
    }
}