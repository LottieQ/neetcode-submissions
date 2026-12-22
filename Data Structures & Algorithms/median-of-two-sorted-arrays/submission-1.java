class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        
        int total = nums1.length + nums2.length;
        int l = 0, r = nums1.length;

        while(l <= r) {
            // mid is the element number taken from num1[];
            int mid = l + (r - l) / 2;
            int left1 = mid == 0 ? Integer.MIN_VALUE : nums1[mid - 1];
            int right1 = mid == nums1.length ? Integer.MAX_VALUE : nums1[mid];
            int rm = (total + 1) / 2 - mid;
            int left2 = rm == 0 ? Integer.MIN_VALUE : nums2[rm - 1];
            int right2 = rm == nums2.length ? Integer.MAX_VALUE : nums2[rm];

            if(left2 <= right1 && left1 <= right2) {
                return total % 2 == 0 ? (Math.min(right1, right2) + Math.max(left1, left2)) / 2.0 : Math.max(left1, left2);
            }

            if(left1 > right2) {
                r = mid - 1;
            }else {
                l = mid + 1;
            }
        } 

        return 0.0;
    }
}
