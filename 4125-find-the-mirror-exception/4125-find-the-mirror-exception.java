class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        for(int x: set){
            int rev = reverse(x);

            if(!set.contains(rev)){
                return x;
            }
        }
        return -1;
    }
    public int reverse(int n){
        int rev=0;
        while(n!=0){
            int digit = n%10;
            rev = rev*10+digit;
            n /= 10;
        }
        return rev;
    }
}