class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int total = 0;
        for(int a : apple) {
            total += a;
        }
        Arrays.sort(capacity);
        for (int i = 0; i < capacity.length / 2; i++) {
            int temp = capacity[i];
            capacity[i] = capacity[capacity.length - 1 - i];
            capacity[capacity.length - 1 - i] = temp;
        }
        int count = 0;
        for(int c : capacity) {
            if(total <= 0) {
                return count;
            }
            total -= c;
            count++;
        }
        return count;
    }
}