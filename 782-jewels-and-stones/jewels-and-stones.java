// class Solution {
//     public int numJewelsInStones(String jewels, String stones) {
//         HashSet<Character> set = new HashSet<>();
//         int count = 0;
//         for(int i=0; i<jewels.length(); i++) {
//             char currJewel = jewels.charAt(i);
//             set.add(currJewel);
//         }
//         for(int j=0; j<stones.length(); j++) {
//             char currStone = stones.charAt(j);
//             if(set.contains(currStone)) {
//                 count++;
//             }
//         }
//         return count;
//     }
// }
class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for (char j : jewels.toCharArray()) {
            for (char s : stones.toCharArray()) {
                if (j == s) {
                    count++;
                }
            }
        }
        return count;
    }
}