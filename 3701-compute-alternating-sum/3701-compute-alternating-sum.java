class Solution {
    public int alternatingSum(int[] nums) {
        int even_index_sum=0;
        int odd_index_sum=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                even_index_sum += nums[i];
            }
            else{
                odd_index_sum += nums[i];
            }
        }
        return even_index_sum - odd_index_sum;
    }
}