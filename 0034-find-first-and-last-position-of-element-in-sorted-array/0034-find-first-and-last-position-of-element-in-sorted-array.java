class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr = new int[2];
        arr[0]= BS(nums,target,true);
        arr[1]=BS(nums,target,false);
        return arr;
    }
    public int BS(int[] nums,int target,boolean flag){
        int n = nums.length;
        int start=0;
        int end = n-1;
        int res=-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(nums[mid]==target){
                res = mid;
                if(flag){
                    end = mid -1 ;
                }
                else{
                    start=mid+1;
                }
            }
            else if(nums[mid]>target){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return res;
    }
}