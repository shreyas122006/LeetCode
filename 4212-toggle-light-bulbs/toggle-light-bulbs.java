// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         ArrayList<Integer> store = new ArrayList<>();
//         boolean[] valid = new boolean[101];
//         for(int bulb : bulbs) {
//             if(valid[bulb]) {
//                 valid[bulb] = false;
//             } else {
//                 valid[bulb] = true;
//             }
//         }
//         for(int i=1; i<101; i++) {
//             if(valid[i]) {
//                 store.add(i);
//             }
//         }
//         return store;
//     }
// }

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> store = new ArrayList<>();
        int freq[] = new int[101];
        for(int bulb : bulbs) {
            freq[bulb]++;
        }
        for(int i=1; i<101; i++) {
            if(freq[i] % 2 == 1) {
                store.add(i);
            }
        }
        return store;
    }
}