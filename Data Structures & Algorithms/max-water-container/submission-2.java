class Solution {
    public int maxArea(int[] heights){
        int l = 0;
        int r = heights.length - 1;
        int max = 0;

        while(l < r){
            int currArea = Math.min(heights[l], heights[r]) * (r - l);
            max = Math.max(currArea, max);

            if(heights[l] < heights[r]){
                do{
                    l++;
                }while(l < r && heights[l] <= heights[l - 1]);
            }else{
                do{
                    r--;
                }while(l < r && heights[r] <= heights[r + 1]);
            }
        }

        return max;
    }
}
