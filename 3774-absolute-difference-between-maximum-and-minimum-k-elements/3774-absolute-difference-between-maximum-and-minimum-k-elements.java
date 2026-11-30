class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int k_smallest = 0;
        int k_largest=0;
        int n = nums.length;
        for(int i=0;i<k;i++){
            k_smallest += nums[i];
        }
        for(int i=n-k;i<n;i++){
            k_largest += nums[i];
        }
        return Math.abs(k_smallest-k_largest);
    }
}