class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> count = new HashMap<>();

        for(int card : hand) {
            count.put(card, count.getOrDefault(card, 0) + 1);
        }

        for(int curr : hand){
            if(!count.containsKey(curr)) continue;

            int start = curr;
            while(count.containsKey(start - 1)){
                start--;
            }

            for(int i = 0; i < groupSize; i++) {
                if(!count.containsKey(start)){
                    return false;
                }

                int leftCount = count.get(start) - 1;
                if(leftCount == 0) count.remove(start);
                else count.put(start, leftCount);
                start++;
            }
        }

        return count.isEmpty();
    }
}
