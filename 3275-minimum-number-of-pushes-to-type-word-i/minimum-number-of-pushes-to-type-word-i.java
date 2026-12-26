class Solution {
    public int minimumPushes(String word) {
        // if(word.length() <= 8) {
        //     return word.length();
        // }
        // if(word.length() <= 16) {
        //     return word.length() + (word.length() - 8);
        // }
        // if(word.length() <= 24) {
        //     return word.length() + word.length() - 8 + (word.length() - 16);
        // }
        // if(word.length() <= 26) {
        //     return word.length() + word.length() - 8 + word.length() - 16 + (word.length() - 24);
        // }
        // return -1;

        // int n = word.length();
        // if(n <= 8) {
        //     return n;
        // }
        // if(n <= 16) {
        //     return n + (n - 8);
        // }
        // if(n <= 24) {
        //     return n + n - 8 + (n - 16);
        // }
        // if(n <= 26) {
        //     return n + n - 8 + n - 16 + (n - 24);
        // }
        // return -1;

        // int n = word.length();
        // if(n <= 8) {
        //     return n;
        // }
        // else if(n <= 16) {
        //     return 2*n - 8;
        // }
        // else if(n <= 24) {
        //     return 3*n - 24;
        // }
        // else {
        //     return 4*n - 48;
        // }

        // return word.length();
        int quo = word.length()/8;
        int rem = word.length()%8;
        return 8 * quo * (quo + 1) / 2 + (quo + 1) * rem;
    }
}