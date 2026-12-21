class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles.length > h) {
            return -1;
        }

        int min = 1, max = 1;
        for(int pile : piles) {
            max = Math.max(max, pile);
        }
        int k = max;

        while(min <= max) {
            int mid = min + (max - min) / 2;
            long curr = 0;

            for(int pile : piles) {
                curr += (pile + mid - 1) / mid;
            }

            if(curr <= h) {
                k = Math.min(k, mid);
                max = mid - 1;
            }else {
                min = mid + 1;
            }
        }
        return k;
    }
}
