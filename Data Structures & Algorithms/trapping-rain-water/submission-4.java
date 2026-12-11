class Solution {
    public int trap(int[] height){
        int l = 0;
        int r = height.length - 1;
        int lMax = height[l];
        int rMax = height[r];
        int ans = 0;

        while(l <= r){
            if(lMax < rMax){
                if(height[l] >= lMax){
                    lMax = height[l];
                }else{
                    ans += (lMax - height[l]);
                }
                l++;
            }else{
                if(height[r] >= rMax){
                    rMax = height[r];
                }else{
                    ans += (rMax - height[r]);
                }
                r--;
            }
        }

        return ans;
    }
}
