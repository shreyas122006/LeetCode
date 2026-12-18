// class Solution {
//     public int uniqueMorseRepresentations(String[] words) {
//         HashMap<Character,String> store = new HashMap<>();
//         store.put('a',".-");
//         store.put('b',"-...");
//         store.put('c',"-.-.");
//         store.put('d',"-..");
//         store.put('e',".");
//         store.put('f',"..-.");
//         store.put('g',"--.");
//         store.put('h',"....");
//         store.put('i',"..");
//         store.put('j',".---");
//         store.put('k',"-.-");
//         store.put('l',".-..");
//         store.put('m',"--");
//         store.put('n',"-.");
//         store.put('o',"---");
//         store.put('p',".--.");
//         store.put('q',"--.-");
//         store.put('r',".-.");
//         store.put('s',"...");
//         store.put('t',"-");
//         store.put('u',"..-");
//         store.put('v',"...-");
//         store.put('w',".--");
//         store.put('x',"-..-");
//         store.put('y',"-.--");
//         store.put('z',"--..");
        
//         HashSet<String> hs = new HashSet<>();
//         StringBuilder sb = new StringBuilder();
//         for(String curr : words) {
//             for(char c : curr.toCharArray()) {
//                 sb.append(store.get(c));
//             }
//             hs.add(sb.toString());
//             sb.setLength(0);
//         }
//         return hs.size();
//     }
// }

class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] store = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        HashSet<String> hs = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for(String curr : words) {
            for(char c : curr.toCharArray()) {
                sb.append(store[c - 'a']);
            }
            hs.add(sb.toString());
            sb.setLength(0);
        }
        return hs.size();
    }
}