class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> temp = new ArrayDeque<>();
        Deque<Integer> idx = new ArrayDeque<>();
        int[] ans = new int[temperatures.length];

        for(int i = 0 ; i < temperatures.length ; i++){
            while(!temp.isEmpty() && temperatures[i] > temp.peek()){
                int currIdx = idx.pop();
                ans[currIdx] = i - currIdx;
                temp.pop();
            }
            temp.push(temperatures[i]);
            idx.push(i);            
        }

        return ans;
    }
}
