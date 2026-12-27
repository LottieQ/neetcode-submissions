class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        int max = 0;
        int maxCount = 0;

        for(char task: tasks){
            count[task - 'A']++;
            max = Math.max(max, count[task - 'A']);
        }

        for(int num : count) {
            if(num == max) maxCount++;
        }

        return Math.max(((max - 1) * (n + 1) + maxCount), tasks.length);
    }
}
