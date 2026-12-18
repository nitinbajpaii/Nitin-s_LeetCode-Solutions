class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long count=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(i>=d){
                int sum = sumOfDigits(nums[i-d]);
                map.put(sum,map.getOrDefault(sum,0)+1);
            }
            int sum = sumOfDigits(nums[i]);
            count += map.getOrDefault(sum,0);
        }
        return count;
    }
    public int sumOfDigits(int n){
        int sum=0;
        while(n!=0){
            int digit = n%10;
            sum += digit;
            n /= 10;
        }
        return sum;
    }
}