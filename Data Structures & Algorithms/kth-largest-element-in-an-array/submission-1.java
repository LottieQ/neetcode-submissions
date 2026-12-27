class Solution {
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        int l = 0, r = nums.length - 1;
        int p = 0;

        while(l <= r) {
            p = partition(nums, l, r);
            if(p == target) {
                return nums[p];
            }else if(p < target) {
                l = p + 1;
            }else {
                r = p - 1;
            }
        }

        return -1;
    }

    private int partition(int[] nums, int l, int r) {
        int pivot = nums[r];
        int p = l;

        for(int i = l; i < r; i++) {
            if(nums[i] < pivot) {
                swap(nums, i, p);
                p++;
            }
        }
        swap(nums, p, r);
        return p;
    }

    private void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }
}
